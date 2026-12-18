package com.applovin.impl.sdk;

import java.io.File;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f199a;
    public final /* synthetic */ File b;
    public final /* synthetic */ c.c c;
    public final /* synthetic */ c.a d;

    public /* synthetic */ b0(c cVar, File file, c.c cVar2, c.a aVar) {
        this.f199a = cVar;
        this.b = file;
        this.c = cVar2;
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c.a(this.f199a, this.b, this.c, this.d);
    }
}
