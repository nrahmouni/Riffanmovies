package sg.bigo.ads.controller.a.b;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import sg.bigo.ads.common.g;
import sg.bigo.ads.controller.b.h;
import sg.bigo.ads.controller.g.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e extends c {
    public Pair<String, Integer> a;
    private final k.a i;

    public e(sg.bigo.ads.controller.a.b bVar, g gVar, sg.bigo.ads.controller.b.d dVar, h hVar) {
        super(bVar, gVar, dVar, hVar);
        this.a = null;
        this.i = new k.a() { // from class: sg.bigo.ads.controller.a.b.e.1
            public final void a(String str, int i, int i2, int i3, @NonNull String str2, @Nullable Map<String, Object> map) {
                e.this.h.set(false);
                e eVar = e.this;
                eVar.a(eVar.a, c.a(i3));
            }

            public final void a(String str, int i, String str2, @Nullable Map<String, Object> map) {
                e.this.h.set(false);
                e eVar = e.this;
                eVar.a(eVar.a, false);
            }
        };
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.common.n.e a() {
        return sg.bigo.ads.common.u.a.e.b();
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final void a(Pair<String, Integer> pair) {
        if (pair == null) {
            return;
        }
        this.h.set(true);
        this.a = pair;
        sg.bigo.ads.controller.a.b bVar = this.b;
        String str = (String) pair.first;
        k.a aVar = this.i;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        k kVar = new k(bVar.b, bVar, new sg.bigo.ads.controller.a.b.3(bVar, bVar.a.g, aVar));
        ((sg.bigo.ads.controller.g.a) kVar).i = str;
        kVar.b();
    }

    @Override // sg.bigo.ads.controller.a.b.c
    public final sg.bigo.ads.controller.a.a.b b() {
        return this.b.a.g;
    }
}
