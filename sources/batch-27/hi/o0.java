package hi;

import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: Delay.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class o0 {
    public static final Object a(long j, mh.c<? super ih.s> cVar) {
        if (j <= 0) {
            return ih.s.a;
        }
        o oVar = new o(IntrinsicsKt__IntrinsicsJvmKt.d(cVar), 1);
        oVar.E();
        if (j < Long.MAX_VALUE) {
            c(oVar.getContext()).p(j, oVar);
        }
        Object objY = oVar.y();
        if (objY == nh.a.f()) {
            oh.f.c(cVar);
        }
        return objY == nh.a.f() ? objY : ih.s.a;
    }

    public static final kotlinx.coroutines.d c(kotlin.coroutines.d dVar) {
        kotlin.coroutines.d.b bVar = dVar.get(kotlin.coroutines.c.Z7);
        kotlinx.coroutines.d dVar2 = bVar instanceof kotlinx.coroutines.d ? (kotlinx.coroutines.d) bVar : null;
        return dVar2 == null ? l0.a() : dVar2;
    }

    public static final long d(long j) {
        if (gi.b.h(j, gi.b.b.c()) > 0) {
            return ci.i.c(gi.b.q(j), 1L);
        }
        return 0L;
    }

    public static final Object b(long j, mh.c<? super ih.s> cVar) {
        Object objA = a(d(j), cVar);
        if (objA == nh.a.f()) {
            return objA;
        }
        return ih.s.a;
    }
}
