package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.util.UUID;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class sl extends el implements an {
    private final UUID d;
    private final ql e;
    private xm f;
    private String g;
    private Placement h;
    private ul i;
    private AdapterNativeAdData j;
    private AdapterNativeAdViewBinder k;

    /* JADX WARN: Illegal instructions before constructor call */
    public sl(UUID uuid, ql qlVar) {
        wh.p.g(uuid, com.ironsource.sdk.controller.f.b.c);
        wh.p.g(qlVar, je.G0);
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.NATIVE_AD;
        super(new m1(ad_unit, c2.b.a));
        this.d = uuid;
        this.e = qlVar;
        this.g = VersionInfo.MAVEN_GROUP;
        a().e().a(new n(ad_unit, uuid, b()));
    }

    public /* synthetic */ sl(UUID uuid, ql qlVar, int i, wh.i iVar) {
        this((i & 1) != 0 ? pf.a.a() : uuid, qlVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(sl slVar) {
        wh.p.g(slVar, "this$0");
        IronLog.API.info(String.valueOf(slVar));
        try {
            xm xmVar = slVar.f;
            if (xmVar == null) {
                wh.p.y("nativeAdController");
                xmVar = null;
            }
            xmVar.j();
            slVar.i = null;
        } catch (Throwable th) {
            n9.d().a(th);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(sl slVar, ul ulVar) {
        wh.p.g(slVar, "this$0");
        slVar.i = ulVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(sl slVar, LevelPlayAdError levelPlayAdError) {
        wh.p.g(slVar, "this$0");
        wh.p.g(levelPlayAdError, "$levelPlayError");
        ul ulVar = slVar.i;
        if (ulVar != null) {
            ulVar.a(slVar.e, levelPlayAdError);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(sl slVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(slVar, "this$0");
        wh.p.g(levelPlayAdInfo, "$adInfo");
        ul ulVar = slVar.i;
        if (ulVar != null) {
            ulVar.b(slVar.e, levelPlayAdInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(sl slVar, String str) {
        wh.p.g(slVar, "this$0");
        wh.p.g(str, "$placementName");
        slVar.g = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(sl slVar) {
        wh.p.g(slVar, "this$0");
        xm xmVar = null;
        if (slVar.c()) {
            IronLog.INTERNAL.warning(m1.a(slVar.a(), "Native ad load already called", null, 2, null));
            return;
        }
        slVar.a(true);
        if (slVar.d()) {
            xm xmVar2 = slVar.f;
            if (xmVar2 == null) {
                wh.p.y("nativeAdController");
            } else {
                xmVar = xmVar2;
            }
            xmVar.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(sl slVar, LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(slVar, "this$0");
        wh.p.g(levelPlayAdInfo, "$adInfo");
        ul ulVar = slVar.i;
        if (ulVar != null) {
            ulVar.c(slVar.e, levelPlayAdInfo);
        }
    }

    private final xm e() {
        this.h = a().d(this.g);
        UUID uuid = this.d;
        String strB = b();
        Placement placement = this.h;
        if (placement == null) {
            wh.p.y("placement");
            placement = null;
        }
        hn hnVar = new hn(uuid, strB, placement);
        a(hnVar);
        return new xm(this, a(), hnVar);
    }

    public final void a(ul ulVar) {
        a(new k10(this, ulVar));
    }

    public void a(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        IronLog.CALLBACK.info(String.valueOf(this));
        um umVar = new um();
        xm xmVar = this.f;
        if (xmVar == null) {
            wh.p.y("nativeAdController");
            xmVar = null;
        }
        xmVar.a(umVar);
        this.j = umVar.a();
        this.k = umVar.b();
        b(new i10(this, levelPlayAdInfo));
    }

    public void b(LevelPlayAdInfo levelPlayAdInfo) {
        wh.p.g(levelPlayAdInfo, "adInfo");
        b(new e10(this, levelPlayAdInfo));
    }

    public final void b(String str) {
        wh.p.g(str, wp.d);
        a(new g10(this, str));
    }

    public boolean d() {
        this.f = e();
        return true;
    }

    public final void f() {
        a(new j10(this));
    }

    public final UUID g() {
        return this.d;
    }

    public final String h() {
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    public final String i() {
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    public final String j() {
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    public final rl.a k() {
        NativeAdDataInterface.Image icon;
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData == null || (icon = adapterNativeAdData.getIcon()) == null) {
            return null;
        }
        return new rl.a(icon.getDrawable(), icon.getUri());
    }

    public final AdapterNativeAdViewBinder l() {
        return this.k;
    }

    public final String m() {
        AdapterNativeAdData adapterNativeAdData = this.j;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    public final void n() {
        a(new Runnable() { // from class: com.ironsource.h10
            @Override // java.lang.Runnable
            public final void run() {
                sl.b(this.a);
            }
        });
    }

    public void onNativeAdLoadFailed(IronSourceError ironSourceError) {
        String string = this.d.toString();
        wh.p.f(string, "adId.toString()");
        b(new f10(this, new LevelPlayAdError(ironSourceError, string, b())));
    }
}
