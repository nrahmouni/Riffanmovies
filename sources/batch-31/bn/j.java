package bn;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.inf.IComCallback;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.NativeAdLoader;
import sg.bigo.ads.api.NativeAdRequest;

/* JADX INFO: compiled from: BigoPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class j implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ n b;

    /* JADX INFO: compiled from: BigoPauseInterstitial.java */
    public class a implements AdLoadListener<NativeAd> {
        public a() {
        }

        public final void onAdLoaded(@NonNull Ad ad) {
            int i;
            int i2;
            j.this.b.F = (NativeAd) ad;
            j.this.b.F.setAdInteractionListener(j.this.b.J);
            j jVar = j.this;
            n nVar = jVar.b;
            i.e eVar = ((j.d) nVar).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1000;
            }
            int i3 = i;
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 570;
            }
            nVar.G = new d.a(jVar.a, nVar.F);
            d.a aVar = j.this.b.G;
            j jVar2 = j.this;
            Activity activity = jVar2.a;
            n nVar2 = jVar2.b;
            aVar.c(activity, i3, i2, nVar2.A, nVar2.B);
            j.this.b.G.a();
            j.this.b.G.e(j.this.b.I);
            aj.w.a(j.this.b.G.b());
            j.this.b.E.onAdLoaded(j.this.b.G.b());
        }

        public final void onError(@NonNull AdError adError) {
            j.this.b.B(adError.getCode() + ", " + adError.getMessage());
        }
    }

    public j(n nVar, Activity activity) {
        this.b = nVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        new NativeAdLoader.Builder().withAdLoadListener(new a()).build().loadAd((NativeAdRequest) ((NativeAdRequest.Builder) new NativeAdRequest.Builder().withSlotId(this.b.H)).build());
    }
}
