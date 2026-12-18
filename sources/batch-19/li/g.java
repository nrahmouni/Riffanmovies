package li;

import kotlinx.coroutines.flow.internal.ChildCancelledException;
import mi.z;

/* JADX INFO: compiled from: FlowCoroutine.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class g<T> extends z<T> {
    public boolean Z(Throwable th) {
        if (th instanceof ChildCancelledException) {
            return true;
        }
        return U(th);
    }

    public g(kotlin.coroutines.d dVar, mh.c<? super T> cVar) {
        super(dVar, cVar);
    }
}
