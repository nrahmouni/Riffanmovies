package com.ironsource;

import android.app.Activity;
import android.content.Context;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseWrapper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.sdk.LevelPlayBannerListener;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import com.unity3d.mediation.LevelPlayAdSize;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class qu {
    public static final qu a = new qu();

    private qu() {
    }

    private final JSONObject a(String str, String str2) {
        return new JSONObject(kotlin.collections.a.k(new Pair[]{ih.i.a(gu.b, str), ih.i.a("sdkVersion", str2)}));
    }

    public final int a() {
        return qm.r.d().f().k();
    }

    public final ISBannerSize a(String str, int i, int i2) {
        return new ISBannerSize(str, i, i2);
    }

    public final IronSourceBannerLayout a(Activity activity, ISBannerSize iSBannerSize) {
        wh.p.g(activity, "activity");
        wh.p.g(iSBannerSize, sh.f);
        IronSourceBannerLayout ironSourceBannerLayoutB = com.ironsource.mediationsdk.p.j().b(activity, iSBannerSize);
        wh.p.f(ironSourceBannerLayoutB, "getInstance().createBanner(activity, size)");
        return ironSourceBannerLayoutB;
    }

    public final String a(Context context) {
        wh.p.g(context, "context");
        return a4.a(context, c(context));
    }

    public final String a(NetworkSettings networkSettings) {
        wh.p.g(networkSettings, "networkSettings");
        String providerDefaultInstance = networkSettings.getProviderDefaultInstance();
        return providerDefaultInstance == null ? new String() : providerDefaultInstance;
    }

    public final String a(Placement placement) {
        String placementName;
        return (placement == null || (placementName = placement.getPlacementName()) == null) ? new String() : placementName;
    }

    public final String a(String str) {
        List listK0;
        wh.p.g(str, "key");
        try {
            if (fi.b0.U(str, "-", false, 2, null)) {
                String str2 = (String) jh.b0.h0(fi.b0.K0(str, new String[]{"-"}, false, 0, 6, null));
                if (!fi.b0.U(str2, "_", false, 2, null)) {
                    return str2;
                }
                listK0 = fi.b0.K0(str2, new String[]{"_"}, false, 0, 6, null);
            } else {
                if (!fi.b0.U(str, "_", false, 2, null)) {
                    return str;
                }
                listK0 = fi.b0.K0(str, new String[]{"_"}, false, 0, 6, null);
            }
            return (String) jh.b0.W(listK0);
        } catch (Exception e) {
            n9.d().a(e);
            IronLog.INTERNAL.error(e.getMessage());
            return str;
        }
    }

    public final JSONObject a(boolean z) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z);
        wh.p.f(mediationAdditionalData, "getMediationAdditionalData(isDemandOnlyMode)");
        return mediationAdditionalData;
    }

    public final void a(int i, JSONObject jSONObject) {
        wh.p.g(jSONObject, vi.a);
        er.i().a(new wb(i, jSONObject));
    }

    public final void a(Activity activity) {
        if (activity != null) {
            IronSource.showInterstitial(activity);
        } else {
            IronSource.showInterstitial();
        }
    }

    public final void a(IronSource.AD_UNIT ad_unit, ju juVar) {
        wh.p.g(ad_unit, com.ironsource.mediationsdk.d.w);
        wh.p.g(juVar, "loadAdConfig");
        com.ironsource.mediationsdk.p.j().a(ad_unit, juVar);
    }

    public final void a(IronSourceBannerLayout ironSourceBannerLayout) {
        IronSource.destroyBanner(ironSourceBannerLayout);
    }

    public final void a(LevelPlayBannerListener levelPlayBannerListener) {
        s5.a().b(levelPlayBannerListener);
    }

    public final void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        wg.a().b(levelPlayInterstitialListener);
    }

    public final void a(LevelPlayRewardedVideoBaseListener levelPlayRewardedVideoBaseListener) {
        hq.a().b(levelPlayRewardedVideoBaseListener);
    }

    public final boolean a(NetworkSettings networkSettings, IronSource.AD_UNIT ad_unit) {
        wh.p.g(networkSettings, "networkSettings");
        wh.p.g(ad_unit, com.ironsource.mediationsdk.d.w);
        return networkSettings.isBidder(ad_unit);
    }

    public final LevelPlayAdSize b(String str, int i, int i2) {
        if ((str == null || str.length() == 0) || wh.p.b(str, "CUSTOM")) {
            return LevelPlayAdSize.Companion.createCustomSize(i, i2);
        }
        return wh.p.b(str, "RECTANGLE") ? LevelPlayAdSize.MEDIUM_RECTANGLE : LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(str);
    }

    public final String b(Context context) {
        wh.p.g(context, "context");
        return a4.b(context, c(context));
    }

    public final JSONObject b() {
        JSONObject jSONObjectB = ge.a().b();
        wh.p.f(jSONObjectB, "getProperties().toJSON()");
        return jSONObjectB;
    }

    public final void b(Activity activity) {
        if (activity != null) {
            IronSource.showRewardedVideo(activity);
        } else {
            IronSource.showRewardedVideo();
        }
    }

    public final void b(IronSourceBannerLayout ironSourceBannerLayout) {
        IronSource.loadBanner(ironSourceBannerLayout);
    }

    public final void b(String str) {
        wh.p.g(str, "message");
        IronLog.INTERNAL.error(str);
    }

    public final String c(Context context) {
        wh.p.g(context, "context");
        return a4.g(context);
    }

    public final JSONObject c() {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        try {
            ConcurrentHashMap concurrentHashMapE = com.ironsource.mediationsdk.c.b().e();
            wh.p.f(concurrentHashMapE, "networkAdaptersMap");
            for (Map.Entry entry : concurrentHashMapE.entrySet()) {
                if (((AdapterBaseWrapper) entry.getValue()).getAdapterBaseInterface() != null) {
                    qu quVar = a;
                    Object key = entry.getKey();
                    wh.p.f(key, "entry.key");
                    String strA = quVar.a((String) key);
                    AdapterBaseInterface adapterBaseInterface = ((AdapterBaseWrapper) entry.getValue()).getAdapterBaseInterface();
                    wh.p.f(adapterBaseInterface, "entry.value.adapterBaseInterface");
                    String adapterVersion = adapterBaseInterface.getAdapterVersion();
                    wh.p.f(adapterVersion, "adapterBaseInterface.adapterVersion");
                    jSONObjectJsonObjectInit.putOpt(strA, quVar.a(adapterVersion, adapterBaseInterface.getNetworkSDKVersion()));
                }
            }
        } catch (Exception e) {
            n9.d().a(e);
        }
        return jSONObjectJsonObjectInit;
    }

    public final ConcurrentHashMap<String, List<String>> d() {
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.putAll(com.ironsource.mediationsdk.c.b().d());
        concurrentHashMap.putAll(tk.b().c());
        return concurrentHashMap;
    }

    public final boolean e() {
        return IronSource.isInterstitialReady();
    }

    public final boolean f() {
        return IronSource.isRewardedVideoAvailable();
    }

    public final void g() {
        IronSource.loadInterstitial();
    }

    public final void h() {
        IronSource.loadRewardedVideo();
    }

    public final void i() {
        com.ironsource.mediationsdk.p.j().O();
    }
}
