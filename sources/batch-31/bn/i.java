package bn;

import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;

/* JADX INFO: compiled from: ApplovinPauseInterstitial.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class i implements aj.p.f {
    public final /* synthetic */ w a;

    public i(w wVar) {
        this.a = wVar;
    }

    public final void a(String str) {
        this.a.B(str);
    }

    public final void b(MaxAd maxAd) {
        w wVar = this.a;
        StringBuilder sbIL1Iii = I1I.IL1Iii("applovin_");
        sbIL1Iii.append(maxAd.getNetworkName());
        wVar.J(sbIL1Iii.toString());
        this.a.A(maxAd);
    }

    public final void c(double d2) {
        this.a.p(d2);
    }
}
