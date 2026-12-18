package io.bidmachine;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class w4 implements Runnable {
    public final /* synthetic */ NetworkRegistryCallback a;

    public /* synthetic */ w4(NetworkRegistryCallback networkRegistryCallback) {
        this.a = networkRegistryCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkRegistry.a(this.a);
    }
}
