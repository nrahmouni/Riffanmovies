package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class kx implements Runnable {
    public final /* synthetic */ ur a;
    public final /* synthetic */ qr b;

    public /* synthetic */ kx(ur urVar, qr qrVar) {
        this.a = urVar;
        this.b = qrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cs.h(this.a, this.b);
    }
}
