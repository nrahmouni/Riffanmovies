package com.facebook.video.heroplayer.exocustom;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.redexgen.X.Or;
import com.facebook.ads.redexgen.X.SM;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eW;
import com.facebook.ads.redexgen.X.eX;
import com.facebook.ads.redexgen.X.eY;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.26, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass26 extends Or<eX> implements SM {
    public dL A00;
    public boolean A01;

    public AnonymousClass26(eX eXVar, dL dLVar) {
        super(eXVar);
        this.A00 = dLVar;
        this.A01 = false;
    }

    private void A00(int i) {
        if (!this.A01) {
            this.A00.A0F().A3n(i);
        }
        this.A01 = true;
    }

    public final void A07() {
        eX eXVar = (eX) A08();
        if (eXVar == null) {
            A00(0);
            return;
        }
        View viewA0C = eX.A0C(eXVar);
        eW eWVar = (eW) eX.A0I(eXVar).get();
        int i = 1;
        boolean z = viewA0C == null;
        if (z || eWVar == null) {
            if (eX.A0P(eXVar)) {
                if (!z) {
                    i = 2;
                }
                A00(i);
                return;
            }
            return;
        }
        eY eYVarA0E = eX.A0E(viewA0C, eX.A03(eXVar), this.A00);
        if (eYVarA0E.A04()) {
            eX.A05(eXVar);
        } else {
            eX.A07(eXVar, 0);
        }
        boolean z2 = eX.A04(eXVar) > eX.A06(eXVar);
        boolean wasViewable = eX.A0F(eXVar) != null && eX.A0F(eXVar).A04();
        if (z2 || !eYVarA0E.A04()) {
            eX.A0G(eXVar, eYVarA0E);
        }
        String strValueOf = String.valueOf(eYVarA0E.A01());
        synchronized (eXVar) {
            eX.A0J(eXVar).put(strValueOf, Integer.valueOf((eX.A0J(eXVar).containsKey(strValueOf) ? ((Integer) eX.A0J(eXVar).get(strValueOf)).intValue() : 0) + 1));
        }
        if (z2 && !wasViewable) {
            this.A01 = true;
            eX.A0A(eXVar, System.currentTimeMillis());
            if (eX.A0P(eXVar)) {
                this.A00.A0F().A3o();
            }
            eWVar.A03();
            if (BuildConfigApi.isDebug() && AdInternalSettings.isVisibleAnimation()) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(500L);
                viewA0C.startAnimation(alphaAnimation);
            }
            if (!eX.A0Q(eXVar)) {
                return;
            }
        } else if (!z2 && wasViewable) {
            this.A01 = true;
            if (eX.A0P(eXVar)) {
                this.A00.A0F().A3K(eYVarA0E.A02());
            }
            eWVar.A00();
        } else {
            eWVar.A02();
            if (!this.A01 && eX.A0P(eXVar)) {
                this.A00.A0F().A3m(eYVarA0E.A02());
            }
            this.A01 = true;
        }
        if (!eX.A0O(eXVar) && eX.A0D(eXVar) != null) {
            eX.A0B(eXVar).postDelayed(eX.A0D(eXVar), eX.A02(eXVar));
        }
    }

    public final dL A6e() {
        return this.A00;
    }
}
