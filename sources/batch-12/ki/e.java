package ki;

import kotlinx.coroutines.flow.CallbackFlowBuilder;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<T> implements b<T> {
        public final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        public Object collect(c<? super T> cVar, mh.c<? super ih.s> cVar2) {
            Object objEmit = cVar.emit(this.a, cVar2);
            return objEmit == nh.a.f() ? objEmit : ih.s.a;
        }
    }

    public static final <T> b<T> a(vh.p<? super ji.j<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return new CallbackFlowBuilder(pVar, null, 0, null, 14, null);
    }

    public static final <T> b<T> b(vh.p<? super ji.j<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return new ki.a(pVar, null, 0, null, 14, null);
    }

    public static final <T> b<T> c(vh.p<? super c<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        return new k(pVar);
    }

    public static final <T> b<T> d(T t) {
        return new a(t);
    }
}
