package c;

import android.app.Activity;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.yk.e.I1I;
import com.yk.e.callBack.MainRewardVideoAdCallBack;
import com.yk.e.inf.IComCallback;
import com.yk.e.util.AdLog;

/* JADX INFO: compiled from: ApplovinRewardVideo.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c implements IComCallback {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ MainRewardVideoAdCallBack b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f11c;

    public c(y yVar, Activity activity, j.e.a aVar) {
        this.f11c = yVar;
        this.a = activity;
        this.b = aVar;
    }

    public final void onFailed(int i, String str) {
        this.f11c.B(str);
    }

    public final void onSuccess() {
        y yVar = this.f11c;
        yVar.B = MaxRewardedAd.getInstance(yVar.E, this.a);
        if (this.f11c.B == null) {
            this.f11c.m("rewardedAd is null");
            return;
        }
        this.f11c.B.setListener(this.f11c.F);
        MaxAd maxAdB = aj.k.d().b(this.f11c.E);
        if (!this.f11c.B.isReady() || maxAdB == null) {
            this.f11c.B.loadAd();
            return;
        }
        AdLog.i("applovin ad has ready");
        this.f11c.C = true;
        this.f11c.p(maxAdB.getRevenue());
        y yVar2 = this.f11c;
        StringBuilder sbIL1Iii = I1I.IL1Iii("applovin_");
        sbIL1Iii.append(maxAdB.getNetworkName());
        yVar2.J(sbIL1Iii.toString());
        aj.k.d().c(this.f11c.E, maxAdB);
        this.b.onAdVideoCache();
    }
}
