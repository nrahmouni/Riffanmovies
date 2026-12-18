package c;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;
import sg.bigo.ads.api.AdError;
import sg.bigo.ads.api.RewardAdInteractionListener;
import sg.bigo.ads.api.RewardVideoAd;

/* JADX INFO: compiled from: BigoRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o extends s {
    public MainRewardVideoAdCallBack A;
    public RewardVideoAd B;
    public String C = "";
    public a D = new a();

    /* JADX INFO: compiled from: BigoRewardVideo.java */
    public class a implements RewardAdInteractionListener {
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

        public final void onAdRewarded() {
            o.this.A.onReward("");
        }
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = aVar;
        i.e eVar = ((j.d) this).j;
        String str = eVar.a;
        this.C = eVar.c;
        ILil.IL1Iii(activity, str, new j(this));
    }

    @Override // c.s
    public final void M() {
        try {
            RewardVideoAd rewardVideoAd = this.B;
            if (rewardVideoAd == null) {
                B("channelRewardAd is null");
            } else if (!rewardVideoAd.isExpired()) {
                this.B.show();
            } else {
                this.B.destroy();
                B("channelRewardAd is expired");
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
