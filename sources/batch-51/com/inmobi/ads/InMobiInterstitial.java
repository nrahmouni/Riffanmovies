package com.inmobi.ads;

import android.content.Context;
import android.os.Build;
import androidx.annotation.UiThread;
import androidx.annotation.VisibleForTesting;
import com.inmobi.ads.exceptions.SdkNotInitializedException;
import com.inmobi.ads.listeners.InterstitialAdEventListener;
import com.inmobi.media.I6;
import com.inmobi.media.Kb;
import com.inmobi.media.L5;
import com.inmobi.media.Lb;
import com.inmobi.media.M5;
import com.inmobi.media.N3;
import com.inmobi.media.R5;
import com.inmobi.media.S5;
import com.inmobi.media.Y9;
import com.inmobi.media.c5;
import com.inmobi.media.d5;
import com.inmobi.media.w5;
import java.lang.ref.WeakReference;
import java.util.Map;
import wh.p;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class InMobiInterstitial {
    public static final d5 Companion = new d5();
    public final Context a;
    public boolean b;
    public final WeakReference c;
    public final Y9 d;
    public final a e;
    public final f f;
    public S5 mAdManager;
    public L5 mPubListener;

    public static final class a extends R5 {
        public byte getType() {
            return (byte) 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InMobiInterstitial inMobiInterstitial) {
            super(inMobiInterstitial);
            p.g(inMobiInterstitial, "interstitial");
        }

        public void onAdFetchFailed(InMobiAdRequestStatus inMobiAdRequestStatus) {
            L5 mPubListener$media_release;
            p.g(inMobiAdRequestStatus, "status");
            InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) ((R5) this).a.get();
            if (inMobiInterstitial == null || (mPubListener$media_release = inMobiInterstitial.getMPubListener$media_release()) == null) {
                return;
            }
            mPubListener$media_release.a(inMobiInterstitial, inMobiAdRequestStatus);
        }

        public void onAdFetchSuccessful(AdMetaInfo adMetaInfo) {
            p.g(adMetaInfo, "info");
            super.onAdFetchSuccessful(adMetaInfo);
            InMobiInterstitial inMobiInterstitial = (InMobiInterstitial) ((R5) this).a.get();
            if (inMobiInterstitial != null) {
                try {
                    inMobiInterstitial.getMAdManager$media_release().D();
                } catch (IllegalStateException e) {
                    String strAccess$getTAG$cp = InMobiInterstitial.access$getTAG$cp();
                    p.f(strAccess$getTAG$cp, "access$getTAG$cp(...)");
                    I6.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
                    inMobiInterstitial.getMPubListener$media_release().a(inMobiInterstitial, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                }
            }
        }
    }

    public static final /* synthetic */ String access$getTAG$cp() {
        return "InMobiInterstitial";
    }

    public static /* synthetic */ void getPreloadManager$annotations() {
    }

    public final void load(byte[] bArr) {
        this.b = true;
        this.d.e = "AB";
        S5 mAdManager$media_release = getMAdManager$media_release();
        Y9 y9 = this.d;
        Context context = this.a;
        if (context == null) {
            p.y("mContext");
            context = null;
        }
        S5.a(mAdManager$media_release, y9, context, false, null, 12, null);
        if (Build.VERSION.SDK_INT >= 29) {
            N3.b((Context) this.c.get());
        }
        getMAdManager$media_release().a(bArr, this.e);
    }

    public InMobiInterstitial(Context context, long j, InterstitialAdEventListener interstitialAdEventListener) {
        p.g(context, "context");
        p.g(interstitialAdEventListener, "listener");
        Y9 y9 = new Y9();
        this.d = y9;
        this.e = new a(this);
        this.f = new f(this);
        if (!Kb.q()) {
            p.f("InMobiInterstitial", "TAG");
            throw new SdkNotInitializedException("InMobiInterstitial");
        }
        Context applicationContext = context.getApplicationContext();
        p.f(applicationContext, "getApplicationContext(...)");
        this.a = applicationContext;
        y9.a = j;
        this.c = new WeakReference(context);
        setMPubListener$media_release(new M5(interstitialAdEventListener));
        setMAdManager$media_release(new S5());
    }

    public final void disableHardwareAcceleration() {
        this.d.d = true;
    }

    public final S5 getMAdManager$media_release() {
        S5 s5 = this.mAdManager;
        if (s5 != null) {
            return s5;
        }
        p.y("mAdManager");
        return null;
    }

    public final L5 getMPubListener$media_release() {
        L5 l5 = this.mPubListener;
        if (l5 != null) {
            return l5;
        }
        p.y("mPubListener");
        return null;
    }

    public final PreloadManager getPreloadManager() {
        return this.f;
    }

    public final void getSignals() {
        this.d.e = "AB";
        S5 mAdManager$media_release = getMAdManager$media_release();
        Y9 y9 = this.d;
        Context context = this.a;
        if (context == null) {
            p.y("mContext");
            context = null;
        }
        mAdManager$media_release.a(y9, context, false, "getToken");
        getMAdManager$media_release().a(this.e);
    }

    public final void setContentUrl(String str) {
        p.g(str, "contentUrl");
        this.d.f = str;
    }

    public final void setExtras(Map<String, String> map) {
        if (map != null) {
            Lb.a(map.get("tp"));
            Lb.b(map.get("tp-v"));
        }
        this.d.c = map;
    }

    public final void setKeywords(String str) {
        this.d.b = str;
    }

    public final void setListener(InterstitialAdEventListener interstitialAdEventListener) {
        p.g(interstitialAdEventListener, "listener");
        setMPubListener$media_release(new M5(interstitialAdEventListener));
    }

    public final void setMAdManager$media_release(S5 s5) {
        p.g(s5, "<set-?>");
        this.mAdManager = s5;
    }

    public final void setMPubListener$media_release(L5 l5) {
        p.g(l5, "<set-?>");
        this.mPubListener = l5;
    }

    public final void setWatermarkData(WatermarkData watermarkData) {
        p.g(watermarkData, "watermarkData");
        getMAdManager$media_release().a(watermarkData);
    }

    @UiThread
    public final void show() {
        try {
            if (this.b) {
                getMAdManager$media_release().F();
            } else {
                p.f("InMobiInterstitial", "TAG");
                I6.a((byte) 1, "InMobiInterstitial", "load() must be called before trying to show the ad");
            }
        } catch (Exception e) {
            p.f("InMobiInterstitial", "TAG");
            I6.a((byte) 1, "InMobiInterstitial", "Unable to show ad; SDK encountered an unexpected error");
            p.f("InMobiInterstitial", "TAG");
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public final boolean isReady() {
        boolean zB = getMAdManager$media_release().B();
        if (!zB) {
            getMAdManager$media_release().E();
        }
        return zB;
    }

    @VisibleForTesting
    public final void loadAdUnit() {
        getMAdManager$media_release().c(this.e);
    }

    @UiThread
    public final void load() {
        try {
            this.b = true;
            this.d.e = "NonAB";
            S5 mAdManager$media_release = getMAdManager$media_release();
            Y9 y9 = this.d;
            Context context = this.a;
            if (context == null) {
                p.y("mContext");
                context = null;
            }
            S5.a(mAdManager$media_release, y9, context, false, null, 12, null);
            if (Build.VERSION.SDK_INT >= 29) {
                N3.b((Context) this.c.get());
            }
            loadAdUnit();
        } catch (Exception e) {
            p.f("InMobiInterstitial", "TAG");
            I6.a((byte) 1, "InMobiInterstitial", "Unable to load ad; SDK encountered an unexpected error");
            p.f("InMobiInterstitial", "TAG");
            getMAdManager$media_release().a((short) 2000);
            getMAdManager$media_release().a(getMAdManager$media_release().j(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
