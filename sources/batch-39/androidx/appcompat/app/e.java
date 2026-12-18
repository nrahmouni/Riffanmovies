package androidx.appcompat.app;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ AppLocalesStorageHelper.SerialExecutor a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ e(AppLocalesStorageHelper.SerialExecutor serialExecutor, Runnable runnable) {
        this.a = serialExecutor;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AppLocalesStorageHelper.SerialExecutor.a(this.a, this.b);
    }
}
