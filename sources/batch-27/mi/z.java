package mi;

import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class z<T> extends hi.a<T> implements oh.c {
    public final mh.c<T> d;

    /* JADX WARN: Multi-variable type inference failed */
    public z(kotlin.coroutines.d dVar, mh.c<? super T> cVar) {
        super(dVar, true, true);
        this.d = cVar;
    }

    public final boolean q0() {
        return true;
    }

    public void Q(Object obj) {
        j.c(IntrinsicsKt__IntrinsicsJvmKt.d(this.d), hi.e0.a(obj, this.d), null, 2, null);
    }

    public void S0(Object obj) {
        mh.c<T> cVar = this.d;
        cVar.resumeWith(hi.e0.a(obj, cVar));
    }

    public final oh.c getCallerFrame() {
        mh.c<T> cVar = this.d;
        if (cVar instanceof oh.c) {
            return (oh.c) cVar;
        }
        return null;
    }
}
