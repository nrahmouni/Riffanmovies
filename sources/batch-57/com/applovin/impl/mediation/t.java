package com.applovin.impl.mediation;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d.b f166a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ t(d.b bVar, int i, String str) {
        this.f166a = bVar;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.b.a(this.f166a, this.b, this.c);
    }
}
