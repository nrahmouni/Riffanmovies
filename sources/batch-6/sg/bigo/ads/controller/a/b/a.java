package sg.bigo.ads.controller.a.b;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import sg.bigo.ads.common.g;
import sg.bigo.ads.common.utils.q;
import sg.bigo.ads.controller.b.h;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a extends c {
    public sg.bigo.ads.controller.e.e a;

    public a(sg.bigo.ads.controller.a.b bVar, g gVar, sg.bigo.ads.controller.b.d dVar, h hVar) {
        super(bVar, gVar, dVar, hVar);
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.common.n.e a() {
        return sg.bigo.ads.common.u.a.e.d();
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final void a(final Pair<String, Integer> pair) {
        g gVar;
        if (pair == null || (gVar = this.c) == null || this.d == null || this.e == null) {
            return;
        }
        String strA = gVar.a();
        if (q.a(strA) || !sg.bigo.ads.controller.e.c.a().a(strA)) {
            sg.bigo.ads.common.t.a.a(0, 3, "GlobalConfig", "app key is empty or invalid");
            return;
        }
        this.h.set(true);
        sg.bigo.ads.controller.g.h hVar = new sg.bigo.ads.controller.g.h(this.c, this.b, sg.bigo.ads.controller.b.e.E(), new sg.bigo.ads.controller.b() { // from class: sg.bigo.ads.controller.a.b.a.1
            public final void a(int i, int i2, int i3, @NonNull String str, @Nullable Object obj) {
                a.this.h.set(false);
                a.this.a(pair, c.a(i3));
            }

            public final void a(int i, @NonNull String str) {
                a.this.h.set(false);
                sg.bigo.ads.controller.e.e eVar = a.this.a;
                if (eVar != null) {
                    eVar.a(i, str, true);
                }
                a.this.a(pair, false);
            }
        });
        ((sg.bigo.ads.controller.g.a) hVar).i = (String) pair.first;
        hVar.b();
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.controller.a.a.b b() {
        return this.b.a.i;
    }
}
