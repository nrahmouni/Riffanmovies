package com.facebook.video.heroplayer.exocustom;

import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.aQ;
import com.facebook.ads.redexgen.X.ai;
import com.facebook.ads.redexgen.X.dL;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0f, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00050f extends C5Q {
    public static final int A00 = (int) (Wl.A02 * 12.0f);

    public C00050f(ai aiVar, String str, FH fh) {
        super(aiVar, true, str, fh);
    }

    public final boolean A01() {
        return false;
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5Q
    public final boolean A0C() {
        return false;
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5Q
    public final void A1V(dL dLVar) {
        aQ titleDescContainer = getTitleDescContainer();
        titleDescContainer.setAlignment(3);
        RelativeLayout.LayoutParams adTitleAndDescriptionLayoutParams = new RelativeLayout.LayoutParams(-1, -2);
        adTitleAndDescriptionLayoutParams.addRule(8, getMediaContainer().getId());
        titleDescContainer.setLayoutParams(adTitleAndDescriptionLayoutParams);
        titleDescContainer.setPadding(A00, A00, A00, A00);
        XP.A0P(titleDescContainer, getAdContextWrapper());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, getMediaContainer().getId());
        getCtaButton().setLayoutParams(layoutParams);
        addView(getMediaContainer());
        addView(titleDescContainer);
        addView(getCtaButton());
    }
}
