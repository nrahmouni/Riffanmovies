package com.vungle.ads;

import android.app.Application;
import android.content.Context;
import com.safedk.android.analytics.brandsafety.creatives.infos.FacebookAudienceNetworkCreativeInfo;
import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.VungleInternal;
import com.vungle.ads.internal.model.Placement;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: VungleAds.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class VungleAds {
    public static final String TAG = "VungleAds";
    public static final Companion Companion = new Companion(null);
    private static VungleInternal vungleInternal = new VungleInternal();
    private static VungleInitializer initializer = new VungleInitializer();
    public static final FirstPartyData firstPartyData = new FirstPartyData();

    /* JADX INFO: compiled from: VungleAds.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final String getBiddingToken(Context context) {
            p.g(context, "context");
            return VungleAds.vungleInternal.getAvailableBidTokens(context);
        }

        public final void deInit(Context context) {
            p.g(context, "context");
            VungleAds.initializer.deInit$vungle_ads_release();
        }

        public final void getBiddingToken(Context context, BidTokenCallback bidTokenCallback) {
            p.g(context, "context");
            p.g(bidTokenCallback, "callback");
            VungleAds.vungleInternal.getAvailableBidTokensAsync(context, bidTokenCallback);
        }

        public final void init(Context context, String str, InitializationListener initializationListener) {
            p.g(context, "context");
            p.g(str, "appId");
            p.g(initializationListener, "callback");
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            VungleInitializer vungleInitializer = VungleAds.initializer;
            p.f(context, "appContext");
            vungleInitializer.init(str, context, initializationListener);
        }

        public final boolean isInline(String str) {
            p.g(str, FacebookAudienceNetworkCreativeInfo.a);
            Placement placement = ConfigManager.INSTANCE.getPlacement(str);
            if (placement != null) {
                return placement.isInline();
            }
            return false;
        }

        public final void setIntegrationName(VungleWrapperFramework vungleWrapperFramework, String str) {
            p.g(vungleWrapperFramework, "wrapperFramework");
            p.g(str, "wrapperFrameworkVersion");
            VungleAds.initializer.setIntegrationName(vungleWrapperFramework, str);
        }

        public final String getSdkVersion() {
            return VungleAds.vungleInternal.getSdkVersion();
        }

        public final boolean isInitialized() {
            return VungleAds.initializer.isInitialized();
        }
    }

    public static final void deInit(Context context) {
        Companion.deInit(context);
    }

    public static final String getBiddingToken(Context context) {
        return Companion.getBiddingToken(context);
    }

    public static final void getBiddingToken(Context context, BidTokenCallback bidTokenCallback) {
        Companion.getBiddingToken(context, bidTokenCallback);
    }

    public static final String getSdkVersion() {
        return Companion.getSdkVersion();
    }

    public static final void init(Context context, String str, InitializationListener initializationListener) {
        Companion.init(context, str, initializationListener);
    }

    public static final boolean isInitialized() {
        return Companion.isInitialized();
    }

    public static final boolean isInline(String str) {
        return Companion.isInline(str);
    }

    public static final void setIntegrationName(VungleWrapperFramework vungleWrapperFramework, String str) {
        Companion.setIntegrationName(vungleWrapperFramework, str);
    }
}
