package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class y9 implements Runnable {
    public final /* synthetic */ i a;
    public final /* synthetic */ i.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f77c;
    public final /* synthetic */ String d;

    public /* synthetic */ y9(i iVar, i.b bVar, String str, String str2) {
        this.a = iVar;
        this.b = bVar;
        this.f77c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i.a(this.a, this.b, this.f77c, this.d);
    }
}
