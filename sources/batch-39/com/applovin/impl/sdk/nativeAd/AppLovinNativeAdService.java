package com.applovin.impl.sdk.nativeAd;

import android.text.TextUtils;
import com.applovin.impl.l2;
import com.applovin.impl.l5;
import com.applovin.impl.n0;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.u5;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class AppLovinNativeAdService {
    private static final String TAG = "AppLovinNativeAdService";
    private final o logger;
    private final k sdk;

    public void loadNextAdForAdToken(String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener) {
        String strTrim = str != null ? str.trim() : null;
        if (TextUtils.isEmpty(strTrim)) {
            o.h(TAG, "Empty ad token");
            l2.b(appLovinNativeAdLoadListener, new AppLovinError(-8, "Empty ad token"));
            return;
        }
        com.applovin.impl.j jVar = new com.applovin.impl.j(strTrim, this.sdk);
        if (jVar.c() == com.applovin.impl.j.a.c) {
            if (o.a()) {
                this.logger.a(TAG, "Loading next ad for token: " + jVar);
            }
            this.sdk.q0().a(new l5(jVar, appLovinNativeAdLoadListener, this.sdk), r5.b.a);
            return;
        }
        if (jVar.c() != com.applovin.impl.j.a.d) {
            AppLovinError appLovinError = new AppLovinError(-8, "Invalid token type");
            o.h(TAG, "Invalid token type");
            l2.b(appLovinNativeAdLoadListener, appLovinError);
            return;
        }
        JSONObject jSONObjectA = jVar.a();
        if (jSONObjectA == null) {
            String str2 = "Unable to retrieve ad response JSON from token: " + jVar.b();
            AppLovinError appLovinError2 = new AppLovinError(-8, str2);
            o.h(TAG, str2);
            l2.b(appLovinNativeAdLoadListener, appLovinError2);
            return;
        }
        n0.c(jSONObjectA, this.sdk);
        n0.b(jSONObjectA, this.sdk);
        n0.a(jSONObjectA, this.sdk);
        if (JsonUtils.getJSONArray(jSONObjectA, "ads", new JSONArray()).length() > 0) {
            if (o.a()) {
                this.logger.a(TAG, "Rendering ad for token: " + jVar);
            }
            this.sdk.q0().a(new u5(jSONObjectA, appLovinNativeAdLoadListener, this.sdk), r5.b.a);
            return;
        }
        if (o.a()) {
            this.logger.b(TAG, "No ad returned from the server for token: " + jVar);
        }
        l2.b(appLovinNativeAdLoadListener, AppLovinError.NO_FILL);
    }

    public AppLovinNativeAdService(k kVar) {
        this.sdk = kVar;
        this.logger = kVar.O();
    }
}
