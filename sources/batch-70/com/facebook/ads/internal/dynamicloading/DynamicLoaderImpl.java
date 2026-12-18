package com.facebook.ads.internal.dynamicloading;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.AdSize;
import com.facebook.ads.AdView;
import com.facebook.ads.AudienceNetworkActivity;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.NativeAdScrollView;
import com.facebook.ads.NativeAdView;
import com.facebook.ads.NativeAdViewAttributes;
import com.facebook.ads.NativeAdsManager;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.RewardedInterstitialAd;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.internal.api.AdOptionsViewApi;
import com.facebook.ads.internal.api.AdSettingsApi;
import com.facebook.ads.internal.api.AdSizeApi;
import com.facebook.ads.internal.api.AdViewApi;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.facebook.ads.internal.api.AudienceNetworkActivityApi;
import com.facebook.ads.internal.api.AudienceNetworkAdsApi;
import com.facebook.ads.internal.api.AudienceNetworkExportedActivityApi;
import com.facebook.ads.internal.api.AudienceNetworkRemoteServiceApi;
import com.facebook.ads.internal.api.BidderTokenProviderApi;
import com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi;
import com.facebook.ads.internal.api.InitApi;
import com.facebook.ads.internal.api.InterstitialAdApi;
import com.facebook.ads.internal.api.MediaViewApi;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import com.facebook.ads.internal.api.NativeAdImageApi;
import com.facebook.ads.internal.api.NativeAdLayoutApi;
import com.facebook.ads.internal.api.NativeAdScrollViewApi;
import com.facebook.ads.internal.api.NativeAdViewApi;
import com.facebook.ads.internal.api.NativeAdViewAttributesApi;
import com.facebook.ads.internal.api.NativeAdViewTypeApi;
import com.facebook.ads.internal.api.NativeAdsManagerApi;
import com.facebook.ads.internal.api.NativeBannerAdApi;
import com.facebook.ads.internal.api.NativeBannerAdViewApi;
import com.facebook.ads.internal.api.NativeComponentTagApi;
import com.facebook.ads.internal.api.RewardedInterstitialAdApi;
import com.facebook.ads.internal.api.RewardedVideoAdApi;
import com.facebook.ads.redexgen.X.AbstractC0227Qw;
import com.facebook.ads.redexgen.X.C0207Qc;
import com.facebook.ads.redexgen.X.C0229Qy;
import com.facebook.ads.redexgen.X.C0230Qz;
import com.facebook.ads.redexgen.X.C0322Up;
import com.facebook.ads.redexgen.X.C0323Uq;
import com.facebook.ads.redexgen.X.C0324Ur;
import com.facebook.ads.redexgen.X.InterfaceC0321Uo;
import com.facebook.ads.redexgen.X.R0;
import com.facebook.ads.redexgen.X.R1;
import com.facebook.ads.redexgen.X.R3;
import com.facebook.ads.redexgen.X.R9;
import com.facebook.ads.redexgen.X.RB;
import com.facebook.ads.redexgen.X.RD;
import com.facebook.ads.redexgen.X.RE;
import com.facebook.ads.redexgen.X.RH;
import com.facebook.ads.redexgen.X.RK;
import com.facebook.ads.redexgen.X.RL;
import com.facebook.ads.redexgen.X.RM;
import com.facebook.ads.redexgen.X.RN;
import com.facebook.ads.redexgen.X.RO;
import com.facebook.ads.redexgen.X.RS;
import com.facebook.ads.redexgen.X.RT;
import com.facebook.ads.redexgen.X.RU;
import com.facebook.ads.redexgen.X.RV;
import com.facebook.ads.redexgen.X.RZ;
import com.facebook.ads.redexgen.X.TD;
import com.facebook.ads.redexgen.X.TH;
import com.facebook.ads.redexgen.X.TK;
import com.facebook.ads.redexgen.X.UL;
import com.facebook.ads.redexgen.X.UM;
import com.facebook.ads.redexgen.X.V2;
import com.facebook.ads.redexgen.X.WV;
import com.facebook.ads.redexgen.X.fg;
import com.facebook.ads.redexgen.X.fh;
import com.facebook.ads.redexgen.X.fx;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class DynamicLoaderImpl implements DynamicLoader, RemoteRenderingApi {
    public static AdSettingsApi A00;
    public static AudienceNetworkAdsApi A01;
    public static NativeAdViewApi A02;
    public static NativeBannerAdViewApi A03;
    public static R9 A04;
    public static String[] A05 = {"FC7PnIQgfKJQfBdQKCurjH6JKIFxjroV", "Ez", "t7pjhhQGIazlhmf4UkwJSh", "Iyhtqk6gC8uyo8Dul94yaDEfv0PrNxAT", "5egoyUR4tSKxNoVVXreZdHvR7BDPW4Oi", "IYlCvOKkAZQkBJEI1e2UxVPIL3gdF2Y", "0QNvsKlwTsAv0tvLZz9yZ17i9BLNPSLj", "RauEdYPLg0wTIRL3lDclFm017FzJm5su"};
    public static final InitApi A06 = new RD();

    public AdOptionsViewApi createAdOptionsView(Context context, NativeAdBase nativeAdBase, NativeAdLayout nativeAdLayout, AdOptionsView.Orientation orientation, int i, AdOptionsView adOptionsView) {
        return new fx(context, nativeAdBase, nativeAdLayout, orientation, i, adOptionsView);
    }

    public AdOptionsViewApi createAdOptionsView(Context context, NativeAdBase nativeAdBase, NativeAdLayout nativeAdLayout, AdOptionsView adOptionsView) {
        return new fx(context, nativeAdBase, nativeAdLayout, adOptionsView);
    }

    public AdSettingsApi createAdSettingsApi() {
        if (A00 == null) {
            A00 = new C0229Qy();
        }
        return A00;
    }

    public AdSizeApi createAdSizeApi(int i) {
        return new TH(this, WV.A02(i));
    }

    public AdViewApi createAdViewApi(Context context, String str, AdSize adSize, AdViewParentApi adViewParentApi, AdView adView) {
        return (AdViewApi) AbstractC0227Qw.A00(new C0230Qz(context, str, adSize, adViewParentApi, adView), AdViewApi.class);
    }

    public AdViewApi createAdViewApi(Context context, String str, String str2, AdViewParentApi adViewParentApi, AdView adView) throws Exception {
        try {
            return (AdViewApi) AbstractC0227Qw.A00(new C0230Qz(context, str, str2, adViewParentApi, adView), AdViewApi.class);
        } catch (V2 e) {
            throw new Exception(e.A01());
        }
    }

    public AudienceNetworkActivityApi createAudienceNetworkActivity(AudienceNetworkActivity audienceNetworkActivity, AudienceNetworkActivityApi audienceNetworkActivityApi) {
        return new R1(audienceNetworkActivity, audienceNetworkActivityApi, new R0(audienceNetworkActivity, audienceNetworkActivityApi));
    }

    public AudienceNetworkAdsApi createAudienceNetworkAdsApi() {
        if (A01 == null) {
            A01 = new R3();
        }
        AudienceNetworkAdsApi audienceNetworkAdsApi = A01;
        if (A05[2].length() != 22) {
            throw new RuntimeException();
        }
        A05[3] = "WLYy1k58X1wQ2fFP1Kpc3q8pOUGU5mJB";
        return audienceNetworkAdsApi;
    }

    public AudienceNetworkExportedActivityApi createAudienceNetworkExportedActivityApi(Activity activity) {
        return new UL(activity);
    }

    public AudienceNetworkRemoteServiceApi createAudienceNetworkRemoteService(Service service) {
        return new UM(service);
    }

    public BidderTokenProviderApi createBidderTokenProviderApi() {
        return getBidderTokenProviderApi();
    }

    public DefaultMediaViewVideoRendererApi createDefaultMediaViewVideoRendererApi() {
        return new TD();
    }

    public InterstitialAdApi createInterstitialAd(Context context, String str, InterstitialAd interstitialAd) {
        return (InterstitialAdApi) AbstractC0227Qw.A00(new RE(context, str, interstitialAd), InterstitialAdApi.class);
    }

    public MediaViewApi createMediaViewApi() {
        return new fh();
    }

    public MediaViewVideoRendererApi createMediaViewVideoRendererApi() {
        return new RH();
    }

    public RK createNativeAdApi(NativeAd nativeAd, NativeAdBaseApi nativeAdBaseApi) {
        return new RK(nativeAd, nativeAdBaseApi);
    }

    public RK createNativeAdApi(NativeAdBase nativeAdBase, NativeAd nativeAd, NativeAdBaseApi nativeAdBaseApi) {
        return new RK(nativeAdBase, nativeAd, nativeAdBaseApi);
    }

    public NativeAdBaseApi createNativeAdBaseApi(Context context, String str) {
        return new C0207Qc(context, str, (InterfaceC0321Uo) C0207Qc.A0K(), false);
    }

    public NativeAdBaseApi createNativeAdBaseApi(NativeAdBaseApi nativeAdBaseApi) {
        return new C0207Qc((C0207Qc) nativeAdBaseApi);
    }

    public NativeAdBase createNativeAdBaseFromBidPayload(Context context, String str, String str2) throws Exception {
        try {
            return C0207Qc.A0A(context, str, str2);
        } catch (V2 e) {
            throw new Exception(e.A01());
        }
    }

    public NativeAdImageApi createNativeAdImageApi(JSONObject jSONObject) {
        return C0322Up.A00(jSONObject);
    }

    public NativeAdLayoutApi createNativeAdLayoutApi() {
        return new fg();
    }

    public C0323Uq createNativeAdRatingApi(JSONObject jSONObject) {
        return C0323Uq.A00(jSONObject);
    }

    public NativeAdScrollViewApi createNativeAdScrollViewApi(NativeAdScrollView nativeAdScrollView, Context context, NativeAdsManager nativeAdsManager, NativeAdScrollView.AdViewProvider adViewProvider, int i, NativeAdView.Type type, NativeAdViewAttributes nativeAdViewAttributes, int i2) {
        return new RL(nativeAdScrollView, context, nativeAdsManager, adViewProvider, i, type, nativeAdViewAttributes, i2);
    }

    public NativeAdViewApi createNativeAdViewApi() {
        if (A02 == null) {
            A02 = new RM();
        }
        return A02;
    }

    public NativeAdViewAttributesApi createNativeAdViewAttributesApi() {
        return new C0324Ur();
    }

    public NativeAdViewTypeApi createNativeAdViewTypeApi(int i) {
        return new RN(i);
    }

    public NativeAdsManagerApi createNativeAdsManagerApi(Context context, String str, int i) {
        return (NativeAdsManagerApi) AbstractC0227Qw.A00(new RO(context, str, i), NativeAdsManagerApi.class);
    }

    public NativeBannerAdApi createNativeBannerAdApi(NativeBannerAd nativeBannerAd, NativeAdBaseApi nativeAdBaseApi) {
        return new RS(nativeAdBaseApi);
    }

    public NativeBannerAdViewApi createNativeBannerAdViewApi() {
        if (A03 == null) {
            A03 = new RT();
        }
        return A03;
    }

    public NativeComponentTagApi createNativeComponentTagApi() {
        return new RU();
    }

    public RewardedInterstitialAdApi createRewardedInterstitialAd(Context context, String str, RewardedInterstitialAd rewardedInterstitialAd) {
        return (RewardedInterstitialAdApi) AbstractC0227Qw.A00(new RV(context, str, rewardedInterstitialAd), RewardedInterstitialAdApi.class);
    }

    public RewardedVideoAdApi createRewardedVideoAd(Context context, String str, RewardedVideoAd rewardedVideoAd) {
        return (RewardedVideoAdApi) AbstractC0227Qw.A00(new RZ(context, str, rewardedVideoAd), RewardedVideoAdApi.class);
    }

    public static R9 getBidderTokenProviderApi() {
        if (A04 == null) {
            A04 = new R9();
        }
        return A04;
    }

    public InitApi getInitApi() {
        return A06;
    }

    public void maybeInitInternally(Context context) {
        TK.A0A(RB.A09(context));
    }
}
