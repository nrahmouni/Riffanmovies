package f;

import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;

/* JADX INFO: compiled from: ApplovinBanner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class s implements aj.p.f {
    public final /* synthetic */ p a;

    public s(p pVar) {
        this.a = pVar;
    }

    public final void a(String str) {
        this.a.B(str);
    }

    public final void b(MaxAd maxAd) {
        p pVar = this.a;
        StringBuilder sbIL1Iii = I1I.IL1Iii("applovin_");
        sbIL1Iii.append(maxAd.getNetworkName());
        pVar.J(sbIL1Iii.toString());
        this.a.A(maxAd);
    }

    public final void c(double d) {
        this.a.p(d);
    }
}
