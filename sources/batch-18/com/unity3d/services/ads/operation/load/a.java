package com.unity3d.services.ads.operation.load;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ LoadOperationState a;

    public /* synthetic */ a(LoadOperationState loadOperationState) {
        this.a = loadOperationState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LoadModuleDecoratorTimeout.a(this.a);
    }
}
