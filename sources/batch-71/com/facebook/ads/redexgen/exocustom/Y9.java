package com.facebook.ads.redexgen.exocustom;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.ads.redexgen.X.61;
import com.facebook.ads.redexgen.X.Ly;
import com.facebook.ads.redexgen.X.Lz;
import com.facebook.ads.redexgen.X.MZ;
import com.facebook.ads.redexgen.X.Ml;
import com.facebook.ads.redexgen.X.Mn;
import com.facebook.ads.redexgen.X.Mp;
import com.facebook.ads.redexgen.X.My;
import com.facebook.ads.redexgen.X.O3;
import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Up;
import com.facebook.ads.redexgen.X.WN;
import com.facebook.ads.redexgen.X.WQ;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XH;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class Y9 extends FrameLayout {
    public static byte[] A0C;
    public static String[] A0D = {"EYRP1PEEhxzmFZofVXiCCrEXWQs6qPAa", "IPRTBS", "NsAYUXCCkxBbK0XyUhCt1xHChz5fZfMK", "fEJJ0", "6651Qynk9CVpAvzNTMvYSQKVDYa6iazW", "nD7S5n7VHEDKGeK1PzI1a27Vk58dSaaa", "vFV0GS7SjmRPmH7mLZ5yrXn6gSrRknN8", "LPfldR2r"};
    public static final int A0E;
    public boolean A00;
    public final iB A01;
    public final dL A02;
    public final US A03;
    public final Ua A04;
    public final XH A05;
    public final Mn A06;
    public final Y3 A07;
    public final eW A08;
    public final eX A09;
    public final String A0A;
    public final WeakReference<Y8> A0B;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=19; index=20
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public Y9(dL dLVar, US us, SF sf, WeakReference<Y8> weakReference, int i, int i2, int i3, int i4, iB iBVar, String str) {
        super(dLVar);
        this.A05 = new XH();
        this.A02 = dLVar;
        this.A03 = us;
        this.A01 = iBVar;
        this.A0B = weakReference;
        this.A0A = str;
        AbstractC0263hy abstractC0263hyA0C = this.A01.A0C();
        if (abstractC0263hyA0C == null) {
            throw new IllegalStateException(A09(0, 32, 86));
        }
        XP.A0K(this, -1);
        this.A04 = new Ua(this.A01.A7G(), this.A03);
        this.A08 = A06();
        this.A09 = A07(i, i4, i2, i3);
        LinearLayout linearLayout = new LinearLayout(dLVar);
        linearLayout.setOrientation(1);
        addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        this.A07 = A04(sf);
        if (this.A07 != null) {
            linearLayout.addView(this.A07, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
        this.A06 = A02(abstractC0263hyA0C);
        linearLayout.addView(this.A06, new LinearLayout.LayoutParams(-1, -2));
    }

    public static String A09(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            byte b = (byte) ((bArrCopyOfRange[i4] - i3) - 99);
            if (A0D[6].charAt(17) == 'I') {
                throw new RuntimeException();
            }
            A0D[6] = "HyV3wef6DGt1nbLL1fRSvAmBe6VeBas4";
            bArrCopyOfRange[i4] = b;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0F() {
        A0C = new byte[]{-6, 29, -39, 29, 26, 45, 26, -39, 27, 46, 39, 29, 37, 30, -39, 34, 44, -39, 28, 26, 39, 39, 40, 45, -39, 27, 30, -39, 39, 46, 37, 37, 52, 64, 62, -1, 55, 50, 52, 54, 51, 64, 64, 60, -1, 50, 53, 68, -1, 51, 50, 63, 63, 54, 67, -1, 52, 61, 58, 52, 60, 54, 53};
    }

    static {
        A0F();
        A0E = (int) (Wl.A02 * 40.0f);
    }

    private Mn A02(AbstractC0263hy abstractC0263hy) {
        My myA00;
        Mp mpA20 = abstractC0263hy.A20();
        61 r13 = new 61(this);
        if (getOrientation() == 1) {
            myA00 = abstractC0263hy.A1z().A01();
        } else {
            Ml mlA1z = abstractC0263hy.A1z();
            String[] strArr = A0D;
            if (strArr[1].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            A0D[7] = "bY8FFe1Y";
            myA00 = mlA1z.A00();
        }
        Mn mn = new Mn(this.A02, A0E, myA00, mpA20.A0J().A06(), A09(32, 31, 110), this.A03, r13, this.A09, this.A05, abstractC0263hy.A21());
        mn.setInfo(mpA20.A0I(), mpA20.A0J(), this.A01.A7G(), abstractC0263hy.A23().A01(), null, null);
        if (U7.A1M(this.A02)) {
            mn.A0g();
        }
        return mn;
    }

    private Y3 A04(SF sf) {
        Y6 y6 = new Y6(this);
        String strA0b = this.A01.A0b();
        if (A0H(sf, this.A01) && strA0b != null) {
            Lz lz = new Lz(this.A02, this.A03, sf, this.A04, y6);
            String strA7G = this.A01.A7G();
            String videoUrl = this.A01.A0E() != null ? this.A01.A0E().getUrl() : null;
            Lz videoView = lz.A0F(strA7G, strA0b, videoUrl, this.A01.A0O(), this.A01.A0N());
            if (U7.A1Q(this.A02)) {
                setViewAsCTA(videoView);
            }
            return videoView;
        }
        Up upA0E = this.A01.A0E();
        if (upA0E == null) {
            return null;
        }
        MZ mzA0F = new MZ(this.A02, y6).A0F(upA0E.getUrl());
        if (U7.A1O(this.A02)) {
            setViewAsCTA(mzA0F);
        }
        return mzA0F;
    }

    private Ly A06() {
        return new Ly(this);
    }

    private eX A07(int i, int i2, int i3, int i4) {
        eX eXVar = new eX(this, i, i2, true, new WeakReference(this.A08), this.A02);
        eXVar.A0W(i3);
        eXVar.A0X(i4);
        return eXVar;
    }

    private void A0C() {
        String strA0J = this.A01.A0J();
        if (!TextUtils.isEmpty(strA0J)) {
            WN wn = new WN();
            dL dLVar = this.A02;
            Uri uriA00 = WQ.A00(strA0J);
            String adChoicesLinkUrl = this.A01.A7G();
            WN.A0O(wn, dLVar, uriA00, adChoicesLinkUrl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0D() {
        this.A04.A04(UZ.A0A, null);
        if (!O3.A00(this.A02.A02()).A0O(this.A02, false)) {
            A0C();
            return;
        }
        AbstractC0018Yd abstractC0018YdA01 = AbstractC0019Ye.A01(this.A02, this.A03, this.A01.A7G(), this);
        if (abstractC0018YdA01 == null) {
            A0C();
            return;
        }
        XP.A0R(this);
        addView(abstractC0018YdA01, new FrameLayout.LayoutParams(-1, -1));
        abstractC0018YdA01.A0M();
    }

    private void A0E() {
        if (getVisibility() == 0 && this.A00 && hasWindowFocus()) {
            this.A09.A0U();
        } else {
            this.A09.A0V();
        }
    }

    public static boolean A0H(SF sf, iB iBVar) {
        String strA0b = iBVar.A0b();
        if (TextUtils.isEmpty(strA0b)) {
            return false;
        }
        String videoUrl = sf.A0T(strA0b);
        return !TextUtils.isEmpty(videoUrl);
    }

    public final void A0I() {
        if (this.A07 != null) {
            this.A07.A0A();
        }
        if (this.A09 != null) {
            this.A09.A0V();
        }
        XP.A0H(this);
    }

    public final void A0J() {
        if (this.A07 != null) {
            Y3 y3 = this.A07;
            if (A0D[2].charAt(13) == 'c') {
                throw new RuntimeException();
            }
            String[] strArr = A0D;
            strArr[0] = "hgkEcT5pEsAUKYMkvVnojxGMD5WCOUSh";
            strArr[5] = "qBRuzdoZQfMYUt1SZmDdshQz8Ndd8EXP";
            y3.A0B();
        }
    }

    private int getOrientation() {
        Activity activity = this.A02.A0E();
        if (activity != null) {
            return activity.getResources().getConfiguration().orientation;
        }
        return 1;
    }

    public eX getViewabilityChecker() {
        return this.A09;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.A00 = true;
        A0E();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00 = false;
        A0E();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.A05.A06(this.A02, motionEvent, this, this);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        A0E();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        A0E();
    }

    private void setViewAsCTA(View view) {
        view.setOnClickListener(new Y7(this));
    }
}
