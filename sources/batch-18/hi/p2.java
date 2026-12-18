package hi;

import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: Yield.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class p2 {
    public static final Object a(mh.c<? super ih.s> cVar) {
        mi.i iVar;
        Object objF;
        kotlin.coroutines.d context = cVar.getContext();
        p1.h(context);
        mh.c cVarD = IntrinsicsKt__IntrinsicsJvmKt.d(cVar);
        if (cVarD instanceof mi.i) {
            iVar = (mi.i) cVarD;
        } else {
            iVar = null;
        }
        if (iVar == null) {
            objF = ih.s.a;
        } else {
            if (iVar.d.isDispatchNeeded(context)) {
                iVar.o(context, ih.s.a);
            } else {
                kotlinx.coroutines.i iVar2 = new kotlinx.coroutines.i();
                kotlin.coroutines.d dVarPlus = context.plus(iVar2);
                ih.s sVar = ih.s.a;
                iVar.o(dVarPlus, sVar);
                if (!iVar2.a || mi.j.d(iVar)) {
                    objF = nh.a.f();
                } else {
                    objF = sVar;
                }
            }
            objF = nh.a.f();
        }
        if (objF == nh.a.f()) {
            oh.f.c(cVar);
        }
        if (objF == nh.a.f()) {
            return objF;
        }
        return ih.s.a;
    }
}
