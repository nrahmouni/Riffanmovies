package androidx.appcompat.widget;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Toolbar f40a;

    public /* synthetic */ m(Toolbar toolbar) {
        this.f40a = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f40a.invalidateMenu();
    }
}
