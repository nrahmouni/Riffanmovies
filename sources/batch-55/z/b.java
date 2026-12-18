package z;

import em.g;
import org.fourthline.cling.support.model.TransportAction;
import wh.p;

/* JADX INFO: compiled from: AVTransportServiceImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class b extends zl.a {
    public final f c;

    public org.fourthline.cling.model.types.b[] a() {
        return new org.fourthline.cling.model.types.b[]{new org.fourthline.cling.model.types.b(0L)};
    }

    public b(f fVar) {
        p.g(fVar, "avTransportControl");
        this.c = fVar;
    }

    public TransportAction[] c(org.fourthline.cling.model.types.b bVar) {
        p.g(bVar, "instanceId");
        return this.c.d();
    }

    public em.b d(org.fourthline.cling.model.types.b bVar) {
        p.g(bVar, "instanceId");
        return this.c.f();
    }

    public em.c e(org.fourthline.cling.model.types.b bVar) {
        p.g(bVar, "instanceId");
        return this.c.a();
    }

    public em.d f(org.fourthline.cling.model.types.b bVar) {
        p.g(bVar, "instanceId");
        return this.c.e();
    }

    public em.f g(org.fourthline.cling.model.types.b bVar) {
        p.g(bVar, "instanceId");
        return this.c.b();
    }

    public g h(org.fourthline.cling.model.types.b bVar) {
        p.g(bVar, "instanceId");
        return this.c.c();
    }
}
