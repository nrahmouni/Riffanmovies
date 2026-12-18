package hl;

import java.util.concurrent.Future;
import java.util.logging.Logger;
import javax.enterprise.context.ApplicationScoped;
import org.fourthline.cling.model.message.header.UpnpHeader;
import pl.m;
import pl.t;

/* JADX INFO: compiled from: ControlPointImpl.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@ApplicationScoped
public class c implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Logger f142d = Logger.getLogger(c.class.getName());
    public bl.c a;
    public vl.a b;
    public yl.c c;

    public c() {
    }

    public c(bl.c cVar, vl.a aVar, yl.c cVar2) {
        f142d.fine("Creating ControlPoint: " + getClass().getName());
        this.a = cVar;
        this.b = aVar;
        this.c = cVar2;
    }

    @Override // hl.b
    public vl.a a() {
        return this.b;
    }

    @Override // hl.b
    public void b() {
        g(new t(), m.c.intValue());
    }

    @Override // hl.b
    public void c(d dVar) {
        f142d.fine("Invoking subscription in background: " + dVar);
        dVar.p(this);
        f().j().execute(dVar);
    }

    @Override // hl.b
    public Future d(a aVar) {
        f142d.fine("Invoking action in background: " + aVar);
        aVar.g(this);
        return f().j().submit(aVar);
    }

    @Override // hl.b
    public void e(UpnpHeader upnpHeader) {
        g(upnpHeader, m.c.intValue());
    }

    public bl.c f() {
        return this.a;
    }

    public void g(UpnpHeader upnpHeader, int i) {
        f142d.fine("Sending asynchronous search for: " + upnpHeader.a());
        f().h().execute(a().e(upnpHeader, i));
    }

    @Override // hl.b
    public yl.c getRegistry() {
        return this.c;
    }
}
