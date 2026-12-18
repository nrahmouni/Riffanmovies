package com.unity3d.ironsourceads.banner;

import android.content.Context;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o6;
import com.ironsource.p6;
import java.lang.ref.WeakReference;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class BannerAdView extends FrameLayout implements p6 {
    private o6 a;
    private BannerAdViewListener b;

    private BannerAdView(Context context) {
        super(context);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BannerAdView(o6 o6Var) {
        p.g(o6Var, "bannerAdViewInternal");
        Context context = o6Var.d().getContext();
        p.f(context, "bannerAdViewInternal.container.context");
        this(context);
        this.a = o6Var;
        o6Var.a(new WeakReference(this));
        o6Var.b(new WeakReference(this));
    }

    public final BannerAdInfo getAdInfo() {
        o6 o6Var = this.a;
        if (o6Var == null) {
            p.y("bannerAdViewInternal");
            o6Var = null;
        }
        return o6Var.c();
    }

    public final BannerAdViewListener getListener() {
        return this.b;
    }

    public void onBannerAdClicked() {
        IronLog.CALLBACK.info("BannerAdViewListener onBannerAdClicked adInfo: " + getAdInfo());
        BannerAdViewListener bannerAdViewListener = this.b;
        if (bannerAdViewListener != null) {
            bannerAdViewListener.onBannerAdClicked(this);
        }
    }

    public void onBannerAdShown() {
        IronLog.CALLBACK.info("BannerAdViewListener onBannerAdShown adInfo: " + getAdInfo());
        BannerAdViewListener bannerAdViewListener = this.b;
        if (bannerAdViewListener != null) {
            bannerAdViewListener.onBannerAdShown(this);
        }
    }

    public final void setListener(BannerAdViewListener bannerAdViewListener) {
        this.b = bannerAdViewListener;
    }
}
