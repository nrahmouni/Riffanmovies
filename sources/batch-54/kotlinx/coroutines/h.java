package kotlinx.coroutines;

/* JADX INFO: compiled from: Unconfined.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class h extends CoroutineDispatcher {
    public static final h a = new h();

    public boolean isDispatchNeeded(kotlin.coroutines.d dVar) {
        return false;
    }

    public String toString() {
        return "Dispatchers.Unconfined";
    }

    public void dispatch(kotlin.coroutines.d dVar, Runnable runnable) {
        i iVar = (i) dVar.get(i.b);
        if (iVar == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        iVar.a = true;
    }

    public CoroutineDispatcher limitedParallelism(int i) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
