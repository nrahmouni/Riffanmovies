package l;

import android.app.Activity;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.yk.e.I1I;
import com.yk.e.inf.IComCallback;
import com.yk.e.object.AdInfo;

/* JADX INFO: compiled from: AdmobNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class f implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ c d;

    public f(c cVar, Activity activity, int i, int i2) {
        this.d = cVar;
        this.a = activity;
        this.b = i;
        this.c = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Activity activity, int i, int i2, NativeAd nativeAd) {
        int i3;
        int i4;
        this.d.B = nativeAd;
        this.d.E = System.currentTimeMillis();
        nativeAd.setOnPaidEventListener(new OnPaidEventListener() { // from class: l.e
            public final void onPaidEvent(AdValue adValue) {
                this.a.d(adValue);
            }
        });
        c cVar = this.d;
        i.e eVar = ((j.d) cVar).j;
        if (eVar == null || (i3 = eVar.d) == 0) {
            i3 = 1056;
        }
        int i5 = i3;
        if (eVar == null || (i4 = eVar.e) == 0) {
            i4 = 465;
        }
        cVar.C = new d.b(activity, nativeAd);
        this.d.C.c(activity, i5, i4, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(AdValue adValue) {
        String str;
        this.d.p(adValue.getValueMicros() / 1000000);
        c cVar = this.d;
        StringBuilder sbIL1Iii = I1I.IL1Iii("admob_");
        sbIL1Iii.append(this.d.B.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
        cVar.J(sbIL1Iii.toString());
        this.d.A(adValue);
        this.d.D = new AdInfo();
        this.d.D.setRevenue(adValue.getValueMicros() / 1000000);
        int precisionType = adValue.getPrecisionType();
        if (precisionType == 0) {
            str = "UNKNOWN";
        } else if (precisionType != 1) {
            str = precisionType != 3 ? "PUBLISHER_PROVIDED" : "PRECISE";
        } else {
            str = "ESTIMATED";
        }
        this.d.D.setRevenuePrecision(str);
        this.d.D.setNetworkName(this.d.B.getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
    }

    public final void onFailed(int i, String str) {
        this.d.D(str);
    }

    public final void onSuccess() {
        AdLoader.Builder builderWithNativeAdOptions = new AdLoader.Builder(this.a, this.d.F).withNativeAdOptions(new NativeAdOptions.Builder().setVideoOptions(new VideoOptions.Builder().setStartMuted(false).build()).build());
        final Activity activity = this.a;
        final int i = this.b;
        final int i2 = this.c;
        builderWithNativeAdOptions.forNativeAd(new NativeAd.OnNativeAdLoadedListener() { // from class: l.d
            public final void onNativeAdLoaded(NativeAd nativeAd) {
                this.a.c(activity, i, i2, nativeAd);
            }
        }).withAdListener(this.d.G).withNativeAdOptions(new NativeAdOptions.Builder().setAdChoicesPlacement(2).build()).build().loadAd(new AdRequest.Builder().build());
    }
}
