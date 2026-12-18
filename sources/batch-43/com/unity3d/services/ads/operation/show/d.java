package com.unity3d.services.ads.operation.show;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class d implements Runnable {
    public final /* synthetic */ ShowOperationState a;
    public final /* synthetic */ String b;

    public /* synthetic */ d(ShowOperationState showOperationState, String str) {
        this.a = showOperationState;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ShowOperationState.b(this.a, this.b);
    }
}
