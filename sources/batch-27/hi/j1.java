package hi;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class j1 extends l {
    public final vh.l<Throwable, ih.s> a;

    public void g(Throwable th) {
        this.a.invoke(th);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        g((Throwable) obj);
        return ih.s.a;
    }

    public String toString() {
        return "InvokeOnCancel[" + k0.a(this.a) + '@' + k0.b(this) + ']';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j1(vh.l<? super Throwable, ih.s> lVar) {
        this.a = lVar;
    }
}
