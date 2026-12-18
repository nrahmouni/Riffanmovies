package sg.bigo.ads.controller.a.b;

import sg.bigo.ads.api.a.i;
import sg.bigo.ads.common.g;
import sg.bigo.ads.controller.a.j;
import sg.bigo.ads.controller.b.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    private sg.bigo.ads.controller.a.b a;
    private g b;
    private sg.bigo.ads.controller.b.d c;
    private h d;
    private sg.bigo.ads.controller.e.e e;
    private c f;
    private c g;
    private c h;

    public static class a {
        private static final d a = new d();
    }

    public final void a(String str, j jVar, j jVar2) {
        c cVar;
        if (str == null || jVar == null || jVar2 == null) {
            return;
        }
        if (!(i.a.x() && i.a.y() > 0 && i.a.z() > 0 && i.a.A() > 0) || this.a == null) {
            return;
        }
        if (str.equals("/Ad/GetSDKConfig")) {
            if (jVar.d() == 1) {
                return;
            }
            if (this.f == null) {
                this.f = new e(this.a, this.b, this.c, this.d);
            }
            cVar = this.f;
        } else {
            if (!str.equals("/Ad/ReportUniBaina")) {
                if (jVar.d() != 1) {
                    if (this.h == null) {
                        this.h = new sg.bigo.ads.controller.a.b.a(this.a, this.b, this.c, this.d);
                    }
                    c cVar2 = this.h;
                    ((sg.bigo.ads.controller.a.b.a) cVar2).a = this.e;
                    cVar2.c();
                    return;
                }
                return;
            }
            if (jVar.d() == 1) {
                return;
            }
            if (this.g == null) {
                this.g = new b(this.a, this.b, this.c, this.d);
            }
            cVar = this.g;
        }
        cVar.c();
    }

    public final void a(sg.bigo.ads.controller.a.b bVar, g gVar, sg.bigo.ads.controller.b.d dVar, h hVar, sg.bigo.ads.controller.e.e eVar) {
        this.a = bVar;
        this.b = gVar;
        this.c = dVar;
        this.d = hVar;
        this.e = eVar;
    }
}
