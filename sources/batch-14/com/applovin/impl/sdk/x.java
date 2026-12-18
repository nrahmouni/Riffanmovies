package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class x implements d.a {
    public final /* synthetic */ AppLovinAdServiceImpl a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppLovinAdLoadListener f248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f249c;
    public final /* synthetic */ com.applovin.impl.t d;

    public /* synthetic */ x(AppLovinAdServiceImpl appLovinAdServiceImpl, AppLovinAdLoadListener appLovinAdLoadListener, JSONObject jSONObject, com.applovin.impl.t tVar) {
        this.a = appLovinAdServiceImpl;
        this.f248b = appLovinAdLoadListener;
        this.f249c = jSONObject;
        this.d = tVar;
    }

    public final void a(com.applovin.impl.sdk.ad.b bVar) {
        AppLovinAdServiceImpl.e(this.a, this.f248b, this.f249c, this.d, bVar);
    }
}
