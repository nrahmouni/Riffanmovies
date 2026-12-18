package e;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.IDUtil;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.NativeAdLoader;
import sg.bigo.ads.api.NativeAdRequest;

/* JADX INFO: compiled from: BigoWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class j implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ n b;

    /* JADX INFO: compiled from: BigoWorldNative.java */
    public class a implements AdLoadListener<NativeAd> {
        public a() {
        }

        public final void onAdLoaded(@NonNull Ad ad) {
            n.Z(j.this.b, (NativeAd) ad);
            n.a0(j.this.b).setAdInteractionListener(n.W(j.this.b));
            int dimensionPixelOffset = j.this.a.getResources().getDimensionPixelOffset(IDUtil.getDimen(j.this.a, "dp_135"));
            j jVar = j.this;
            d.a aVar = new d.a(jVar.a, n.a0(jVar.b));
            aVar.c(j.this.a, -1, dimensionPixelOffset, -1, dimensionPixelOffset);
            aVar.f();
            aj.w.a(aVar.b());
            n.c0(j.this.b).onAdLoaded(aVar.b());
        }

        public final void onError(@NonNull AdError adError) {
            n.Y(j.this.b, adError.getCode() + ", " + adError.getMessage());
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
        new NativeAdLoader.Builder().withAdLoadListener(new a()).build().loadAd((NativeAdRequest) ((NativeAdRequest.Builder) new NativeAdRequest.Builder().withSlotId(n.X(this.b))).build());
    }
}
