package com.inmobi.media;

import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.ads.listeners.BannerAdEventListener;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class G1 extends F1 {
    public final BannerAdEventListener a;

    public final void a(Object obj, Map map) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        wh.p.g(inMobiBanner, "ad");
        wh.p.g(map, "params");
        this.a.onAdClicked(inMobiBanner, map);
    }

    public G1(BannerAdEventListener bannerAdEventListener) {
        wh.p.g(bannerAdEventListener, "adEventListener");
        this.a = bannerAdEventListener;
    }

    public final void b(Object obj, AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        wh.p.g(inMobiBanner, "ad");
        wh.p.g(adMetaInfo, "info");
        this.a.onAdLoadSucceeded(inMobiBanner, adMetaInfo);
    }

    public final void a(Object obj, AdMetaInfo adMetaInfo) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        wh.p.g(inMobiBanner, "ad");
        wh.p.g(adMetaInfo, "info");
        this.a.onAdFetchSuccessful(inMobiBanner, adMetaInfo);
    }

    public final void a(Object obj) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        wh.p.g(inMobiBanner, "ad");
        this.a.onAdImpression(inMobiBanner);
    }

    public final void a(Object obj, InMobiAdRequestStatus inMobiAdRequestStatus) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        wh.p.g(inMobiBanner, "ad");
        wh.p.g(inMobiAdRequestStatus, "status");
        wh.p.f(F1.class.getSimpleName(), "getSimpleName(...)");
        this.a.onAdLoadFailed(inMobiBanner, inMobiAdRequestStatus);
    }

    public final void a(Object obj, String str) {
        InMobiBanner inMobiBanner = (InMobiBanner) obj;
        wh.p.g(inMobiBanner, "ad");
        wh.p.g(str, "data");
        try {
            Class<?> cls = Class.forName("IMraidLog");
            Method declaredMethod = cls.getDeclaredMethod("imraidLog", BannerAdEventListener.class, InMobiBanner.class, String.class);
            wh.p.f(declaredMethod, "getDeclaredMethod(...)");
            declaredMethod.invoke(cls.newInstance(), this.a, inMobiBanner, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
