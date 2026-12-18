package q2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;
import com.facebook.ads.NativeBannerAd;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import p2.e;

/* JADX INFO: compiled from: FacebookRtbNativeAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c extends UnifiedNativeAdMapper {
    public final MediationNativeAdConfiguration a;
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> b;
    public NativeAdBase c;
    public MediationNativeAdCallback d;
    public MediaView e;
    public final e f;

    /* JADX INFO: compiled from: FacebookRtbNativeAd.java */
    public class a implements MediaViewListener {
        public void onEnterFullscreen(MediaView mediaView) {
        }

        public void onExitFullscreen(MediaView mediaView) {
        }

        public void onFullscreenBackground(MediaView mediaView) {
        }

        public void onFullscreenForeground(MediaView mediaView) {
        }

        public void onPause(MediaView mediaView) {
        }

        public void onPlay(MediaView mediaView) {
        }

        public void onVolumeChange(MediaView mediaView, float f) {
        }

        public a() {
        }

        public void onComplete(MediaView mediaView) {
            if (c.this.d != null) {
                c.this.d.onVideoComplete();
            }
        }
    }

    /* JADX INFO: compiled from: FacebookRtbNativeAd.java */
    public class b extends NativeAd.Image {
        public Drawable a;
        public Uri b;

        public b() {
        }

        public double getScale() {
            return 1.0d;
        }

        public b(Uri uri) {
            this.b = uri;
        }

        @Nullable
        public Drawable getDrawable() {
            return this.a;
        }

        @NonNull
        public Uri getUri() {
            return this.b;
        }

        public b(Drawable drawable) {
            this.a = drawable;
        }
    }

    /* JADX INFO: renamed from: q2.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FacebookRtbNativeAd.java */
    public interface InterfaceC0017c {
        void a(AdError adError);

        void b();
    }

    /* JADX INFO: compiled from: FacebookRtbNativeAd.java */
    public class d implements AdListener, NativeAdListener {
        public final WeakReference<Context> a;
        public final NativeAdBase b;

        /* JADX INFO: compiled from: FacebookRtbNativeAd.java */
        public class a implements InterfaceC0017c {
            public a() {
            }

            @Override // q2.c.InterfaceC0017c
            public void a(AdError adError) {
                Log.w(FacebookMediationAdapter.TAG, adError.getMessage());
                c.this.b.onFailure(adError);
            }

            @Override // q2.c.InterfaceC0017c
            public void b() {
                c cVar = c.this;
                cVar.d = (MediationNativeAdCallback) cVar.b.onSuccess(c.this);
            }
        }

        public void onLoggingImpression(Ad ad) {
        }

        public d(Context context, NativeAdBase nativeAdBase) {
            this.b = nativeAdBase;
            this.a = new WeakReference<>(context);
        }

        public void onAdClicked(Ad ad) {
            c.this.d.reportAdClicked();
            c.this.d.onAdOpened();
            c.this.d.onAdLeftApplication();
        }

        public void onAdLoaded(Ad ad) {
            if (ad != this.b) {
                AdError adError = new AdError(106, "Ad Loaded is not a Native Ad.", "com.google.ads.mediation.facebook");
                Log.e(FacebookMediationAdapter.TAG, adError.getMessage());
                c.this.b.onFailure(adError);
                return;
            }
            Context context = this.a.get();
            if (context != null) {
                c.this.e(context, new a());
                return;
            }
            AdError adError2 = new AdError(107, "Context is null.", "com.google.ads.mediation.facebook");
            Log.e(FacebookMediationAdapter.TAG, adError2.getMessage());
            c.this.b.onFailure(adError2);
        }

        public void onMediaDownloaded(Ad ad) {
            Log.d(FacebookMediationAdapter.TAG, "onMediaDownloaded");
        }

        public void onError(Ad ad, com.facebook.ads.AdError adError) {
            AdError adError2 = FacebookMediationAdapter.getAdError(adError);
            Log.w(FacebookMediationAdapter.TAG, adError2.getMessage());
            c.this.b.onFailure(adError2);
        }
    }

    public void trackViews(@NonNull View view, @NonNull Map<String, View> map, @NonNull Map<String, View> map2) {
        setOverrideClickHandling(true);
        ArrayList arrayList = new ArrayList(map.values());
        View view2 = map.get("3003");
        NativeAdBase nativeAdBase = this.c;
        if (nativeAdBase instanceof NativeBannerAd) {
            if (view2 == null) {
                Log.w(FacebookMediationAdapter.TAG, "Missing or invalid native ad icon asset. Meta Audience Network impression recording might be impacted for this ad.");
                return;
            } else if (view2 instanceof ImageView) {
                ((NativeBannerAd) nativeAdBase).registerViewForInteraction(view, (ImageView) view2, arrayList);
                return;
            } else {
                Log.w(FacebookMediationAdapter.TAG, String.format("Native ad icon asset is rendered with an incompatible class type. Meta Audience Network impression recording might be impacted for this ad. Expected: ImageView, actual: %s.", view2.getClass()));
                return;
            }
        }
        if (!(nativeAdBase instanceof com.facebook.ads.NativeAd)) {
            Log.w(FacebookMediationAdapter.TAG, "Native ad type is not of type NativeAd or NativeBannerAd. It is not currently supported by the Meta Audience Network Adapter. Meta Audience Network impression recording might be impacted for this ad.");
            return;
        }
        com.facebook.ads.NativeAd nativeAd = (com.facebook.ads.NativeAd) nativeAdBase;
        if (view2 instanceof ImageView) {
            nativeAd.registerViewForInteraction(view, this.e, (ImageView) view2, arrayList);
        } else {
            Log.w(FacebookMediationAdapter.TAG, "Native icon asset is not of type ImageView. Calling registerViewForInteraction() without a reference to the icon view.");
            nativeAd.registerViewForInteraction(view, this.e, arrayList);
        }
    }

    public void e(@NonNull Context context, @NonNull InterfaceC0017c interfaceC0017c) {
        if (!d(this.c)) {
            AdError adError = new AdError(108, "Ad from Meta Audience Network doesn't have all required assets.", "com.google.ads.mediation.facebook");
            Log.w(FacebookMediationAdapter.TAG, adError.getMessage());
            interfaceC0017c.a(adError);
            return;
        }
        setHeadline(this.c.getAdHeadline());
        if (this.c.getAdCoverImage() != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new b(Uri.parse(this.c.getAdCoverImage().getUrl())));
            setImages(arrayList);
        }
        setBody(this.c.getAdBodyText());
        if (this.c.getPreloadedIconViewDrawable() != null) {
            setIcon(new b(this.c.getPreloadedIconViewDrawable()));
        } else if (this.c.getAdIcon() == null) {
            setIcon(new b());
        } else {
            setIcon(new b(Uri.parse(this.c.getAdIcon().getUrl())));
        }
        setCallToAction(this.c.getAdCallToAction());
        setAdvertiser(this.c.getAdvertiserName());
        this.e.setListener(new a());
        setHasVideoContent(true);
        setMediaView(this.e);
        Bundle bundle = new Bundle();
        bundle.putCharSequence("id", this.c.getId());
        bundle.putCharSequence("social_context", this.c.getAdSocialContext());
        setExtras(bundle);
        setAdChoicesContent(new AdOptionsView(context, this.c, null));
        interfaceC0017c.b();
    }

    public void f() {
        String placementID = FacebookMediationAdapter.getPlacementID(this.a.getServerParameters());
        if (TextUtils.isEmpty(placementID)) {
            AdError adError = new AdError(101, "Failed to request ad. PlacementID is null or empty.", "com.google.ads.mediation.facebook");
            Log.e(FacebookMediationAdapter.TAG, adError.getMessage());
            this.b.onFailure(adError);
            return;
        }
        FacebookMediationAdapter.setMixedAudience(this.a);
        this.e = this.f.b(this.a.getContext());
        try {
            this.c = NativeAdBase.fromBidPayload(this.a.getContext(), placementID, this.a.getBidResponse());
            if (!TextUtils.isEmpty(this.a.getWatermark())) {
                this.c.setExtraHints(new ExtraHints.Builder().mediationData(this.a.getWatermark()).build());
            }
            NativeAdBase nativeAdBase = this.c;
            nativeAdBase.loadAd(nativeAdBase.buildLoadAdConfig().withAdListener(new d(this.a.getContext(), this.c)).withBid(this.a.getBidResponse()).withMediaCacheFlag(NativeAdBase.MediaCacheFlag.ALL).withPreloadedIconView(-1, -1).build());
        } catch (Exception e) {
            AdError adError2 = new AdError(109, "Failed to create native ad from bid payload: " + e.getMessage(), "com.google.ads.mediation.facebook");
            Log.w(FacebookMediationAdapter.TAG, adError2.getMessage());
            this.b.onFailure(adError2);
        }
    }

    public void untrackView(@NonNull View view) {
        NativeAdBase nativeAdBase = this.c;
        if (nativeAdBase != null) {
            nativeAdBase.unregisterView();
        }
        super.untrackView(view);
    }

    public c(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, e eVar) {
        this.b = mediationAdLoadCallback;
        this.a = mediationNativeAdConfiguration;
        this.f = eVar;
    }

    public final boolean d(NativeAdBase nativeAdBase) {
        boolean z;
        if (nativeAdBase.getAdHeadline() != null && nativeAdBase.getAdBodyText() != null && nativeAdBase.getAdIcon() != null && nativeAdBase.getAdCallToAction() != null) {
            z = true;
        } else {
            z = false;
        }
        if (nativeAdBase instanceof NativeBannerAd) {
            return z;
        }
        if (z && nativeAdBase.getAdCoverImage() != null && this.e != null) {
            return true;
        }
        return false;
    }
}
