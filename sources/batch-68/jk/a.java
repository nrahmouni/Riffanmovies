package jk;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import vk.c;

/* JADX INFO: compiled from: SocketEndPoint.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class a extends b {
    public static final c i = vk.b.a(a.class);
    public final Socket f;
    public final InetSocketAddress g;
    public final InetSocketAddress h;

    public a(Socket socket) throws IOException {
        super(socket.getInputStream(), socket.getOutputStream());
        this.f = socket;
        this.g = (InetSocketAddress) socket.getLocalSocketAddress();
        this.h = (InetSocketAddress) socket.getRemoteSocketAddress();
        super.r(socket.getSoTimeout());
    }

    public void F() throws IOException {
        if (this.f.isClosed()) {
            return;
        }
        if (!this.f.isInputShutdown()) {
            this.f.shutdownInput();
        }
        if (this.f.isOutputShutdown()) {
            this.f.close();
        }
    }

    public final void G() throws IOException {
        if (this.f.isClosed()) {
            return;
        }
        if (!this.f.isOutputShutdown()) {
            this.f.shutdownOutput();
        }
        if (this.f.isInputShutdown()) {
            this.f.close();
        }
    }

    @Override // jk.b, ik.k
    public int c() {
        InetSocketAddress inetSocketAddress = this.g;
        if (inetSocketAddress == null) {
            return -1;
        }
        return inetSocketAddress.getPort();
    }

    @Override // jk.b, ik.k
    public void close() throws IOException {
        this.f.close();
        this.a = null;
        this.b = null;
    }

    @Override // jk.b, ik.k
    public String f() {
        InetAddress address;
        InetSocketAddress inetSocketAddress = this.h;
        if (inetSocketAddress == null || (address = inetSocketAddress.getAddress()) == null) {
            return null;
        }
        return address.getHostAddress();
    }

    @Override // jk.b, ik.k
    public String h() {
        InetSocketAddress inetSocketAddress = this.g;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this.g.getAddress().isAnyLocalAddress()) ? "0.0.0.0" : this.g.getAddress().getHostAddress();
    }

    @Override // jk.b, ik.k
    public void l() throws IOException {
        if (this.f instanceof SSLSocket) {
            super.l();
        } else {
            F();
        }
    }

    @Override // jk.b, ik.k
    public void o() throws IOException {
        if (this.f instanceof SSLSocket) {
            super.o();
        } else {
            G();
        }
    }

    @Override // jk.b, ik.k
    public String s() {
        InetSocketAddress inetSocketAddress = this.g;
        return (inetSocketAddress == null || inetSocketAddress.getAddress() == null || this.g.getAddress().isAnyLocalAddress()) ? "0.0.0.0" : this.g.getAddress().getCanonicalHostName();
    }

    public String toString() {
        return this.g + " <--> " + this.h;
    }

    @Override // jk.b, ik.k
    public boolean w() {
        Socket socket = this.f;
        if (socket instanceof SSLSocket) {
            return super.w();
        }
        return socket.isClosed() || this.f.isOutputShutdown();
    }

    @Override // jk.b, ik.k
    public boolean z() {
        Socket socket = this.f;
        if (socket instanceof SSLSocket) {
            return super.z();
        }
        return socket.isClosed() || this.f.isInputShutdown();
    }

    @Override // jk.b
    public void D() throws IOException {
        try {
            if (!z()) {
                l();
            }
        } catch (IOException e) {
            i.h(e);
            this.f.close();
        }
    }

    @Override // jk.b, ik.k
    public boolean isOpen() {
        Socket socket;
        if (super.isOpen() && (socket = this.f) != null && !socket.isClosed()) {
            return true;
        }
        return false;
    }

    @Override // jk.b, ik.k
    public void r(int i3) throws IOException {
        int i4;
        if (i3 != e()) {
            Socket socket = this.f;
            if (i3 > 0) {
                i4 = i3;
            } else {
                i4 = 0;
            }
            socket.setSoTimeout(i4);
        }
        super.r(i3);
    }

    public a(Socket socket, int i3) throws IOException {
        super(socket.getInputStream(), socket.getOutputStream());
        this.f = socket;
        this.g = (InetSocketAddress) socket.getLocalSocketAddress();
        this.h = (InetSocketAddress) socket.getRemoteSocketAddress();
        socket.setSoTimeout(i3 > 0 ? i3 : 0);
        super.r(i3);
    }
}
