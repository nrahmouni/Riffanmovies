package com.applovin.impl.mediation;

import com.applovin.mediation.adapter.MaxAdapter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h.c f49a;
    public final /* synthetic */ MaxAdapter.InitializationStatus b;
    public final /* synthetic */ String c;

    public /* synthetic */ b1(h.c cVar, MaxAdapter.InitializationStatus initializationStatus, String str) {
        this.f49a = cVar;
        this.b = initializationStatus;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.c.a(this.f49a, this.b, this.c);
    }
}
