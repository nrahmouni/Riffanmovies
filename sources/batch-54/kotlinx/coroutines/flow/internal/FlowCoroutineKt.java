package kotlinx.coroutines.flow.internal;

import hi.i0;
import ih.s;
import ki.b;
import ki.c;
import li.g;
import oh.f;
import vh.p;
import vh.q;

/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class FlowCoroutineKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<R> implements b<R> {
        public final /* synthetic */ q a;

        public a(q qVar) {
            this.a = qVar;
        }

        public Object collect(c<? super R> cVar, mh.c<? super s> cVar2) {
            Object objA = FlowCoroutineKt.a(new FlowCoroutineKt$scopedFlow$1$1(this.a, cVar, null), cVar2);
            return objA == nh.a.f() ? objA : s.a;
        }
    }

    public static final <R> Object a(p<? super i0, ? super mh.c<? super R>, ? extends Object> pVar, mh.c<? super R> cVar) {
        g gVar = new g(cVar.getContext(), cVar);
        Object objC = ni.b.c(gVar, gVar, pVar);
        if (objC == nh.a.f()) {
            f.c(cVar);
        }
        return objC;
    }

    public static final <R> b<R> b(q<? super i0, ? super c<? super R>, ? super mh.c<? super s>, ? extends Object> qVar) {
        return new a(qVar);
    }
}
