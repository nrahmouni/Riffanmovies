package com.applovin.impl;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class q8 implements Runnable {
    public final /* synthetic */ b2.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f146b;

    public /* synthetic */ q8(b2.b bVar, int i) {
        this.a = bVar;
        this.f146b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b2.b.a(this.a, this.f146b);
    }
}
