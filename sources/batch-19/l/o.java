package l;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.ILil;
import com.yk.e.callBack.MainNativeAdCallBack;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;

/* JADX INFO: compiled from: BigoNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class o extends r {
    public MainNativeAdCallBack A;
    public NativeAd B;
    public String C = "";
    public a D = new a();

    /* JADX INFO: compiled from: BigoNative.java */
    public class a implements AdInteractionListener {
        public final void onAdOpened() {
        }

        public a() {
        }

        public final void onAdClicked() {
            o.this.A.onAdClick();
        }

        public final void onAdClosed() {
            o.this.A.onAdClose();
        }

        public final void onAdError(@NonNull AdError adError) {
            o.this.B(adError.getCode() + ", " + adError.getMessage());
        }

        public final void onAdImpression() {
            o oVar = o.this;
            oVar.A.onAdShow(aj.l.f(null, ((j.d) oVar).e));
        }
    }

    public final void L(Activity activity, int i, int i2, j.j.a aVar) {
        this.A = aVar;
        i.e eVar = ((j.d) this).j;
        String str = eVar.a;
        this.C = eVar.c;
        ILil.IL1Iii(activity, str, new k(this, activity, i, i2, aVar));
    }
}
