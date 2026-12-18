package com.ironsource;

import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class xc implements po {
    private yc a;
    private WeakReference<zc> b = new WeakReference<>(null);

    public static final class a {
        public static final a a = new a();
        public static final String b = "impressions";

        private a() {
        }
    }

    public final void a(yc ycVar) {
        wh.p.g(ycVar, "loadListener");
        this.a = ycVar;
    }

    public final void a(zc zcVar) {
        wh.p.g(zcVar, "showListener");
        this.b = new WeakReference<>(zcVar);
    }

    public void onInterstitialAdRewarded(String str, int i) {
        zc zcVar = this.b.get();
        if (zcVar != null) {
            zcVar.onAdInstanceDidReward(str, i);
        }
    }

    public void onInterstitialClick() {
        zc zcVar = this.b.get();
        if (zcVar != null) {
            zcVar.onAdInstanceDidClick();
        }
    }

    public void onInterstitialClose() {
        zc zcVar = this.b.get();
        if (zcVar != null) {
            zcVar.onAdInstanceDidDismiss();
        }
    }

    public void onInterstitialEventNotificationReceived(String str, JSONObject jSONObject) {
        zc zcVar;
        if (!wh.p.b(str, "impressions") || (zcVar = this.b.get()) == null) {
            return;
        }
        zcVar.onAdInstanceDidBecomeVisible();
    }

    public void onInterstitialInitFailed(String str) {
    }

    public void onInterstitialInitSuccess() {
    }

    public void onInterstitialLoadFailed(String str) {
        wh.p.g(str, "description");
        yc ycVar = this.a;
        if (ycVar != null) {
            ycVar.a(str);
        }
    }

    public void onInterstitialLoadSuccess(vj vjVar) {
        wh.p.g(vjVar, a9.h.p0);
        yc ycVar = this.a;
        if (ycVar != null) {
            ycVar.a(vjVar);
        }
    }

    public void onInterstitialOpen() {
        zc zcVar = this.b.get();
        if (zcVar != null) {
            zcVar.onAdInstanceDidShow();
        }
    }

    public void onInterstitialShowFailed(String str) {
        zc zcVar = this.b.get();
        if (zcVar != null) {
            zcVar.a(str);
        }
    }

    public void onInterstitialShowSuccess() {
    }
}
