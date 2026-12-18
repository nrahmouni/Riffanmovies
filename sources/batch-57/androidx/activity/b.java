package androidx.activity;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f28a;

    public /* synthetic */ b(ComponentActivity componentActivity) {
        this.f28a = componentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f28a.invalidateMenu();
    }
}
