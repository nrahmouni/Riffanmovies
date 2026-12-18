package com.unity3d.services.ads.operation.show;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ ShowOperationState a;

    public /* synthetic */ c(ShowOperationState showOperationState) {
        this.a = showOperationState;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShowOperationState.c(this.a);
    }
}
