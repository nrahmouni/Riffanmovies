package androidx.core.content.res;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ResourcesCompat.FontCallback f55a;
    public final /* synthetic */ int b;

    public /* synthetic */ c(ResourcesCompat.FontCallback fontCallback, int i) {
        this.f55a = fontCallback;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ResourcesCompat.FontCallback.a(this.f55a, this.b);
    }
}
