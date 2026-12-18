package e;

import android.app.Activity;
import com.google.android.gms.ads.AdLoader;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.yk.e.I1I;
import com.yk.e.inf.IComCallback;
import com.yk.e.object.AdInfo;
import com.yk.e.util.IDUtil;

/* JADX INFO: compiled from: AdmobWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ d b;

    /* JADX INFO: compiled from: AdmobWorldNative.java */
    public class a implements NativeAd.OnNativeAdLoadedListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(AdValue adValue) {
            String str;
            g.this.b.p(adValue.getValueMicros() / 1000000);
            d dVar = g.this.b;
            StringBuilder sbIL1Iii = I1I.IL1Iii("admob_");
            sbIL1Iii.append(d.d0(g.this.b).getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
            dVar.J(sbIL1Iii.toString());
            g.this.b.A(adValue);
            d.Z(g.this.b, new AdInfo());
            d.c0(g.this.b).setRevenue(adValue.getValueMicros() / 1000000);
            int precisionType = adValue.getPrecisionType();
            if (precisionType == 0) {
                str = "UNKNOWN";
            } else if (precisionType != 1) {
                str = precisionType != 3 ? "PUBLISHER_PROVIDED" : "PRECISE";
            } else {
                str = "ESTIMATED";
            }
            d.c0(g.this.b).setRevenuePrecision(str);
            d.c0(g.this.b).setNetworkName(d.d0(g.this.b).getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
        }

        public final void onNativeAdLoaded(NativeAd nativeAd) {
            d.Y(g.this.b, nativeAd);
            nativeAd.setOnPaidEventListener(new f(this));
            int dimensionPixelOffset = g.this.a.getResources().getDimensionPixelOffset(IDUtil.getDimen(g.this.a, "dp_135"));
            g gVar = g.this;
            d.a0(gVar.b, new d.b(gVar.a, nativeAd));
            d.W(g.this.b).e();
            d.W(g.this.b).c(g.this.a, -1, dimensionPixelOffset, -1, dimensionPixelOffset);
        }
    }

    public g(d dVar, Activity activity) {
        this.b = dVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.D(str);
    }

    public final void onSuccess() {
        new AdLoader.Builder(this.a, d.f0(this.b)).withNativeAdOptions(new NativeAdOptions.Builder().setVideoOptions(new VideoOptions.Builder().setStartMuted(false).build()).build()).forNativeAd(new a()).withAdListener(d.e0(this.b)).withNativeAdOptions(new NativeAdOptions.Builder().setAdChoicesPlacement(2).build()).build().loadAd(new AdRequest.Builder().build());
    }
}
