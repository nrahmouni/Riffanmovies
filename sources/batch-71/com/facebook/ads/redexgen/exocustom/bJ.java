package com.facebook.ads.redexgen.exocustom;

import android.graphics.Typeface;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.Mz;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XH;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class bJ extends FrameLayout {
    public final int A00;
    public final RelativeLayout A01;
    public final KE A02;
    public static final int A05 = (int) (Wl.A02 * 36.0f);
    public static final int A06 = (int) (Wl.A02 * 36.0f);
    public static final int A03 = (int) (Wl.A02 * 23.0f);
    public static final int A04 = (int) (Wl.A02 * 3.0f);
    public static final int A07 = (int) (Wl.A02 * 4.0f);

    public bJ(dL dLVar, KE ke, AbstractC0263hy abstractC0263hy, US us, InterfaceC0002Xn interfaceC0002Xn, eX eXVar, XH xh, My my, a4 a4Var) {
        super(dLVar);
        this.A00 = my.A09(true);
        this.A01 = new RelativeLayout(dLVar);
        addView(this.A01, new FrameLayout.LayoutParams(-1, -1));
        this.A01.setClickable(false);
        A01(dLVar, abstractC0263hy.A20().A0J().A04());
        if (ke == null) {
            this.A02 = new KE(dLVar, abstractC0263hy.A0r(), null, us, interfaceC0002Xn, eXVar, xh, abstractC0263hy.A21());
        } else {
            this.A02 = ke;
        }
        A03();
        this.A02.setCta(abstractC0263hy.A20().A0J(), abstractC0263hy.A25(), new HashMap(), a4Var);
        this.A02.setIsInAppBrowser(true);
        FrameLayout.LayoutParams ctaButtonParams = new FrameLayout.LayoutParams(-1, -1);
        addView(this.A02, ctaButtonParams);
    }

    private void A00(dL dLVar, View view) {
        ImageView imageView = new ImageView(dLVar);
        imageView.setImageBitmap(XY.A01(XX.MINIMIZE_ARROW));
        imageView.setRotation(180.0f);
        imageView.setClickable(false);
        imageView.setColorFilter(this.A00);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A03, A03);
        imageView.setPadding(A04, A04, A04, A04);
        layoutParams.addRule(2, view.getId());
        layoutParams.addRule(14);
        this.A01.addView(imageView, layoutParams);
    }

    private void A01(dL dLVar, String str) {
        Button button = new Button(dLVar);
        XP.A0I(button);
        button.setPadding(A06, 0, A06, 0);
        button.setText(str.toUpperCase(Locale.getDefault()));
        button.setTextSize(14.0f);
        button.setTypeface(Typeface.defaultFromStyle(1));
        XP.A0M(button, this.A00, A07);
        button.setTextColor(-16777216);
        RelativeLayout.LayoutParams ctaParams = new RelativeLayout.LayoutParams(-2, A05);
        ctaParams.addRule(12);
        ctaParams.addRule(14);
        this.A01.addView(button, ctaParams);
        A00(dLVar, button);
    }

    public final ME A02(String str) {
        return this.A02.A0E(str);
    }

    public final void A03() {
        this.A02.setBackgroundColor(0);
        this.A02.setTextColor(0);
    }

    @Override // android.view.View
    public final boolean performClick() {
        return this.A02.performClick();
    }

    public void setAutoClickTime(AbstractC0263hy abstractC0263hy, AbstractC0001Xm abstractC0001Xm) {
        this.A02.A0F(abstractC0263hy, abstractC0001Xm);
    }

    public void setCta(Mz mz, String str, HashMap<String, String> extras, a4 a4Var) {
        this.A02.setCta(mz, str, extras, a4Var);
    }
}
