package bl;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.inject.Alternative;
import org.fourthline.cling.transport.RouterException;
import yl.g;

/* JADX INFO: compiled from: UpnpServiceImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
@Alternative
public class d implements b {
    public static Logger f = Logger.getLogger(d.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f97a;
    public final hl.b b;
    public final vl.a c;
    public final yl.c d;
    public final im.a e;

    /* JADX INFO: compiled from: UpnpServiceImpl.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.f.info(">>> Shutting down UPnP service...");
            d.this.k();
            d.this.l();
            d.this.j();
            d.f.info("<<< UPnP service shutdown completed");
        }
    }

    public d() {
        this(new bl.a(), new g[0]);
    }

    @Override // bl.b
    public synchronized void shutdown() {
        i(false);
    }

    public d(c cVar, g... gVarArr) {
        this.f97a = cVar;
        f.info(">>> Starting UPnP service...");
        f.info("Using configuration: " + getConfiguration().getClass().getName());
        vl.a aVarF = f();
        this.c = aVarF;
        this.d = g(aVarF);
        for (g gVar : gVarArr) {
            this.d.k(gVar);
        }
        im.a aVarH = h(this.c, this.d);
        this.e = aVarH;
        try {
            aVarH.enable();
            this.b = e(this.c, this.d);
            f.info("<<< UPnP service started successfully");
        } catch (RouterException e) {
            throw new RuntimeException("Enabling network router failed: " + e, e);
        }
    }

    @Override // bl.b
    public vl.a a() {
        return this.c;
    }

    @Override // bl.b
    public hl.b b() {
        return this.b;
    }

    @Override // bl.b
    public im.a c() {
        return this.e;
    }

    public hl.b e(vl.a aVar, yl.c cVar) {
        return new hl.c(getConfiguration(), aVar, cVar);
    }

    public vl.a f() {
        return new vl.b(this);
    }

    public yl.c g(vl.a aVar) {
        return new yl.d(this);
    }

    @Override // bl.b
    public c getConfiguration() {
        return this.f97a;
    }

    @Override // bl.b
    public yl.c getRegistry() {
        return this.d;
    }

    public im.a h(vl.a aVar, yl.c cVar) {
        return new im.b(getConfiguration(), aVar);
    }

    public void i(boolean z) {
        a aVar = new a();
        if (z) {
            new Thread(aVar).start();
        } else {
            aVar.run();
        }
    }

    public void j() {
        getConfiguration().shutdown();
    }

    public void k() {
        getRegistry().shutdown();
    }

    public void l() {
        try {
            c().shutdown();
        } catch (RouterException e) {
            Throwable thA = om.a.a(e);
            if (thA instanceof InterruptedException) {
                f.log(Level.INFO, "Router shutdown was interrupted: " + e, thA);
                return;
            }
            f.log(Level.SEVERE, "Router error on shutdown: " + e, thA);
        }
    }
}
