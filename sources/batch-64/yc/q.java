package yc;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.ILil;
import com.yk.e.callBack.MainInterstitialAdCallBack;
import com.yk.e.util.AdLog;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.AdInteractionListener;
import sg.bigo.ads.api.InterstitialAd;

/* JADX INFO: compiled from: BigoInterstatial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class q extends u {
    public MainInterstitialAdCallBack B;
    public InterstitialAd C;
    public String D = "";
    public a E = new a();

    /* JADX INFO: compiled from: BigoInterstatial.java */
    public class a implements AdInteractionListener {
        public final void onAdOpened() {
        }

        public a() {
        }

        public final void onAdClicked() {
            q.this.B.onAdClick();
        }

        public final void onAdClosed() {
            q.this.B.onAdClose();
        }

        public final void onAdError(@NonNull AdError adError) {
            q.this.B(adError.getCode() + ", " + adError.getMessage());
        }

        public final void onAdImpression() {
            q qVar = q.this;
            qVar.B.onAdShow(aj.l.f(null, ((j.d) qVar).e));
        }
    }

    @Override // yc.u
    public final void L(Activity activity, j.p.a aVar) {
        this.B = aVar;
        i.e eVar = ((j.d) this).j;
        String str = eVar.a;
        this.D = eVar.c;
        ILil.IL1Iii(activity, str, new j(this));
    }

    @Override // yc.u
    public final void N() {
        try {
            InterstitialAd interstitialAd = this.C;
            if (interstitialAd == null) {
                B("channelAd is null");
            } else if (!interstitialAd.isExpired()) {
                this.C.show();
            } else {
                this.C.destroy();
                B("channelAd is expired");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
