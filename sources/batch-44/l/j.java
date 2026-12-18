package l;

import com.applovin.mediation.MaxAd;
import com.yk.e.I1I;

/* JADX INFO: compiled from: ApplovinNative.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class j implements aj.p.f {
    public final /* synthetic */ x a;

    public j(x xVar) {
        this.a = xVar;
    }

    public final void a(String str) {
        this.a.B(str);
    }

    public final void b(MaxAd maxAd) {
        x xVar = this.a;
        StringBuilder sbIL1Iii = I1I.IL1Iii("applovin_");
        sbIL1Iii.append(maxAd.getNetworkName());
        xVar.J(sbIL1Iii.toString());
        this.a.A(maxAd);
    }

    public final void c(double d) {
        this.a.p(d);
    }
}
