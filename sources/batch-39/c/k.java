package c;

import android.app.Activity;
import com.vungle.ads.RewardedAd;
import com.yk.e.I1I;
import com.yk.e.ILil;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: VungleRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class k extends s {
    public Activity B;
    public MainRewardVideoAdCallBack C;
    public RewardedAd G;
    public boolean A = false;
    public boolean D = false;
    public String E = "";
    public String F = "";

    @Override // j.f
    public final void B(String str) {
        if (this.D) {
            return;
        }
        super.B(str);
    }

    @Override // c.s
    public final void L(Activity activity, int i, j.e.a aVar) {
        this.B = activity;
        this.C = aVar;
        i.e eVar = ((j.d) this).j;
        this.E = eVar.a;
        this.F = eVar.c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("appID ");
        sbIL1Iii.append(this.E);
        sbIL1Iii.append(", posID ");
        sbIL1Iii.append(this.F);
        AdLog.d(sbIL1Iii.toString());
        ILil.IL1Iii(activity.getApplicationContext(), this.E, new u(this, activity, aVar));
    }

    @Override // c.s
    public final void M() {
        try {
            RewardedAd rewardedAd = this.G;
            if (rewardedAd == null || !rewardedAd.canPlayAd().booleanValue()) {
                B("rewardedAd cannot play!");
            } else {
                this.G.play(this.B);
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
            z(e);
        }
    }
}
