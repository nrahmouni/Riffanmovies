package kotlinx.coroutines.flow;

import hi.h;
import hi.i0;
import hi.m1;
import ih.s;
import ki.b;
import ki.d;
import li.k;
import mh.c;
import vh.p;

/* JADX INFO: compiled from: Collect.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class FlowKt__CollectKt {
    public static final Object a(b<?> bVar, c<? super s> cVar) {
        Object objCollect = bVar.collect(k.a, cVar);
        return objCollect == nh.a.f() ? objCollect : s.a;
    }

    public static final <T> m1 d(b<? extends T> bVar, i0 i0Var) {
        return h.d(i0Var, null, null, new FlowKt__CollectKt$launchIn$1(bVar, null), 3, null);
    }

    public static final <T> Object b(b<? extends T> bVar, p<? super T, ? super c<? super s>, ? extends Object> pVar, c<? super s> cVar) {
        Object objI = d.i(d.d(d.x(bVar, pVar), 0, null, 2, null), cVar);
        if (objI == nh.a.f()) {
            return objI;
        }
        return s.a;
    }

    public static final <T> Object c(ki.c<? super T> cVar, b<? extends T> bVar, c<? super s> cVar2) {
        d.p(cVar);
        Object objCollect = bVar.collect(cVar, cVar2);
        if (objCollect == nh.a.f()) {
            return objCollect;
        }
        return s.a;
    }
}
