package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class g30 implements Runnable {
    public final /* synthetic */ z a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ g30(z zVar, int i, String str) {
        this.a = zVar;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z.b(this.a, this.b, this.c);
    }
}
