package com.applovin.impl.mediation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e.b f167a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ u(e.b bVar, int i, String str) {
        this.f167a = bVar;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.b.a(this.f167a, this.b, this.c);
    }
}
