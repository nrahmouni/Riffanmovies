package com.applovin.impl.sdk;

import android.adservices.topics.GetTopicsRequest;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class f1 implements Runnable {
    public final /* synthetic */ r a;
    public final /* synthetic */ GetTopicsRequest b;

    public /* synthetic */ f1(r rVar, GetTopicsRequest getTopicsRequest) {
        this.a = rVar;
        this.b = getTopicsRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r.f(this.a, this.b);
    }
}
