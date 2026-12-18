package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class m5 extends f5 {
    private final AppLovinAdLoadListener i;

    public m5(t tVar, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        this(tVar, appLovinAdLoadListener, "TaskFetchNextAd", kVar);
    }

    public w4 a(JSONObject jSONObject) {
        return new s5(jSONObject, ((f5) this).g, this.i, ((w4) this).a);
    }

    public m5(t tVar, AppLovinAdLoadListener appLovinAdLoadListener, String str, com.applovin.impl.sdk.k kVar) {
        super(tVar, str, kVar);
        this.i = appLovinAdLoadListener;
    }

    public void a(int i, String str) {
        super.a(i, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.i;
        if (!(appLovinAdLoadListener instanceof g2)) {
            appLovinAdLoadListener.failedToReceiveAd(i);
        } else {
            ((g2) this.i).failedToReceiveAdV2(new AppLovinError(i, str));
        }
    }

    public String e() {
        return n0.a(((w4) this).a);
    }

    public String f() {
        return n0.b(((w4) this).a);
    }
}
