package androidx.activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity.ReportFullyDrawnExecutorApi16Impl f32a;

    public /* synthetic */ f(ComponentActivity.ReportFullyDrawnExecutorApi16Impl reportFullyDrawnExecutorApi16Impl) {
        this.f32a = reportFullyDrawnExecutorApi16Impl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ComponentActivity.ReportFullyDrawnExecutorApi16Impl.a(this.f32a);
    }
}
