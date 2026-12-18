package com.unity3d.mediation;

import android.content.Context;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.yl;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.segment.LevelPlaySegment;
import com.vungle.ads.internal.Constants;
import java.util.List;
import org.json.JSONObject;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class LevelPlay {
    public static final LevelPlay INSTANCE = new LevelPlay();

    public enum AdFormat {
        BANNER("banner"),
        INTERSTITIAL(Constants.PLACEMENT_TYPE_INTERSTITIAL),
        REWARDED(Constants.PLACEMENT_TYPE_REWARDED),
        NATIVE_AD("nativeAd");

        private final String a;

        AdFormat(String str) {
            this.a = str;
        }

        public final String getValue() {
            return this.a;
        }
    }

    private LevelPlay() {
    }

    public static final void addImpressionDataListener(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        p.g(levelPlayImpressionDataListener, "listener");
        IronLog.API.info("adding listener: " + levelPlayImpressionDataListener.getClass().getSimpleName());
        yl.a.a(levelPlayImpressionDataListener);
    }

    public static final String getSdkVersion() {
        IronLog.API.info("");
        return "8.9.1";
    }

    public static final void init(Context context, LevelPlayInitRequest levelPlayInitRequest, LevelPlayInitListener levelPlayInitListener) {
        p.g(context, "context");
        p.g(levelPlayInitRequest, "initRequest");
        p.g(levelPlayInitListener, "listener");
        yl.a.a(context, levelPlayInitRequest, levelPlayInitListener);
    }

    public static final void launchTestSuite(Context context) {
        p.g(context, "context");
        IronLog.API.info("");
        com.ironsource.mediationsdk.p.j().b(context);
    }

    public static final void removeImpressionDataListener(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        p.g(levelPlayImpressionDataListener, "listener");
        IronLog.API.info("removing listener: " + levelPlayImpressionDataListener.getClass().getSimpleName());
        yl.a.b(levelPlayImpressionDataListener);
    }

    public static final void setAdaptersDebug(boolean z) {
        IronLog.API.info("enabled: " + z);
        com.ironsource.mediationsdk.p.j().setAdaptersDebug(z);
    }

    public static final void setConsent(boolean z) {
        IronLog.API.info("consent: " + z);
        com.ironsource.mediationsdk.p.j().a(z);
    }

    public static final boolean setDynamicUserId(String str) {
        p.g(str, "dynamicUserId");
        IronLog.API.info("dynamicUserId: " + str);
        return com.ironsource.mediationsdk.p.j().setDynamicUserId(str);
    }

    public static final void setMetaData(String str, String str2) {
        p.g(str, "key");
        p.g(str2, "value");
        IronLog.API.info("key = " + str + ", value = " + str2);
        yl.a.a(str, str2);
    }

    public static final void setMetaData(String str, List<String> list) {
        p.g(str, "key");
        p.g(list, "values");
        IronLog.API.info("key = " + str + ", values = " + list);
        com.ironsource.mediationsdk.p.j().a(str, list);
    }

    public static final void setNetworkData(String str, JSONObject jSONObject) {
        p.g(str, "networkKey");
        p.g(jSONObject, "networkData");
        IronLog.API.info("networkKey = " + str + ", networkData = " + jSONObject);
        com.ironsource.mediationsdk.p.j().b(str, jSONObject);
    }

    public static final void setSegment(LevelPlaySegment levelPlaySegment) {
        p.g(levelPlaySegment, "segment");
        IronLog.API.info("");
        yl.a.b(levelPlaySegment);
    }

    public static final void validateIntegration(Context context) {
        p.g(context, "context");
        IronLog.API.info("");
        IntegrationHelper.validateIntegration(context);
    }
}
