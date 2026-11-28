/*
 * SPDX-FileCopyrightText: 2026 Sannidhya Roy <sannidhya@thenoton.com>
 *
 * SPDX-License-Identifier: GPL-2.0-only OR GPL-3.0-only OR LicenseRef-KDE-Accepted-GPL
 */

package org.kde.kdeconnect.helpers

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import androidx.core.content.getSystemService
import java.net.DatagramSocket
import java.net.InetAddress
import java.net.NetworkInterface

/**
 * Chooses the network a socket should be bound to when it starts a new flow towards a peer on
 * the local network.
 *
 * A socket that isn't bound to a network follows Android's default network. Some OEM features,
 * such as Samsung's "Switch to mobile data", keep Wi-Fi connected but make mobile data the
 * default when they judge Wi-Fi poor. Traffic to a LAN address then leaves over mobile data and
 * never arrives, while still costing data.
 *
 * Don't use `LinkProperties`, `RouteInfo` or `LinkAddress` here: the android-smsmms dependency
 * bundles its own copies of those framework classes, and R8 then rewrites them in release builds
 * in ways that crash at runtime. Routes are probed through sockets instead, and subnets come from
 * `java.net.NetworkInterface`.
 */
object SodutoNetworkBinding {

    /** A peer address and the network to reach it through; `null` leaves the socket unbound. */
    data class Target(val address: InetAddress, val network: Network?)

    /**
     * Picks one of [candidates] and the network to bind to:
     * 1. An address that a network reaches directly (see [reachesDirectly]), with that network.
     *    This includes the phone's own hotspot where Android lists it as a network.
     * 2. An address on the subnet of a local interface that no network owns (e.g. the hotspot
     *    on older Android versions), unbound: Android's local routes already reach it.
     * 3. While a VPN is active, the first candidate unbound, so the VPN routes it.
     * 4. Otherwise the first candidate, with the Wi-Fi or Ethernet network that has internet.
     *
     * Link-local addresses are skipped in 1 and 2: every interface has a link-local subnet, so
     * it can't tell which network reaches them.
     *
     * Returns `null` only when [candidates] is empty.
     */
    fun selectTarget(context: Context, candidates: List<InetAddress>): Target? {
        val first = candidates.firstOrNull() ?: return null
        val cm = context.getSystemService<ConnectivityManager>() ?: return Target(first, null)
        @Suppress("DEPRECATION") // getAllNetworks(): a one-off snapshot is all that's needed here
        val networks = cm.allNetworks.mapNotNull { network ->
            cm.getNetworkCapabilities(network)?.let { network to it }
        }
        val (vpnNetworks, otherNetworks) = networks.partition { (_, caps) ->
            caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN)
        }
        val routable = candidates.filterNot { it.isLinkLocalAddress }

        for (address in routable) {
            otherNetworks.firstOrNull { (network, _) -> reachesDirectly(network, address) }
                ?.let { (network, _) -> return Target(address, network) }
        }

        routable.firstOrNull(::isOnLocalSubnet)?.let { return Target(it, null) }

        if (vpnNetworks.isNotEmpty()) return Target(first, null)

        // INTERNET excludes the phone's own hotspot, which newer Android versions also list as
        // a Wi-Fi network (with LOCAL_NETWORK and no INTERNET capability).
        val localNetwork = otherNetworks.firstOrNull { (_, caps) ->
            caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                (caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                    caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET))
        }?.first
        return Target(first, localNetwork)
    }

    /**
     * Whether [network] reaches [address] without a gateway, i.e. on the subnet of the interface
     * it would leave through.
     *
     * Asks the kernel instead of guessing: a UDP socket bound to [network] and connected to
     * [address] gets the source address of the route it would use (no packet is sent). The
     * network reaches the address directly when that source address is on the same subnet.
     */
    private fun reachesDirectly(network: Network, address: InetAddress): Boolean = try {
        DatagramSocket().use { probe ->
            network.bindSocket(probe)
            probe.connect(address, PROBE_PORT)
            val source = probe.localAddress
            val prefixLength = prefixLengthOf(source)
            prefixLength != null && sameSubnet(source, address, prefixLength)
        }
    } catch (_: Exception) {
        false
    }

    /**
     * Whether [address] is on the subnet of an interface that is up and is neither loopback nor
     * point-to-point (VPN tunnels are point-to-point).
     */
    private fun isOnLocalSubnet(address: InetAddress): Boolean = try {
        NetworkInterface.getNetworkInterfaces()?.asSequence().orEmpty()
            .filter { it.isUp && !it.isLoopback && !it.isPointToPoint }
            .flatMap { it.interfaceAddresses.asSequence() }
            .any { sameSubnet(it.address, address, it.networkPrefixLength.toInt()) }
    } catch (_: Exception) {
        false
    }

    /** The prefix length of the interface address [local], or `null` if it isn't one. */
    private fun prefixLengthOf(local: InetAddress?): Int? {
        if (local == null || local.isAnyLocalAddress) return null
        return NetworkInterface.getByInetAddress(local)?.interfaceAddresses
            ?.firstOrNull { it.address == local }
            ?.networkPrefixLength?.toInt()
    }

    private fun sameSubnet(a: InetAddress?, b: InetAddress, prefixLength: Int): Boolean {
        val x = a?.address ?: return false
        val y = b.address
        if (x.size != y.size || prefixLength <= 0) return false
        val bits = prefixLength.coerceAtMost(x.size * 8)
        val fullBytes = bits / 8
        for (i in 0 until fullBytes) if (x[i] != y[i]) return false
        val remainder = bits % 8
        if (remainder == 0) return true
        val mask = (0xFF shl (8 - remainder)) and 0xFF
        return (x[fullBytes].toInt() and mask) == (y[fullBytes].toInt() and mask)
    }

    /** Any port works: connecting a UDP socket only looks up the route. */
    private const val PROBE_PORT = 9
}
