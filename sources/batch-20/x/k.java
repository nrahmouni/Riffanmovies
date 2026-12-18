package x;

import fi.b0;
import java.util.List;
import org.fourthline.cling.model.gena.CancelReason;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.support.lastchange.LastChangeParser;

/* JADX INFO: compiled from: CastSubscriptionCallback.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class k extends hl.d {
    public final LastChangeParser f;
    public final r g;
    public final v.b h;

    public /* synthetic */ k(ql.l lVar, int i, LastChangeParser lastChangeParser, r rVar, int i2, wh.i iVar) {
        this(lVar, (i2 & 2) != 0 ? 1800 : i, lastChangeParser, rVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ql.l<?, ?> lVar, int i, LastChangeParser lastChangeParser, r rVar) {
        super(lVar, i);
        wh.p.g(lastChangeParser, "lastChangeParser");
        wh.p.g(rVar, "callback");
        this.f = lastChangeParser;
        this.g = rVar;
        this.h = v.b.b.a("SubscriptionCallback");
    }

    public static final void w(k kVar, kl.a aVar) {
        kVar.g.d(aVar.I());
    }

    public static final void x(k kVar, kl.a aVar) {
        kVar.g.b(aVar.I());
    }

    public static final void y(k kVar, kl.a aVar, dm.b bVar) {
        r rVar = kVar.g;
        String strI = aVar.I();
        wh.p.d(bVar);
        rVar.c(strI, bVar);
    }

    public static final void z(k kVar, kl.a aVar) {
        kVar.g.a(aVar.I());
    }

    public final String A(kl.a<?> aVar) {
        List listK0;
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(aVar.H().g().getType());
        sb.append("](");
        String strI = aVar.I();
        sb.append((strI == null || (listK0 = b0.K0(strI, new String[]{"-"}, false, 0, 6, null)) == null) ? null : (String) jh.b0.h0(listK0));
        sb.append(')');
        return sb.toString();
    }

    public void c(final kl.a<?> aVar, CancelReason cancelReason, UpnpResponse upnpResponse) {
        wh.p.g(aVar, "subscription");
        v.b.i(this.h, A(aVar) + " ended: " + cancelReason + ", " + upnpResponse, null, 2, null);
        s.a(new Runnable() { // from class: x.h
            @Override // java.lang.Runnable
            public final void run() {
                k.w(this.a, aVar);
            }
        });
    }

    public void f(final kl.a<?> aVar) {
        wh.p.g(aVar, "subscription");
        v.b.f(this.h, A(aVar) + " established", null, 2, null);
        s.a(new Runnable() { // from class: x.j
            @Override // java.lang.Runnable
            public final void run() {
                k.x(this.a, aVar);
            }
        });
    }

    public void g(kl.a<?> aVar) {
        List listA;
        dm.j jVar;
        Object objB;
        wh.p.g(aVar, "subscription");
        tl.d dVar = (tl.d) aVar.C().get("LastChange");
        String string = (dVar == null || (objB = dVar.b()) == null) ? null : objB.toString();
        if (string == null || b0.k0(string)) {
            return;
        }
        v.b.f(this.h, A(aVar) + " eventReceived: " + aVar.C().keySet(), null, 2, null);
        try {
            dm.a aVarP = this.f.p(string);
            List<dm.b> listB = (aVarP == null || (listA = aVarP.a()) == null || (jVar = (dm.j) jh.b0.X(listA)) == null) ? null : jVar.b();
            if (listB != null) {
                for (dm.b bVar : listB) {
                    v.b.f(this.h, "    value: [" + bVar.getClass().getSimpleName() + "] " + bVar, null, 2, null);
                    s.a(new g(this, aVar, bVar));
                }
            }
        } catch (Exception e) {
            v.b.i(this.h, A(aVar) + " currentValues: " + aVar.C(), null, 2, null);
            e.printStackTrace();
        }
    }

    public void h(kl.a<?> aVar, int i) {
        wh.p.g(aVar, "subscription");
        v.b.i(this.h, A(aVar) + " eventsMissed: " + i, null, 2, null);
    }

    public void l(final kl.a<?> aVar, UpnpResponse upnpResponse, Exception exc, String str) {
        wh.p.g(aVar, "subscription");
        v.b.c(this.h, A(aVar) + " failed:" + upnpResponse + ", " + exc + ", " + str, null, 2, null);
        s.a(new Runnable() { // from class: x.i
            @Override // java.lang.Runnable
            public final void run() {
                k.z(this.a, aVar);
            }
        });
    }
}
