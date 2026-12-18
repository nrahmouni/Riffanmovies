package e;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.ILil;
import com.yk.e.callBack.MainWdNativeAdCallback;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;

/* JADX INFO: compiled from: BigoWorldNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class n extends q {
    public MainWdNativeAdCallback K;
    public NativeAd L;
    public String M = "";
    public a N = new a();

    /* JADX INFO: compiled from: BigoWorldNative.java */
    public class a implements AdInteractionListener {
        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdOpened() {
        }

        public a() {
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClicked() {
            n.this.K.onAdClick();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdClosed() {
            n.this.K.onAdClose();
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdError(@NonNull AdError adError) {
            n.this.B(adError.getCode() + ", " + adError.getMessage());
        }

        @Override // sg.bigo.ads.api.AdInteractionListener
        public final void onAdImpression() {
            n nVar = n.this;
            nVar.K.onAdShow(aj.l.f(null, ((j.d) nVar).e));
        }
    }

    @Override // e.q
    public final void O(Activity activity, j.n.a aVar) {
        this.K = aVar;
        i.e eVar = ((j.d) this).j;
        String str = eVar.a;
        this.M = eVar.c;
        ILil.IL1Iii(activity, str, new j(this, activity));
    }
}
