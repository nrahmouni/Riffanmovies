package com.facebook.video.heroplayer.exocustom;

import android.graphics.drawable.ColorDrawable;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.aQ;
import com.facebook.ads.redexgen.X.ai;
import com.facebook.ads.redexgen.X.dL;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00040e extends C5Q {
    public static final int A00 = (int) (Wl.A02 * 20.0f);
    public static final int A01 = (int) (Wl.A02 * 16.0f);

    public C00040e(ai aiVar, String str, FH fh) {
        super(aiVar, false, str, fh);
    }

    public final boolean A02() {
        return false;
    }

    @Override // com.facebook.video.heroplayer.exocustom.C5Q
    public final void A1V(dL dLVar) {
        aQ titleDescContainer = getTitleDescContainer();
        titleDescContainer.setAlignment(3);
        titleDescContainer.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        titleDescContainer.setPadding(0, 0, 0, A00);
        getCtaButton().setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout = new LinearLayout(dLVar);
        XP.A0Q(linearLayout, new ColorDrawable(-1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, getMediaContainer().getId());
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A01, A01, A01, A01);
        linearLayout.addView(titleDescContainer);
        linearLayout.addView(getCtaButton());
        addView(getMediaContainer());
        addView(linearLayout);
    }
}
