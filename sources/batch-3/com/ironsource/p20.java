package com.ironsource;

import com.unity3d.ironsourceads.InitListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class p20 implements Runnable {
    public final /* synthetic */ qr a;
    public final /* synthetic */ InitListener b;

    public /* synthetic */ p20(qr qrVar, InitListener initListener) {
        this.a = qrVar;
        this.b = initListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yj.c(this.a, this.b);
    }
}
