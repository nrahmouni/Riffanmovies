package androidx.activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullyDrawnReporter f34a;

    public /* synthetic */ h(FullyDrawnReporter fullyDrawnReporter) {
        this.f34a = fullyDrawnReporter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FullyDrawnReporter.a(this.f34a);
    }
}
