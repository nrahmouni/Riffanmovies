package km;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.logging.Logger;
import lm.i;
import nk.f;
import nk.p;
import org.eclipse.jetty.servlet.ServletHolder;

/* JADX INFO: compiled from: JettyServletContainer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a implements i {
    public static final Logger b = Logger.getLogger(a.class.getName());
    public static final a c = new a();
    public p a;

    /* JADX INFO: renamed from: km.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JettyServletContainer.java */
    public class C0007a extends al.a {
        public void e0() throws Exception {
        }

        public C0007a(ExecutorService executorService) {
            super(executorService);
        }
    }

    public synchronized void a(ExecutorService executorService) {
        a aVar = c;
        if (aVar.a.J0() == null) {
            aVar.a.U0(new C0007a(executorService));
        }
    }

    public synchronized void b(String str, gh.i iVar) {
        if (this.a.A0() != null) {
            return;
        }
        b.info("Registering UPnP servlet under context path: " + str);
        org.eclipse.jetty.servlet.b bVar = new org.eclipse.jetty.servlet.b(0);
        if (str != null && str.length() > 0) {
            bVar.h1(str);
        }
        bVar.m1(new ServletHolder(iVar), "/*");
        this.a.B0(bVar);
    }

    public synchronized int c(String str, int i) throws IOException {
        ok.a aVar;
        aVar = new ok.a();
        aVar.T0(str);
        aVar.U0(i);
        aVar.open();
        this.a.C0(aVar);
        if (this.a.isStarted()) {
            try {
                aVar.start();
            } catch (Exception e) {
                b.severe("Couldn't start connector: " + aVar + " " + e);
                throw new RuntimeException(e);
            }
        }
        return aVar.c();
    }

    public synchronized void d(String str, int i) {
        try {
            f[] fVarArrD0 = this.a.D0();
            for (f fVar : fVarArrD0) {
                if (fVar.K().equals(str) && fVar.c() == i) {
                    if (fVar.isStarted() || fVar.G()) {
                        try {
                            fVar.stop();
                        } catch (Exception e) {
                            b.severe("Couldn't stop connector: " + fVar + " " + e);
                            throw new RuntimeException(e);
                        }
                    }
                    this.a.Q0(fVar);
                    if (fVarArrD0.length != 1) {
                        break;
                    }
                    b.info("No more connectors, stopping Jetty server");
                    g();
                    break;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void e() {
        if (!this.a.isStarted() && !this.a.G()) {
            b.info("Starting Jetty server... ");
            try {
                this.a.start();
            } catch (Exception e) {
                b.severe("Couldn't start Jetty server: " + e);
                throw new RuntimeException(e);
            }
        }
    }

    public synchronized void g() {
        if (!this.a.isStopped() && !this.a.q()) {
            b.info("Stopping Jetty server...");
            try {
                try {
                    this.a.stop();
                    f();
                } catch (Exception e) {
                    b.severe("Couldn't stop Jetty server: " + e);
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                f();
                throw th;
            }
        }
    }

    public void f() {
        p pVar = new p();
        this.a = pVar;
        pVar.S0(1000);
    }

    public a() {
        f();
    }
}
