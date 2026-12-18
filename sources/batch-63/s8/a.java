package s8;

import androidx.annotation.Nullable;
import com.mgs.carparking.androidupnp.service.ClingUpnpService;
import q8.e;
import q8.f;
import ul.j;
import ul.s;
import ul.w;
import ul.y;

/* JADX INFO: compiled from: ClingManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a {
    public static final s c = new y("AVTransport");
    public static final s d = new y("RenderingControl");
    public static final j e = new w("MediaRenderer");
    public static a f = null;
    public ClingUpnpService a;
    public c b;

    public static a c() {
        if (t8.c.b(f)) {
            f = new a();
        }
        return f;
    }

    public void a() {
        this.a.onDestroy();
        this.b.destroy();
    }

    @Nullable
    public e b() {
        if (t8.c.b(this.a)) {
            return null;
        }
        q8.a.c().d(this.a.c());
        return q8.a.c();
    }

    public yl.c d() {
        return this.a.d();
    }

    public f e() {
        if (t8.c.b(this.b)) {
            return null;
        }
        return this.b.a();
    }

    public ClingUpnpService f() {
        return this.a;
    }

    public void g() {
        if (t8.c.b(this.a)) {
            return;
        }
        this.a.c().b();
    }

    public void h(c cVar) {
        this.b = cVar;
    }

    public void i(ClingUpnpService clingUpnpService) {
        this.a = clingUpnpService;
    }
}
