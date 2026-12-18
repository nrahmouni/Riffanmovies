package f;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.inf.IComCallback;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.NativeAdLoader;
import sg.bigo.ads.api.NativeAdRequest;

/* JADX INFO: compiled from: BigoBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ b b;

    /* JADX INFO: compiled from: BigoBanner.java */
    public class a implements AdLoadListener<NativeAd> {
        public a() {
        }

        public final void onAdLoaded(@NonNull Ad ad) {
            int i;
            int i2;
            m.this.b.D = (NativeAd) ad;
            m.this.b.D.setAdInteractionListener(m.this.b.F);
            m mVar = m.this;
            b bVar = mVar.b;
            i.e eVar = ((j.d) bVar).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1000;
            }
            int i3 = i;
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 570;
            }
            int i5 = i2;
            d.a aVar = new d.a(mVar.a, bVar.D);
            m mVar2 = m.this;
            Activity activity = mVar2.a;
            b bVar2 = mVar2.b;
            aVar.c(activity, i3, i5, bVar2.A, bVar2.B);
            aj.w.a(aVar.b());
            m.this.b.C.onAdLoaded(aVar.b());
        }

        public final void onError(@NonNull AdError adError) {
            m.this.b.B(adError.getCode() + ", " + adError.getMessage());
        }
    }

    public m(b bVar, Activity activity) {
        this.b = bVar;
        this.a = activity;
    }

    public final void onFailed(int i, String str) {
        this.b.B(str);
    }

    public final void onSuccess() {
        new NativeAdLoader.Builder().withAdLoadListener(new a()).build().loadAd((NativeAdRequest) ((NativeAdRequest.Builder) new NativeAdRequest.Builder().withSlotId(this.b.E)).build());
    }
}
