package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class id implements Runnable {
    public final /* synthetic */ s3 a;
    public final /* synthetic */ String b;

    public /* synthetic */ id(s3 s3Var, String str) {
        this.a = s3Var;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s3.f(this.a, this.b);
    }
}
