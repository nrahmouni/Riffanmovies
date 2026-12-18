package w;

import android.os.Handler;
import android.os.Looper;
import jh.b0;
import wh.p;

/* JADX INFO: compiled from: DeviceRegistryImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class d extends yl.a {
    public final e a;
    public final v.b b;
    public final Handler c;

    public d(e eVar) {
        p.g(eVar, "deviceRegistryListener");
        this.a = eVar;
        this.b = v.b.b.a("DeviceRegistry");
        this.c = new Handler(Looper.getMainLooper());
    }

    public static final void n(d dVar, ql.a aVar) {
        dVar.a.b(aVar);
    }

    public static final void o(d dVar, ql.a aVar) {
        dVar.a.a(aVar);
    }

    public void j(yl.c cVar, ql.a<?, ?, ?> aVar) {
        p.g(cVar, "registry");
        p.g(aVar, "device");
        v.b.f(this.b, "deviceAdded: " + p(aVar), null, 2, null);
        this.c.post(new b(this, aVar));
    }

    public void k(yl.c cVar, final ql.a<?, ?, ?> aVar) {
        p.g(cVar, "registry");
        p.g(aVar, "device");
        v.b.i(this.b, "deviceRemoved: " + p(aVar), null, 2, null);
        this.c.post(new Runnable() { // from class: w.c
            @Override // java.lang.Runnable
            public final void run() {
                d.o(this.a, aVar);
            }
        });
    }

    public final String p(ql.a<?, ?, ?> aVar) {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(aVar.getType().getType());
        sb.append("][");
        sb.append(aVar.m().d());
        sb.append("][");
        String strA = aVar.r().b().a();
        p.f(strA, "getIdentifierString(...)");
        sb.append((String) b0.h0(fi.b0.K0(strA, new String[]{"-"}, false, 0, 6, null)));
        sb.append(']');
        return sb.toString();
    }
}
