package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class p00 implements Runnable {
    public final /* synthetic */ o4 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ o4.d c;

    public /* synthetic */ p00(o4 o4Var, String str, o4.d dVar) {
        this.a = o4Var;
        this.b = str;
        this.c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o4.c.c(this.a, this.b, this.c);
    }
}
