package com.vungle.ads.internal.network;

import okhttp3.Interceptor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class b implements Interceptor {
    public final /* synthetic */ VungleApiClient a;

    public /* synthetic */ b(VungleApiClient vungleApiClient) {
        this.a = vungleApiClient;
    }

    public final okhttp3.Response intercept(Interceptor.Chain chain) {
        return VungleApiClient.a(this.a, chain);
    }
}
