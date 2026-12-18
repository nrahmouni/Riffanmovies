package io.bidmachine;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class f2 implements Runnable {
    public final /* synthetic */ InitializationCallback a;

    public /* synthetic */ f2(InitializationCallback initializationCallback) {
        this.a = initializationCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onInitialized();
    }
}
