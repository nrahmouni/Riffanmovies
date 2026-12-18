package kotlinx.coroutines.flow;

import ih.s;
import ki.b;
import ki.c;
import kotlinx.coroutines.flow.internal.CombineKt;
import vh.q;

/* JADX INFO: compiled from: Zip.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class FlowKt__ZipKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<R> implements b<R> {
        public final /* synthetic */ b a;
        public final /* synthetic */ b b;
        public final /* synthetic */ q c;

        public Object collect(c<? super R> cVar, mh.c<? super s> cVar2) {
            Object objA = CombineKt.a(cVar, new b[]{this.a, this.b}, FlowKt__ZipKt.c(), new FlowKt__ZipKt$combine$1$1(this.c, null), cVar2);
            return objA == nh.a.f() ? objA : s.a;
        }

        public a(b bVar, b bVar2, q qVar) {
            this.a = bVar;
            this.b = bVar2;
            this.c = qVar;
        }
    }

    public static final <T1, T2, R> b<R> b(b<? extends T1> bVar, b<? extends T2> bVar2, q<? super T1, ? super T2, ? super mh.c<? super R>, ? extends Object> qVar) {
        return new a(bVar, bVar2, qVar);
    }

    public static final <T> vh.a<T[]> c() {
        return new vh.a() { // from class: kotlinx.coroutines.flow.FlowKt__ZipKt$nullArrayFactory$1
            public final Void invoke() {
                return null;
            }
        };
    }
}
