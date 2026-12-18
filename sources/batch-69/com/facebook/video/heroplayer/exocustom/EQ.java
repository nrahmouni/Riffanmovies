package com.facebook.video.heroplayer.exocustom;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeBannerAd;
import com.facebook.ads.redexgen.X.Ur;
import com.facebook.ads.redexgen.X.Us;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.aL;
import com.facebook.ads.redexgen.X.dJ;
import com.facebook.ads.redexgen.X.dK;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.dM;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class EQ extends LinearLayout implements dM {
    public final NativeBannerAd A00;
    public final dL A01;
    public final ArrayList<View> A02;
    public static final int A04 = (int) (Wl.A02 * 42.0f);
    public static final int A03 = (int) (Wl.A02 * 48.0f);
    public static final int A05 = (int) (Wl.A02 * 54.0f);
    public static final int A07 = (int) (Wl.A02 * 4.0f);
    public static final int A06 = (int) (Wl.A02 * 8.0f);

    public EQ(dL dLVar, NativeBannerAd nativeBannerAd, Ur ur, Us us, MediaView mediaView, AdOptionsView adOptionsView) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams ctaButtonParams;
        super(dLVar);
        this.A02 = new ArrayList<>();
        this.A00 = nativeBannerAd;
        this.A01 = dLVar;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        int iA00 = A00(us);
        aL aLVar = new aL(this.A01);
        aLVar.setFullCircleCorners(true);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iA00, iA00);
        layoutParams2.gravity = 16;
        aLVar.addView(mediaView, new LinearLayout.LayoutParams(-1, -1));
        linearLayout.addView(aLVar, layoutParams2);
        dJ dJVar = new dJ(dLVar, this.A00, us, ur, adOptionsView);
        dJVar.setPadding(A06, 0, 0, 0);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(0, -2);
        layoutParams3.weight = 1.0f;
        layoutParams3.gravity = 16;
        linearLayout.addView(dJVar, layoutParams3);
        if (us == Us.A0A) {
            setPadding(A07, A07, A07, A07);
            setOrientation(0);
            layoutParams = new LinearLayout.LayoutParams(0, -1);
            ctaButtonParams = new LinearLayout.LayoutParams(-2, -1);
            linearLayout.setPadding(0, 0, A07, 0);
        } else {
            setPadding(A06, A06, A06, A06);
            setOrientation(1);
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
            ctaButtonParams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setPadding(0, 0, 0, A06);
        }
        layoutParams.weight = 1.0f;
        addView(linearLayout, layoutParams);
        TextView ctaButton = new TextView(getContext());
        ctaButton.setPadding(A06, A07, A06, A07);
        ur.A05(ctaButton);
        ctaButton.setText(this.A00.getAdCallToAction());
        addView(ctaButton, ctaButtonParams);
        this.A02.add(mediaView);
        this.A02.add(ctaButton);
    }

    public static int A00(Us us) {
        switch (dK.A00[us.ordinal()]) {
            case 1:
                return A04;
            case 2:
                return A03;
            default:
                return A05;
        }
    }

    public View getView() {
        return this;
    }

    public ArrayList<View> getViewsForInteraction() {
        return this.A02;
    }

    public final void unregisterView() {
        this.A00.unregisterView();
    }
}
