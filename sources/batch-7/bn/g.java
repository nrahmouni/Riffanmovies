package bn;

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

/* JADX INFO: compiled from: AdmobPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ d b;

    /* JADX INFO: compiled from: AdmobPauseInterstitial.java */
    public class a implements NativeAd.OnNativeAdLoadedListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(AdValue adValue) {
            String str;
            g.this.b.p(adValue.getValueMicros() / 1000000);
            d dVar = g.this.b;
            StringBuilder sbIL1Iii = I1I.IL1Iii("admob_");
            sbIL1Iii.append(d.Y(g.this.b).getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
            dVar.J(sbIL1Iii.toString());
            g.this.b.A(adValue);
            d.U(g.this.b, new AdInfo());
            d.X(g.this.b).setRevenue(adValue.getValueMicros() / 1000000);
            int precisionType = adValue.getPrecisionType();
            if (precisionType == 0) {
                str = "UNKNOWN";
            } else if (precisionType != 1) {
                str = precisionType != 3 ? "PUBLISHER_PROVIDED" : "PRECISE";
            } else {
                str = "ESTIMATED";
            }
            d.X(g.this.b).setRevenuePrecision(str);
            d.X(g.this.b).setNetworkName(d.Y(g.this.b).getResponseInfo().getLoadedAdapterResponseInfo().getAdSourceName());
        }

        public final void onNativeAdLoaded(NativeAd nativeAd) {
            int i;
            int i2;
            d.T(g.this.b, nativeAd);
            nativeAd.setOnPaidEventListener(new f(this));
            g gVar = g.this;
            d dVar = gVar.b;
            i.e eVar = ((j.d) dVar).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1000;
            }
            int i3 = i;
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 570;
            }
            d.V(dVar, new d.b(gVar.a, nativeAd));
            d.R(g.this.b).a();
            d.R(g.this.b).d(d.b0(g.this.b));
            d.b bVarR = d.R(g.this.b);
            g gVar2 = g.this;
            Activity activity = gVar2.a;
            d dVar2 = gVar2.b;
            bVarR.c(activity, i3, i2, ((q) dVar2).A, ((q) dVar2).B);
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
        new AdLoader.Builder(this.a, d.a0(this.b)).withNativeAdOptions(new NativeAdOptions.Builder().setVideoOptions(new VideoOptions.Builder().setStartMuted(false).build()).build()).forNativeAd(new a()).withAdListener(d.Z(this.b)).withNativeAdOptions(new NativeAdOptions.Builder().setAdChoicesPlacement(2).build()).build().loadAd(new AdRequest.Builder().build());
    }
}
