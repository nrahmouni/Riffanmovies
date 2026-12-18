package f;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.ILil;
import com.yk.e.callBack.MainBannerCallBack;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.NativeAd;

/* JADX INFO: compiled from: BigoBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b extends l {
    public MainBannerCallBack C;
    public NativeAd D;
    public String E = "";
    public a F = new a();

    /* JADX INFO: compiled from: BigoBanner.java */
    public class a implements AdInteractionListener {
        public final void onAdOpened() {
        }

        public a() {
        }

        public final void onAdClicked() {
            b.this.C.onAdClick();
        }

        public final void onAdClosed() {
            b.this.C.onAdClose();
        }

        public final void onAdError(@NonNull AdError adError) {
            b.this.B(adError.getCode() + ", " + adError.getMessage());
        }

        public final void onAdImpression() {
            b bVar = b.this;
            bVar.C.onAdShow(aj.l.f(null, ((j.d) bVar).e));
        }
    }

    @Override // f.l
    public final void M(Activity activity, j.k.a aVar) {
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        String str = eVar.a;
        this.E = eVar.c;
        ILil.IL1Iii(activity, str, new m(this, activity));
    }
}
