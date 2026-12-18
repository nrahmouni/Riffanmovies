package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class M5 extends L5 {
    public final InterstitialAdEventListener a;

    public final void a(Object obj, Map map) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        wh.p.g(inMobiInterstitial, "ad");
        wh.p.g(map, "params");
        this.a.onAdClicked(inMobiInterstitial, map);
    }

    public M5(InterstitialAdEventListener interstitialAdEventListener) {
        wh.p.g(interstitialAdEventListener, "adEventListener");
        this.a = interstitialAdEventListener;
    }

    public final void b(Object obj, AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        wh.p.g(inMobiInterstitial, "ad");
        wh.p.g(adMetaInfo, "info");
        this.a.onAdLoadSucceeded(inMobiInterstitial, adMetaInfo);
    }

    public final void a(Object obj, AdMetaInfo adMetaInfo) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        wh.p.g(inMobiInterstitial, "ad");
        wh.p.g(adMetaInfo, "info");
        this.a.onAdFetchSuccessful(inMobiInterstitial, adMetaInfo);
    }

    public final void a(Object obj) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        wh.p.g(inMobiInterstitial, "ad");
        this.a.onAdImpression(inMobiInterstitial);
    }

    public final void a(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        wh.p.g(inMobiInterstitial, "ad");
        wh.p.g(inMobiAdRequestStatus, "status");
        this.a.onAdLoadFailed(inMobiInterstitial, inMobiAdRequestStatus);
    }

    public final void a(Object obj, String str) {
        InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) obj;
        wh.p.g(inMobiInterstitial, "ad");
        wh.p.g(str, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", InterstitialAdEventListener.class, InMobiInterstitial.class, String.class);
            wh.p.f(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), this.a, inMobiInterstitial, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
