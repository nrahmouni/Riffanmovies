package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.CacheFlag;
import com.facebook.ads.redexgen.X.MP;
import com.facebook.ads.redexgen.X.Mo;
import com.facebook.ads.redexgen.X.NT;
import com.facebook.ads.redexgen.X.NU;
import com.facebook.ads.redexgen.X.TC;
import com.facebook.ads.redexgen.X.TE;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.hO;
import com.facebook.ads.redexgen.X.hP;
import com.facebook.ads.redexgen.X.hQ;
import com.facebook.ads.redexgen.X.iS;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6y, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01776y extends hQ {
    public C01776y(dL dLVar, NT nt) {
        super(dLVar, nt);
    }

    private hO A00(Runnable runnable) {
        return new hO(this, runnable);
    }

    public final Mo A0I() {
        iS successfullyLoadedAdapter = (iS) ((hQ) this).A01;
        if (successfullyLoadedAdapter != null) {
            return successfullyLoadedAdapter.A09();
        }
        return null;
    }

    public final void A0P() {
        iS interstitialAdapter = (iS) ((hQ) this).A01;
        interstitialAdapter.A0B();
    }

    public final void A0R(MP mp, TE te, TC tc, NU nu) {
        iS iSVar = (iS) mp;
        hP hPVar = new hP(this, nu, iSVar);
        A0H().postDelayed(hPVar, te.A05().A05());
        EnumSet enumSet = ((hQ) this).A08.A0B;
        if (enumSet == null) {
            enumSet = CacheFlag.ALL;
        }
        iSVar.A0A(((hQ) this).A0B, A00(hPVar), nu, enumSet, ((hQ) this).A08.A04, ((hQ) this).A08.A05, ((hQ) this).A08.A02);
    }
}
