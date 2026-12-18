package jm;

import java.net.DatagramPacket;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.logging.Logger;
import org.fourthline.cling.model.UnsupportedDataException;
import org.fourthline.cling.transport.spi.InitializationException;

/* JADX INFO: compiled from: MulticastReceiverImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class i implements lm.f<h> {
    public static Logger h = Logger.getLogger(lm.f.class.getName());
    public final h a;
    public im.a b;
    public lm.g c;
    public lm.d d;
    public NetworkInterface e;
    public InetSocketAddress f;
    public MulticastSocket g;

    public synchronized void k(NetworkInterface networkInterface, im.a aVar, lm.g gVar, lm.d dVar) throws InitializationException {
        this.b = aVar;
        this.c = gVar;
        this.d = dVar;
        this.e = networkInterface;
        try {
            h.info("Creating wildcard socket (for receiving multicast datagrams) on port: " + this.a.c());
            this.f = new InetSocketAddress(this.a.a(), this.a.c());
            MulticastSocket multicastSocket = new MulticastSocket(this.a.c());
            this.g = multicastSocket;
            multicastSocket.setReuseAddress(true);
            this.g.setReceiveBufferSize(32768);
            h.info("Joining multicast group: " + this.f + " on network interface: " + this.e.getDisplayName());
            this.g.joinGroup(this.f, this.e);
        } catch (Exception e) {
            throw new InitializationException("Could not initialize " + getClass().getSimpleName() + ": " + e);
        }
    }

    public synchronized void stop() {
        MulticastSocket multicastSocket = this.g;
        if (multicastSocket != null && !multicastSocket.isClosed()) {
            try {
                h.fine("Leaving multicast group");
                this.g.leaveGroup(this.f, this.e);
            } catch (Exception e) {
                h.fine("Could not leave multicast group: " + e);
            }
            this.g.close();
        }
    }

    public h a() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        h.fine("Entering blocking receiving loop, listening for UDP datagrams on: " + this.g.getLocalAddress());
        while (true) {
            try {
                int iB = a().b();
                DatagramPacket datagramPacket = new DatagramPacket(new byte[iB], iB);
                this.g.receive(datagramPacket);
                InetAddress inetAddressB = this.c.b(this.e, this.f.getAddress() instanceof Inet6Address, datagramPacket.getAddress());
                h.fine("UDP datagram received from: " + datagramPacket.getAddress().getHostAddress() + ":" + datagramPacket.getPort() + " on local interface: " + this.e.getDisplayName() + " and address: " + inetAddressB.getHostAddress());
                this.b.f(this.d.b(inetAddressB, datagramPacket));
            } catch (SocketException unused) {
                h.fine("Socket closed");
                try {
                    if (this.g.isClosed()) {
                        return;
                    }
                    h.fine("Closing multicast socket");
                    this.g.close();
                    return;
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } catch (UnsupportedDataException e2) {
                h.info("Could not read datagram: " + e2.getMessage());
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        }
    }

    public i(h hVar) {
        this.a = hVar;
    }
}
