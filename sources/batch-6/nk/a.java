package nk;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicLong;
import org.eclipse.jetty.io.Buffers;
import org.eclipse.jetty.io.EofException;

/* JADX INFO: compiled from: AbstractConnector.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a extends uk.b implements hk.d, f {
    public static final vk.c R = vk.b.a(a.class);
    public String A;
    public String F;
    public String G;
    public transient Thread[] L;
    public final hk.e Q;
    public String m;
    public p n;
    public al.d o;
    public String p;
    public boolean y;
    public boolean z;
    public int q = 0;
    public String r = "https";
    public int s = 0;
    public String t = "https";
    public int u = 0;
    public int v = 0;
    public int w = 1;
    public int x = 0;
    public String B = "X-Forwarded-Host";
    public String C = "X-Forwarded-Server";
    public String D = "X-Forwarded-For";
    public String E = "X-Forwarded-Proto";
    public boolean H = true;
    public int I = 200000;
    public int J = -1;
    public int K = -1;
    public final AtomicLong M = new AtomicLong(-1L);
    public final zk.a N = new zk.a();
    public final zk.b O = new zk.b();
    public final zk.b P = new zk.b();

    /* JADX INFO: renamed from: nk.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractConnector.java */
    public class RunnableC0001a implements Runnable {
        public int a;

        public RunnableC0001a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread threadCurrentThread = Thread.currentThread();
            synchronized (a.this) {
                if (a.this.L == null) {
                    return;
                }
                a.this.L[this.a] = threadCurrentThread;
                String name = a.this.L[this.a].getName();
                threadCurrentThread.setName(name + " Acceptor" + this.a + " " + a.this);
                int priority = threadCurrentThread.getPriority();
                try {
                    threadCurrentThread.setPriority(priority - a.this.x);
                    while (a.this.isRunning() && a.this.getConnection() != null) {
                        try {
                            try {
                                a.this.x0(this.a);
                            } catch (IOException e) {
                                a.R.h(e);
                            } catch (Throwable th2) {
                                a.R.e(th2);
                            }
                        } catch (InterruptedException e2) {
                            a.R.h(e2);
                        } catch (EofException e3) {
                            a.R.h(e3);
                        }
                    }
                    threadCurrentThread.setPriority(priority);
                    threadCurrentThread.setName(name);
                    synchronized (a.this) {
                        if (a.this.L != null) {
                            a.this.L[this.a] = null;
                        }
                    }
                } catch (Throwable th3) {
                    threadCurrentThread.setPriority(priority);
                    threadCurrentThread.setName(name);
                    synchronized (a.this) {
                        if (a.this.L != null) {
                            a.this.L[this.a] = null;
                        }
                        throw th3;
                    }
                }
            }
        }
    }

    public void C0(Socket socket) throws IOException {
        try {
            socket.setTcpNoDelay(true);
            int i = this.K;
            if (i >= 0) {
                socket.setSoLinger(true, i / 1000);
            } else {
                socket.setSoLinger(false, 0);
            }
        } catch (Exception e) {
            R.h(e);
        }
    }

    public String N0(org.eclipse.jetty.http.a aVar, String str) {
        String strX;
        if (str == null || (strX = aVar.x(str)) == null) {
            return null;
        }
        int iIndexOf = strX.indexOf(44);
        return iIndexOf == -1 ? strX : strX.substring(0, iIndexOf);
    }

    public void r(ik.k kVar) throws IOException {
    }

    public boolean s(n nVar) {
        return false;
    }

    public String toString() {
        Object[] objArr = new Object[3];
        objArr[0] = getClass().getSimpleName();
        objArr[1] = K() == null ? "0.0.0.0" : K();
        objArr[2] = Integer.valueOf(c() <= 0 ? P0() : c());
        return String.format("%s@%s:%d", objArr);
    }

    public abstract void x0(int i) throws InterruptedException, IOException;

    public void E0(ik.j jVar) {
        if (this.M.get() == -1) {
            return;
        }
        this.N.c();
    }

    public int F0() {
        return this.v;
    }

    public int G0() {
        return this.w;
    }

    public boolean H() {
        al.d dVar = this.o;
        return dVar != null ? dVar.E() : this.n.J0().E();
    }

    public String H0() {
        return this.F;
    }

    public String I0() {
        return this.D;
    }

    public String J0() {
        return this.B;
    }

    public String K() {
        return this.p;
    }

    public String K0() {
        return this.E;
    }

    public String L0() {
        return this.C;
    }

    public String M0() {
        return this.G;
    }

    public Buffers N() {
        return this.Q.N();
    }

    public int O0() {
        return this.J;
    }

    public int P0() {
        return this.q;
    }

    public boolean Q0() {
        return this.H;
    }

    public al.d R0() {
        return this.o;
    }

    public int S() {
        return this.u;
    }

    public boolean S0() {
        return this.z;
    }

    public void T0(String str) {
        this.p = str;
    }

    public boolean U(n nVar) {
        return this.z && nVar.O().equalsIgnoreCase("https");
    }

    public void U0(int i) {
        this.q = i;
    }

    public Buffers X() {
        return this.Q.X();
    }

    public p b() {
        return this.n;
    }

    public String b0() {
        return this.r;
    }

    public void d(p pVar) {
        this.n = pVar;
    }

    public void d0() throws Exception {
        if (this.n == null) {
            throw new IllegalStateException("No server");
        }
        open();
        if (this.o == null) {
            al.d dVarJ0 = this.n.J0();
            this.o = dVarJ0;
            n0(dVarJ0, false);
        }
        super.d0();
        synchronized (this) {
            this.L = new Thread[G0()];
            for (int i = 0; i < this.L.length; i++) {
                if (!this.o.a0(new RunnableC0001a(i))) {
                    throw new IllegalStateException("!accepting");
                }
            }
            if (this.o.E()) {
                R.g("insufficient threads configured for {}", new Object[]{this});
            }
        }
        R.k("Started {}", new Object[]{this});
    }

    public int e() {
        return this.I;
    }

    public String getName() {
        if (this.m == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(K() == null ? "0.0.0.0" : K());
            sb.append(":");
            sb.append(c() <= 0 ? P0() : c());
            this.m = sb.toString();
        }
        return this.m;
    }

    public String i() {
        return this.t;
    }

    public int j() {
        return this.s;
    }

    public boolean n() {
        return this.y;
    }

    public a() {
        hk.e eVar = new hk.e();
        this.Q = eVar;
        m0(eVar);
    }

    public void B0(ik.k kVar, n nVar) throws IOException {
        String strX;
        String strX2;
        org.eclipse.jetty.http.a aVarX = nVar.D().x();
        if (H0() != null && (strX2 = aVarX.x(H0())) != null) {
            nVar.a("javax.servlet.request.cipher_suite", strX2);
        }
        if (M0() != null && (strX = aVarX.x(M0())) != null) {
            nVar.a("javax.servlet.request.ssl_session_id", strX);
            nVar.y0("https");
        }
        String strN0 = N0(aVarX, J0());
        String strN1 = N0(aVarX, L0());
        String strN2 = N0(aVarX, I0());
        String strN3 = N0(aVarX, K0());
        String str = this.A;
        InetAddress byName = null;
        if (str != null) {
            aVarX.C(hk.i.e, str);
            nVar.z0(null);
            nVar.A0(-1);
            nVar.s();
        } else if (strN0 != null) {
            aVarX.C(hk.i.e, strN0);
            nVar.z0(null);
            nVar.A0(-1);
            nVar.s();
        } else if (strN1 != null) {
            nVar.z0(strN1);
        }
        if (strN2 != null) {
            nVar.t0(strN2);
            if (this.y) {
                try {
                    byName = InetAddress.getByName(strN2);
                } catch (UnknownHostException e) {
                    R.h(e);
                }
            }
            if (byName != null) {
                strN2 = byName.getHostName();
            }
            nVar.u0(strN2);
        }
        if (strN3 != null) {
            nVar.y0(strN3);
        }
    }

    public void D0(ik.j jVar) {
        int iY;
        jVar.onClose();
        if (this.M.get() == -1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jVar.d();
        if (jVar instanceof b) {
            iY = ((b) jVar).y();
        } else {
            iY = 0;
        }
        this.O.a(iY);
        this.N.b();
        this.P.a(jCurrentTimeMillis);
    }

    @Deprecated
    public final int R() {
        return O0();
    }

    public void e0() throws Exception {
        Thread[] threadArr;
        try {
            close();
        } catch (IOException e) {
            R.e(e);
        }
        super.e0();
        synchronized (this) {
            threadArr = this.L;
            this.L = null;
        }
        if (threadArr != null) {
            for (Thread thread : threadArr) {
                if (thread != null) {
                    thread.interrupt();
                }
            }
        }
    }

    public void h(ik.k kVar, n nVar) throws IOException {
        if (S0()) {
            B0(kVar, nVar);
        }
    }
}
