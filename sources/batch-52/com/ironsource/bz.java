package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class bz implements Runnable {
    public final /* synthetic */ gl a;
    public final /* synthetic */ String b;

    public /* synthetic */ bz(gl glVar, String str) {
        this.a = glVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl.n(this.a, this.b);
    }
}
