package hi;

/* JADX INFO: compiled from: CancellableContinuation.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x0 extends l {
    public final w0 a;

    public void g(Throwable th) {
        this.a.dispose();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        g((Throwable) obj);
        return ih.s.a;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.a + ']';
    }

    public x0(w0 w0Var) {
        this.a = w0Var;
    }
}
