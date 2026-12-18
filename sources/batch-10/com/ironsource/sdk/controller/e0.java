package com.ironsource.sdk.controller;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class e0 implements Runnable {
    public final /* synthetic */ v.r a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ e0(v.r rVar, boolean z, String str) {
        this.a = rVar;
        this.b = z;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.r.b(this.a, this.b, this.c);
    }
}
