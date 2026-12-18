package k;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.yk.e.ILil;
import com.yk.e.callBack.MainSplashAdCallBack;
import com.yk.e.util.AdLog;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.SplashAd;
import sg.bigo.ads.api.SplashAdInteractionListener;

/* JADX INFO: compiled from: BigoSplash.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class p extends t {
    public Activity B;
    public MainSplashAdCallBack C;
    public SplashAd D;
    public String E = "";
    public a F = new a();

    /* JADX INFO: compiled from: BigoSplash.java */
    public class a implements SplashAdInteractionListener {
        public final void onAdClosed() {
        }

        public final void onAdFinished() {
        }

        public final void onAdOpened() {
        }

        public a() {
        }

        public final void onAdClicked() {
            p.this.C.onAdClick();
        }

        public final void onAdError(@NonNull AdError adError) {
            p.this.B(adError.getCode() + ", " + adError.getMessage());
        }

        public final void onAdImpression() {
            p pVar = p.this;
            pVar.C.onAdShow(aj.l.f(null, ((j.d) pVar).e));
        }

        public final void onAdSkipped() {
            p.this.C.onAdClose();
        }
    }

    @Override // k.t
    public final void L(Activity activity, ViewGroup viewGroup, j.h.a aVar) {
        this.B = activity;
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        String str = eVar.a;
        this.E = eVar.c;
        ILil.IL1Iii(activity, str, new j(this, activity));
    }

    @Override // k.t
    public final void N() {
        try {
            SplashAd splashAd = this.D;
            if (splashAd == null) {
                B("channelSplashAd is null");
                return;
            }
            if (splashAd.isExpired()) {
                this.D.destroy();
                B("channelSplashAd is expired");
                return;
            }
            Activity activity = this.B;
            if (activity == null || activity.isFinishing()) {
                B("SplashAD activity is finish!");
            } else {
                this.D.show();
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
