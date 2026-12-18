package l;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.callBack.MainNativeAdCallBack;
import com.yk.e.inf.IComCallback;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdLoadListener;
import sg.bigo.ads.api.NativeAd;
import sg.bigo.ads.api.NativeAdLoader;
import sg.bigo.ads.api.NativeAdRequest;

/* JADX INFO: compiled from: BigoNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ MainNativeAdCallBack d;
    public final /* synthetic */ o e;

    /* JADX INFO: compiled from: BigoNative.java */
    public class a implements AdLoadListener<NativeAd> {
        public a() {
        }

        public final void onAdLoaded(@NonNull Ad ad) {
            int i;
            int i2;
            o.P(k.this.e, (NativeAd) ad);
            o.Q(k.this.e).setAdInteractionListener(o.M(k.this.e));
            k kVar = k.this;
            o oVar = kVar.e;
            i.e eVar = ((j.d) oVar).j;
            if (eVar == null || (i = eVar.d) == 0) {
                i = 1056;
            }
            int i3 = i;
            if (eVar == null || (i2 = eVar.e) == 0) {
                i2 = 465;
            }
            int i4 = i2;
            d.a aVar = new d.a(kVar.a, o.Q(oVar));
            k kVar2 = k.this;
            aVar.c(kVar2.a, i3, i4, kVar2.b, kVar2.c);
            aj.w.a(aVar.b());
            k.this.d.onAdLoaded(aVar.b());
        }

        public final void onError(@NonNull AdError adError) {
            o.O(k.this.e, adError.getCode() + ", " + adError.getMessage());
        }
    }

    public k(o oVar, Activity activity, int i, int i2, j.j.a aVar) {
        this.e = oVar;
        this.a = activity;
        this.b = i;
        this.c = i2;
        this.d = aVar;
    }

    public final void onFailed(int i, String str) {
        this.e.B(str);
    }

    public final void onSuccess() {
        new NativeAdLoader.Builder().withAdLoadListener(new a()).build().loadAd((NativeAdRequest) ((NativeAdRequest.Builder) new NativeAdRequest.Builder().withSlotId(o.N(this.e))).build());
    }
}
