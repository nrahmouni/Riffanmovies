package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class hd implements Runnable {
    public final /* synthetic */ s3 a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f28c;

    public /* synthetic */ hd(s3 s3Var, String str, Runnable runnable) {
        this.a = s3Var;
        this.b = str;
        this.f28c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s3.c(this.a, this.b, this.f28c);
    }
}
