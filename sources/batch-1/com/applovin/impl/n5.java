package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class n5 extends f5 {
    private final AppLovinNativeAdLoadListener i;

    public w4 a(JSONObject jSONObject) {
        return new u5(jSONObject, this.i, ((w4) this).a);
    }

    public void a(int i, String str) {
        super.a(i, str);
        this.i.onNativeAdLoadFailed(new AppLovinError(i, str));
    }

    public String e() {
        return n0.d(((w4) this).a);
    }

    public String f() {
        return n0.e(((w4) this).a);
    }

    public n5(t tVar, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super(tVar, str, kVar);
        this.i = appLovinNativeAdLoadListener;
    }
}
