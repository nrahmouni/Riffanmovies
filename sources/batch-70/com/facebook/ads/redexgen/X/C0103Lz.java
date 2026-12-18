package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0103Lz extends Y3 {
    public 3i A00;
    public boolean A01;
    public boolean A02;
    public final ViewGroup A03;
    public final SF A04;
    public final US A05;
    public final E1 A06;
    public final DX A07;
    public final DV A08;
    public final D6 A09;
    public final D3 A0A;
    public final D1 A0B;
    public final eW A0C;
    public final eX A0D;

    public C0103Lz(dL dLVar, US us, SF sf, C0307Ua c0307Ua, View.OnClickListener onClickListener) {
        super(dLVar, onClickListener);
        this.A02 = false;
        this.A01 = false;
        this.A07 = new 63(this);
        this.A08 = new 62(this);
        this.A05 = us;
        this.A04 = sf;
        this.A0C = A00();
        this.A0D = A07();
        this.A03 = new FrameLayout(dLVar);
        addView(this.A03, new RelativeLayout.LayoutParams(-1, -1));
        this.A06 = A01(c0307Ua);
        this.A0A = A04();
        this.A09 = A03();
        this.A0B = A06(c0307Ua);
        A0C();
    }

    private MA A00() {
        return new MA(this);
    }

    private E1 A01(C0307Ua c0307Ua) {
        E1 e1 = new E1(((Y3) this).A01);
        XP.A0I(e1);
        e1.setFunnelLoggingHandler(c0307Ua);
        e1.getEventBus().A03(this.A07, this.A08);
        if (U7.A1U(((Y3) this).A01)) {
            e1.setVolume(0.0f);
        }
        if (!U7.A1P(((Y3) this).A01)) {
            e1.setOnClickListener(new Y5(this));
        }
        RelativeLayout.LayoutParams videoLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        videoLayoutParams.addRule(13);
        addView(e1, videoLayoutParams);
        return e1;
    }

    private D6 A03() {
        D6 d6 = new D6(((Y3) this).A01);
        d6.setTextColor(-1);
        XP.A0W(d6, false, 12);
        d6.setGravity(17);
        this.A06.A0i(d6);
        return d6;
    }

    private D3 A04() {
        D3 d3 = new D3(((Y3) this).A01);
        this.A06.A0i(d3);
        return d3;
    }

    private D1 A06(C0307Ua c0307Ua) {
        D1 d1 = new D1(((Y3) this).A01, c0307Ua, true);
        d1.setBackgroundPaintColor(855638016);
        this.A06.A0i(d1);
        return d1;
    }

    private eX A07() {
        return new eX(this, 50, true, new WeakReference(this.A0C), ((Y3) this).A01);
    }

    private void A08() {
        if (getVisibility() == 0 && this.A01 && hasWindowFocus()) {
            this.A0D.A0U();
        } else {
            this.A0D.A0V();
        }
    }

    public final void A0A() {
        this.A0D.A0V();
        this.A06.getEventBus().A04(this.A07, this.A08);
        this.A06.A0Z();
        XP.A0H(this.A06);
        if (this.A00 != null) {
            this.A00.A0p();
        }
    }

    public final void A0B() {
        this.A0B.A09();
        this.A02 = true;
        this.A0D.A0U();
    }

    public final void A0C() {
        super.A0C();
        if (U7.A1V(((Y3) this).A01)) {
            XP.A0H(this.A0A);
            this.A0A.setLayoutParams(A00(true, false));
            addView(this.A0A);
        }
        if (U7.A1R(((Y3) this).A01)) {
            XP.A0H(this.A09);
            this.A09.setLayoutParams(A00(true, true));
            addView(this.A09);
        }
        if (U7.A1T(((Y3) this).A01)) {
            XP.A0H(this.A0B);
            this.A0B.setLayoutParams(A00(false, false));
            addView(this.A0B);
        }
    }

    public final boolean A0D() {
        return this.A06.A0o();
    }

    public final boolean A0E() {
        if (getMeasuredWidth() <= 0 || this.A06.getMeasuredWidth() <= 0) {
            return true;
        }
        int measuredWidth = (int) (((double) (getMeasuredWidth() - this.A06.getMeasuredWidth())) / 2.0d);
        int i = Y3.A05;
        int widthGap = Y3.A04;
        return measuredWidth > i + (widthGap * 2);
    }

    public final C0103Lz A0F(String str, String str2, String str3, String str4, String str5) {
        this.A06.setVideoURI(this.A04.A0T(str2));
        this.A00 = new 3i(((Y3) this).A01, this.A05, this.A06, str);
        if (str3 != null && !TextUtils.isEmpty(str3)) {
            new KZ(this.A03, ((Y3) this).A01).A05(this.A03.getHeight(), this.A03.getWidth()).A06(new M0(this)).A07(str3);
        }
        if (str5 != null) {
            this.A0A.setPlayAccessibilityLabel(str4);
        }
        if (str5 != null) {
            this.A0A.setPauseAccessibilityLabel(str5);
        }
        return this;
    }

    public int getMediaViewId() {
        return this.A06.getId();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A01 = true;
        A08();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A01 = false;
        A08();
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        A08();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        A08();
    }
}
