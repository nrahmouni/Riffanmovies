package androidx.core.content;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ UnusedAppRestrictionsBackportServiceConnection f52a;

    public /* synthetic */ c0(UnusedAppRestrictionsBackportServiceConnection unusedAppRestrictionsBackportServiceConnection) {
        this.f52a = unusedAppRestrictionsBackportServiceConnection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f52a.disconnectFromService();
    }
}
