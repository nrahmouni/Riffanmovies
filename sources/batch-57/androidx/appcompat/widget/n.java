package androidx.appcompat.widget;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Toolbar f41a;

    public /* synthetic */ n(Toolbar toolbar) {
        this.f41a = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f41a.collapseActionView();
    }
}
