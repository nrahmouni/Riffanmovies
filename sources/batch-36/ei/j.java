package ei;

import java.util.Iterator;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: SequenceBuilder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class j {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Sequences.kt */
    public static final class a<T> implements g<T> {
        public final /* synthetic */ vh.p a;

        public a(vh.p pVar) {
            this.a = pVar;
        }

        @Override // ei.g
        public Iterator<T> iterator() {
            return j.a(this.a);
        }
    }

    public static final <T> Iterator<T> a(vh.p<? super i<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        wh.p.g(pVar, "block");
        h hVar = new h();
        hVar.h(IntrinsicsKt__IntrinsicsJvmKt.b(pVar, hVar, hVar));
        return hVar;
    }

    public static final <T> g<T> b(vh.p<? super i<? super T>, ? super mh.c<? super ih.s>, ? extends Object> pVar) {
        wh.p.g(pVar, "block");
        return new a(pVar);
    }
}
