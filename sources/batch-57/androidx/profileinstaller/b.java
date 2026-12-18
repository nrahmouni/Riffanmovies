package androidx.profileinstaller;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProfileInstaller.DiagnosticsCallback f82a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b(ProfileInstaller.DiagnosticsCallback diagnosticsCallback, int i, Object obj) {
        this.f82a = diagnosticsCallback;
        this.b = i;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ProfileInstaller.b(this.f82a, this.b, this.c);
    }
}
