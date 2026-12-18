package com.unity3d.ironsourceads;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import com.ironsource.yj;
import com.opensource.svgaplayer.proto.ShapeEntity;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class IronSourceAds {
    public static final IronSourceAds INSTANCE = new IronSourceAds();

    public enum AdFormat {
        BANNER("Banner"),
        INTERSTITIAL("Interstitial"),
        REWARDED("RewardedVideo");

        private final String a;

        AdFormat(String str) {
            this.a = str;
        }

        public final String getValue() {
            return this.a;
        }
    }

    private IronSourceAds() {
    }

    public static final void enableDebugMode(boolean z) {
        IronLog.API.info("enabled: " + z);
        p.j().setAdaptersDebug(z);
    }

    public static final String getSdkVersion() {
        IronLog.API.info(ShapeEntity.ShapeArgs.DEFAULT_D);
        return "8.9.1";
    }

    public static final void init(Context context, InitRequest initRequest, InitListener initListener) {
        wh.p.g(context, "context");
        wh.p.g(initRequest, "initRequest");
        wh.p.g(initListener, "initializationListener");
        yj.a.a(context, initRequest, initListener);
    }

    public static final void setConsent(boolean z) {
        IronLog.API.info("consent: " + z);
        p.j().a(z);
    }

    public static final void setMetaData(String str, String str2) {
        wh.p.g(str, "key");
        wh.p.g(str2, "value");
        IronLog.API.info("key = " + str + ", value = " + str2);
        yj.a.a(str, str2);
    }

    public static final void setMetaData(String str, List<String> list) {
        wh.p.g(str, "key");
        wh.p.g(list, "values");
        IronLog.API.info("key = " + str + ", values = " + list);
        p.j().a(str, list);
    }
}
