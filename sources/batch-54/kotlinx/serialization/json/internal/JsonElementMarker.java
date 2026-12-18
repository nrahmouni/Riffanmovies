package kotlinx.serialization.json.internal;

import ti.f;
import vi.c0;
import wh.p;

/* JADX INFO: compiled from: JsonElementMarker.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class JsonElementMarker {
    public final c0 a;
    public boolean b;

    public JsonElementMarker(f fVar) {
        p.g(fVar, "descriptor");
        this.a = new c0(fVar, new JsonElementMarker$origin$1(this));
    }

    public final boolean b() {
        return this.b;
    }

    public final void c(int i) {
        this.a.a(i);
    }

    public final int d() {
        return this.a.d();
    }

    public final boolean e(f fVar, int i) {
        boolean z;
        if (!fVar.i(i) && fVar.d(i).b()) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        return z;
    }
}
