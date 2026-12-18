package com.ironsource;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class r00 implements Runnable {
    public final /* synthetic */ o5 a;
    public final /* synthetic */ c0 b;
    public final /* synthetic */ hw c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;
    public final /* synthetic */ int f;
    public final /* synthetic */ String g;
    public final /* synthetic */ long h;

    public /* synthetic */ r00(o5 o5Var, c0 c0Var, hw hwVar, int i, String str, int i2, String str2, long j) {
        this.a = o5Var;
        this.b = c0Var;
        this.c = hwVar;
        this.d = i;
        this.e = str;
        this.f = i2;
        this.g = str2;
        this.h = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o5.a.b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
