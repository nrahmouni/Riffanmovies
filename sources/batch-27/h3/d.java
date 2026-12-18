package h3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ui.view.MediaView;
import io.bidmachine.protobuf.ErrorReason;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: VungleRtbNativeAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class d extends UnifiedNativeAdMapper implements NativeAdListener {
    public final MediationNativeAdConfiguration a;
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> b;
    public MediationNativeAdCallback c;
    public NativeAd d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public MediaView f53e;
    public String f;
    public final f3.b g;

    /* JADX INFO: compiled from: VungleRtbNativeAd.java */
    public class a implements com.google.ads.mediation.vungle.a.a {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ int c;
        public final /* synthetic */ String d;

        public a(Context context, String str, int i, String str2) {
            this.a = context;
            this.b = str;
            this.c = i;
            this.d = str2;
        }

        public void onInitializeError(AdError adError) {
            Log.d(VungleMediationAdapter.TAG, adError.toString());
            d.this.b.onFailure(adError);
        }

        public void onInitializeSuccess() {
            d dVar = d.this;
            dVar.d = dVar.g.d(this.a, this.b);
            d.this.d.setAdOptionsPosition(this.c);
            d.this.d.setAdListener(d.this);
            d.this.f53e = new MediaView(this.a);
            if (!TextUtils.isEmpty(this.d)) {
                d.this.d.getAdConfig().setWatermark(this.d);
            }
            d.this.d.load(d.this.f);
        }
    }

    /* JADX INFO: compiled from: VungleRtbNativeAd.java */
    public static class b extends com.google.android.gms.ads.formats.NativeAd.Image {
        public Uri a;

        public Drawable getDrawable() {
            return null;
        }

        public double getScale() {
            return 1.0d;
        }

        public Uri getUri() {
            return this.a;
        }

        public b(Uri uri) {
            this.a = uri;
        }
    }

    public void onAdEnd(@NonNull BaseAd baseAd) {
    }

    public void onAdStart(@NonNull BaseAd baseAd) {
    }

    public final void g() {
        setHeadline(this.d.getAdTitle());
        setBody(this.d.getAdBodyText());
        setCallToAction(this.d.getAdCallToActionText());
        Double adStarRating = this.d.getAdStarRating();
        if (adStarRating != null) {
            setStarRating(adStarRating);
        }
        setAdvertiser(this.d.getAdSponsoredText());
        setMediaView(this.f53e);
        String appIcon = this.d.getAppIcon();
        if (!TextUtils.isEmpty(appIcon) && appIcon.startsWith("file://")) {
            setIcon(new b(Uri.parse(appIcon)));
        }
        if (TextUtils.isEmpty(this.f)) {
            setOverrideImpressionRecording(true);
        }
        setOverrideClickHandling(true);
    }

    public void h() {
        int i;
        int i2;
        Bundle serverParameters = this.a.getServerParameters();
        NativeAdOptions nativeAdOptions = this.a.getNativeAdOptions();
        Context context = this.a.getContext();
        String string = serverParameters.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(ErrorReason.ERROR_REASON_BAD_CONTENT_VALUE, "Failed to load bidding native ad from Liftoff Monetize. Missing or invalid app ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
            Log.d(VungleMediationAdapter.TAG, adError.toString());
            this.b.onFailure(adError);
            return;
        }
        String string2 = serverParameters.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(ErrorReason.ERROR_REASON_BAD_CONTENT_VALUE, "Failed to load bidding native ad from Liftoff Monetize. Missing or Invalid placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", "com.google.ads.mediation.vungle");
            Log.d(VungleMediationAdapter.TAG, adError2.toString());
            this.b.onFailure(adError2);
            return;
        }
        this.f = this.a.getBidResponse();
        int adChoicesPlacement = nativeAdOptions.getAdChoicesPlacement();
        if (adChoicesPlacement != 0) {
            if (adChoicesPlacement == 2) {
                i2 = 3;
            } else if (adChoicesPlacement != 3) {
                i = 1;
            } else {
                i2 = 2;
            }
            com.google.ads.mediation.vungle.a.a().b(string, context, new a(context, string2, i2, this.a.getWatermark()));
        }
        i = 0;
        i2 = i;
        com.google.ads.mediation.vungle.a.a().b(string, context, new a(context, string2, i2, this.a.getWatermark()));
    }

    public void onAdClicked(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.c.onAdOpened();
        }
    }

    public void onAdImpression(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    public void onAdLeftApplication(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdLeftApplication();
        }
    }

    public d(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, f3.b bVar) {
        this.a = mediationNativeAdConfiguration;
        this.b = mediationAdLoadCallback;
        this.g = bVar;
    }

    public void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
        this.b.onFailure(VungleMediationAdapter.getAdError(vungleError));
    }

    public void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
        Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
    }

    public void onAdLoaded(@NonNull BaseAd baseAd) {
        g();
        this.c = (MediationNativeAdCallback) this.b.onSuccess(this);
    }

    public void trackViews(@NonNull View view, @NonNull Map<String, View> map, @NonNull Map<String, View> map2) {
        super.trackViews(view, map, map2);
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "trackViews()");
        if (!(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        NativeAd nativeAd = this.d;
        if (nativeAd != null && nativeAd.canPlayAd().booleanValue()) {
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            if (!(childAt instanceof FrameLayout)) {
                Log.d(str, "Vungle requires a FrameLayout to render the native ad.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            ImageView imageView = null;
            View value = null;
            for (Map.Entry<String, View> entry : map.entrySet()) {
                arrayList.add(entry.getValue());
                if (entry.getKey().equals("3003")) {
                    value = entry.getValue();
                }
            }
            if (value instanceof ImageView) {
                imageView = (ImageView) value;
            } else {
                Log.d(VungleMediationAdapter.TAG, "The view to display a Vungle native icon image is not a type of ImageView, so it can't be registered for click events.");
            }
            this.d.registerViewForInteraction((FrameLayout) childAt, this.f53e, imageView, arrayList);
        }
    }

    public void untrackView(@NonNull View view) {
        super.untrackView(view);
        Log.d(VungleMediationAdapter.TAG, "untrackView()");
        NativeAd nativeAd = this.d;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
    }
}
