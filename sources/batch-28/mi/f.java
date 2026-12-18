package mi;

/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class f implements hi.i0 {
    public final kotlin.coroutines.d a;

    public kotlin.coroutines.d getCoroutineContext() {
        return this.a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }

    public f(kotlin.coroutines.d dVar) {
        this.a = dVar;
    }
}
