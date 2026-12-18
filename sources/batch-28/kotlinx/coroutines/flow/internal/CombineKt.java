package kotlinx.coroutines.flow.internal;

import ih.s;
import ki.b;
import ki.c;
import vh.a;
import vh.q;

/* JADX INFO: compiled from: Combine.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class CombineKt {
    public static final <R, T> Object a(c<? super R> cVar, b<? extends T>[] bVarArr, a<T[]> aVar, q<? super c<? super R>, ? super T[], ? super mh.c<? super s>, ? extends Object> qVar, mh.c<? super s> cVar2) {
        Object objA = FlowCoroutineKt.a(new CombineKt$combineInternal$2(bVarArr, aVar, qVar, cVar, null), cVar2);
        return objA == nh.a.f() ? objA : s.a;
    }
}
