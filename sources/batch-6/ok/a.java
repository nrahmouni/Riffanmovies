package ok;

import ik.d;
import ik.i;
import ik.j;
import ik.k;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import nk.e;
import nk.n;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.io.EofException;
import vk.b;
import vk.c;

/* JADX INFO: compiled from: SocketConnector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a extends nk.a {
    public static final c V = b.a(a.class);
    public ServerSocket S;
    public volatile int U = -1;
    public final Set<k> T = new HashSet();

    /* JADX INFO: renamed from: ok.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SocketConnector.java */
    public class RunnableC0002a extends jk.a implements Runnable, i {
        public volatile j j;
        public final Socket k;

        public RunnableC0002a(Socket socket) throws IOException {
            super(socket, a.this.I);
            this.j = a.this.Y0(this);
            this.k = socket;
        }

        public void a() throws IOException {
            if (a.this.R0() == null || !a.this.R0().a0(this)) {
                a.V.g("dispatch failed for {}", new Object[]{this.j});
                close();
            }
        }

        public void close() throws IOException {
            if (this.j instanceof nk.b) {
                ((nk.b) this.j).w().y().c();
            }
            super.close();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        try {
                            a.this.E0(this.j);
                            synchronized (a.this.T) {
                                a.this.T.add(this);
                            }
                            while (a.this.isStarted() && !E()) {
                                if (this.j.p() && a.this.H()) {
                                    r(a.this.O0());
                                }
                                this.j = this.j.e();
                            }
                            a.this.D0(this.j);
                            synchronized (a.this.T) {
                                a.this.T.remove(this);
                            }
                            if (this.k.isClosed()) {
                                return;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            int iE = e();
                            this.k.setSoTimeout(e());
                            while (this.k.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis < iE) {
                            }
                            if (this.k.isClosed()) {
                                return;
                            }
                            this.k.close();
                        } catch (IOException e) {
                            a.V.h(e);
                        }
                    } catch (SocketException e2) {
                        a.V.d("EOF", e2);
                        try {
                            close();
                        } catch (IOException e3) {
                            a.V.h(e3);
                        }
                        a.this.D0(this.j);
                        synchronized (a.this.T) {
                            a.this.T.remove(this);
                            if (this.k.isClosed()) {
                                return;
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            int iE2 = e();
                            this.k.setSoTimeout(e());
                            while (this.k.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis2 < iE2) {
                            }
                            if (this.k.isClosed()) {
                                return;
                            }
                            this.k.close();
                        }
                    } catch (HttpException e4) {
                        a.V.d("BAD", e4);
                        try {
                            close();
                        } catch (IOException e5) {
                            a.V.h(e5);
                        }
                        a.this.D0(this.j);
                        synchronized (a.this.T) {
                            a.this.T.remove(this);
                            if (this.k.isClosed()) {
                                return;
                            }
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            int iE3 = e();
                            this.k.setSoTimeout(e());
                            while (this.k.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis3 < iE3) {
                            }
                            if (this.k.isClosed()) {
                                return;
                            }
                            this.k.close();
                        }
                    }
                } catch (EofException e6) {
                    a.V.d("EOF", e6);
                    try {
                        close();
                    } catch (IOException e7) {
                        a.V.h(e7);
                    }
                    a.this.D0(this.j);
                    synchronized (a.this.T) {
                        a.this.T.remove(this);
                        if (this.k.isClosed()) {
                            return;
                        }
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        int iE4 = e();
                        this.k.setSoTimeout(e());
                        while (this.k.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis4 < iE4) {
                        }
                        if (this.k.isClosed()) {
                            return;
                        }
                        this.k.close();
                    }
                } catch (Exception e8) {
                    a.V.c("handle failed?", e8);
                    try {
                        close();
                    } catch (IOException e9) {
                        a.V.h(e9);
                    }
                    a.this.D0(this.j);
                    synchronized (a.this.T) {
                        a.this.T.remove(this);
                        if (this.k.isClosed()) {
                            return;
                        }
                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                        int iE5 = e();
                        this.k.setSoTimeout(e());
                        while (this.k.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis5 < iE5) {
                        }
                        if (this.k.isClosed()) {
                            return;
                        }
                        this.k.close();
                    }
                }
            } catch (Throwable th2) {
                a.this.D0(this.j);
                synchronized (a.this.T) {
                    a.this.T.remove(this);
                    try {
                        if (!this.k.isClosed()) {
                            long jCurrentTimeMillis6 = System.currentTimeMillis();
                            int iE6 = e();
                            this.k.setSoTimeout(e());
                            while (this.k.getInputStream().read() >= 0 && System.currentTimeMillis() - jCurrentTimeMillis6 < iE6) {
                            }
                            if (!this.k.isClosed()) {
                                this.k.close();
                            }
                        }
                    } catch (IOException e10) {
                        a.V.h(e10);
                    }
                    throw th2;
                }
            }
        }

        public int v(d dVar) throws IOException {
            int iV = super.v(dVar);
            if (iV < 0) {
                if (!z()) {
                    l();
                }
                if (w()) {
                    close();
                }
            }
            return iV;
        }
    }

    @Override // nk.a
    public void h(k kVar, n nVar) throws IOException {
        ((RunnableC0002a) kVar).r(H() ? this.J : this.I);
        super.h(kVar, nVar);
    }

    public j Y0(k kVar) {
        return new e(this, kVar, b());
    }

    public ServerSocket Z0(String str, int i, int i2) throws IOException {
        return str == null ? new ServerSocket(i, i2) : new ServerSocket(i, i2, InetAddress.getByName(str));
    }

    public int c() {
        return this.U;
    }

    public void close() throws IOException {
        ServerSocket serverSocket = this.S;
        if (serverSocket != null) {
            serverSocket.close();
        }
        this.S = null;
        this.U = -2;
    }

    @Override // nk.a
    public void d0() throws Exception {
        this.T.clear();
        super.d0();
    }

    public Object getConnection() {
        return this.S;
    }

    public void open() throws IOException {
        ServerSocket serverSocket = this.S;
        if (serverSocket == null || serverSocket.isClosed()) {
            this.S = Z0(K(), P0(), F0());
        }
        this.S.setReuseAddress(Q0());
        this.U = this.S.getLocalPort();
        if (this.U > 0) {
            return;
        }
        throw new IllegalStateException("port not allocated for " + this);
    }

    @Override // nk.a
    public void x0(int i) throws InterruptedException, IOException {
        Socket socketAccept = this.S.accept();
        C0(socketAccept);
        new RunnableC0002a(socketAccept).a();
    }

    @Override // nk.a
    public void e0() throws Exception {
        super.e0();
        HashSet hashSet = new HashSet();
        synchronized (this.T) {
            hashSet.addAll(this.T);
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((RunnableC0002a) ((k) it.next())).close();
        }
    }

    public void z(Appendable appendable, String str) throws IOException {
        super.z(appendable, str);
        HashSet hashSet = new HashSet();
        synchronized (this.T) {
            hashSet.addAll(this.T);
        }
        uk.b.p0(appendable, str, new Collection[]{hashSet});
    }
}
