package io.bidmachine.rendering.internal.state;

import hi.i0;
import hi.i2;
import hi.j0;
import io.bidmachine.rendering.internal.h;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b implements i0, a.b {
    private final a a;
    private final kotlin.coroutines.d b;

    public b(a aVar, h hVar) {
        p.g(aVar, "adState");
        p.g(hVar, "coroutineDispatchers");
        this.a = aVar;
        this.b = i2.b(null, 1, null).plus(hVar.e());
        if (aVar.h()) {
            j0.d(this, null, 1, null);
        } else {
            aVar.a(this);
        }
    }

    public void a(a aVar, a.a aVar2) {
        p.g(aVar, "source");
        p.g(aVar2, "event");
        if (aVar2 == a.a.l && p.b(this.a, aVar)) {
            j0.d(this, null, 1, null);
            aVar.b(this);
        }
    }

    public kotlin.coroutines.d getCoroutineContext() {
        return this.b;
    }
}
