package com.applovin.impl.sdk;

import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f202a;
    public final /* synthetic */ List b;

    public /* synthetic */ c1(r rVar, List list) {
        this.f202a = rVar;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r.c(this.f202a, this.b);
    }
}
