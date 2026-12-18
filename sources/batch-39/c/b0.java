package c;

import android.app.Activity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: PangleRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b0 extends s {
    public Activity A;
    public MainRewardVideoAdCallBack B;
    public PAGRewardedAd C;
    public String D = "";
    public String E = "";
    public b F = new b();
    public c G = new c();

    /* JADX INFO: compiled from: PangleRewardVideo.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (b0.this.C != null) {
                b0.this.C.show(b0.this.A);
            }
        }
    }

    /* JADX INFO: compiled from: PangleRewardVideo.java */
    public class b implements PAGRewardedAdLoadListener {
        public b() {
        }

        public final void onAdLoaded(Object obj) {
            b0.this.C = (PAGRewardedAd) obj;
            b0.this.C.setAdInteractionListener(b0.this.G);
            b0.this.B.onAdVideoCache();
        }

        public final void onError(int i, String str) {
            b0.this.B(i + ", " + str);
        }
    }

    /* JADX INFO: compiled from: PangleRewardVideo.java */
    public class c implements PAGRewardedAdInteractionListener {
        public c() {
        }

        public final void onAdClicked() {
            b0.this.B.onAdClick();
        }

        public final void onAdDismissed() {
            b0.this.B.onAdClose();
        }

        public final void onAdShowed() {
            b0 b0Var = b0.this;
            b0Var.B.onAdShow(aj.l.f(null, ((j.d) b0Var).e));
        }

        public final void onUserEarnedReward(PAGRewardItem pAGRewardItem) {
            b0.this.B.onReward("");
        }

        public final void onUserEarnedRewardFail(int i, String str) {
            AdLog.e("pangle UserEarnedRewardFail " + i + ", " + str);
        }
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.A = activity;
        this.B = aVar;
        i.e eVar = ((j.d) this).j;
        this.D = eVar.a;
        this.E = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.D);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.E);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), new w(this), this.D);
    }

    @Override // c.s
    public final void M() {
        try {
            this.A.runOnUiThread(new a());
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            D(e.getMessage());
        }
    }
}
