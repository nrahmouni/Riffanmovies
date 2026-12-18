package c3;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.google.ads.mediation.pangle.PangleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: PangleNativeAd.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class d extends UnifiedNativeAdMapper {
    public final MediationNativeAdConfiguration a;
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> b;
    public final com.google.ads.mediation.pangle.a c;
    public final b3.d d;
    public final b3.b e;
    public MediationNativeAdCallback f;
    public PAGNativeAd g;

    /* JADX INFO: compiled from: PangleNativeAd.java */
    public class a implements com.google.ads.mediation.pangle.a.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c3.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PangleNativeAd.java */
        public class C0007a implements PAGNativeAdLoadListener {
            public C0007a() {
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public void onAdLoaded(PAGNativeAd pAGNativeAd) {
                d.this.i(pAGNativeAd);
                d dVar = d.this;
                dVar.f = (MediationNativeAdCallback) dVar.b.onSuccess(d.this);
            }

            @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
            public void onError(int i, String str) {
                AdError adErrorC = b3.a.c(i, str);
                Log.w(PangleMediationAdapter.TAG, adErrorC.toString());
                d.this.b.onFailure(adErrorC);
            }
        }

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public void onInitializeError(@NonNull AdError adError) {
            Log.w(PangleMediationAdapter.TAG, adError.toString());
            d.this.b.onFailure(adError);
        }

        public void onInitializeSuccess() {
            PAGNativeRequest pAGNativeRequestE = d.this.e.e();
            pAGNativeRequestE.setAdString(this.a);
            b3.c.a(pAGNativeRequestE, this.a, d.this.a);
            d.this.d.h(this.b, pAGNativeRequestE, new C0007a());
        }
    }

    /* JADX INFO: compiled from: PangleNativeAd.java */
    public class b implements PAGNativeAdInteractionListener {
        public void onAdDismissed() {
        }

        public b() {
        }

        public void onAdClicked() {
            if (d.this.f != null) {
                d.this.f.reportAdClicked();
            }
        }

        public void onAdShowed() {
            if (d.this.f != null) {
                d.this.f.reportAdImpression();
            }
        }
    }

    /* JADX INFO: compiled from: PangleNativeAd.java */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.g.showPrivacyActivity();
        }
    }

    /* JADX INFO: renamed from: c3.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PangleNativeAd.java */
    public class C0008d extends NativeAd.Image {
        public final Drawable a;
        public final Uri b;
        public final double c;

        public C0008d(Drawable drawable, Uri uri, double d) {
            this.a = drawable;
            this.b = uri;
            this.c = d;
        }

        public /* synthetic */ C0008d(d dVar, Drawable drawable, Uri uri, double d, e eVar) {
            this(drawable, uri, d);
        }

        @NonNull
        public Drawable getDrawable() {
            return this.a;
        }

        public double getScale() {
            return this.c;
        }

        @NonNull
        public Uri getUri() {
            return this.b;
        }
    }

    public final void i(PAGNativeAd pAGNativeAd) {
        this.g = pAGNativeAd;
        PAGNativeAdData nativeAdData = pAGNativeAd.getNativeAdData();
        setHeadline(nativeAdData.getTitle());
        setBody(nativeAdData.getDescription());
        setCallToAction(nativeAdData.getButtonText());
        if (nativeAdData.getIcon() != null) {
            setIcon(new C0008d(this, null, Uri.parse(nativeAdData.getIcon().getImageUrl()), 1.0d, null));
        }
        setOverrideClickHandling(true);
        setMediaView(nativeAdData.getMediaView());
        setAdChoicesContent(nativeAdData.getAdLogoView());
    }

    public void j() {
        Bundle serverParameters = this.a.getServerParameters();
        String string = serverParameters.getString("placementid");
        if (TextUtils.isEmpty(string)) {
            AdError adErrorA = b3.a.a(101, "Failed to load native ad from Pangle. Missing or invalid Placement ID.");
            Log.e(PangleMediationAdapter.TAG, adErrorA.toString());
            this.b.onFailure(adErrorA);
        } else {
            String bidResponse = this.a.getBidResponse();
            this.c.b(this.a.getContext(), serverParameters.getString("appid"), new a(bidResponse, string));
        }
    }

    public void trackViews(@NonNull View view, @NonNull Map<String, View> map, @NonNull Map<String, View> map2) {
        HashMap map3 = new HashMap(map);
        map3.remove("3011");
        map3.remove("3012");
        View view2 = (View) map3.get("3002");
        ArrayList arrayList = new ArrayList();
        if (view2 != null) {
            arrayList.add(view2);
        }
        this.g.registerViewForInteraction((ViewGroup) view, new ArrayList(map3.values()), arrayList, null, new b());
        getAdChoicesContent().setOnClickListener(new c());
    }

    public d(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, @NonNull com.google.ads.mediation.pangle.a aVar, @NonNull b3.d dVar, @NonNull b3.b bVar) {
        this.a = mediationNativeAdConfiguration;
        this.b = mediationAdLoadCallback;
        this.c = aVar;
        this.d = dVar;
        this.e = bVar;
    }
}
