package com.ironsource.sdk.controller;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class f0 implements Runnable {
    public final /* synthetic */ v.r a;
    public final /* synthetic */ String b;

    public /* synthetic */ f0(v.r rVar, String str) {
        this.a = rVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.r.a(this.a, this.b);
    }
}
