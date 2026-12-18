package androidx.lifecycle;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DispatchQueue f30a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ c(DispatchQueue dispatchQueue, Runnable runnable) {
        this.f30a = dispatchQueue;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DispatchQueue.a(this.f30a, this.b);
    }
}
