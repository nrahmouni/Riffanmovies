package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class fy implements Runnable {
    public final /* synthetic */ ed a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ fy(ed edVar, int i, String str) {
        this.a = edVar;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ed.M(this.a, this.b, this.c);
    }
}
