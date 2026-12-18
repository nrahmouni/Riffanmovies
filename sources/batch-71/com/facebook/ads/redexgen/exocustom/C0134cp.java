package com.facebook.ads.redexgen.exocustom;

import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.2R;
import com.facebook.ads.redexgen.X.2p;
import com.facebook.ads.redexgen.X.3D;
import com.facebook.ads.redexgen.X.3i;
import com.facebook.ads.redexgen.X.5y;
import com.facebook.ads.redexgen.X.D1;
import com.facebook.ads.redexgen.X.D4;
import com.facebook.ads.redexgen.X.E1;
import com.facebook.ads.redexgen.X.EG;
import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Wl;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0134cp extends FrameLayout {
    public static final int A08 = (int) (Wl.A02 * 16.0f);
    public 5y A00;
    public EG A01;
    public 3i A02;
    public D1 A03;
    public 2p A04;
    public 2R A05;
    public final dL A06;
    public final Ua A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: length=12; index=12
    	at zp5sd9.w888ba.znv64g(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:7)
    	at zp5sd9.w888ba.b4mqaw(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:246)
    	at sw83fg.mye8t4.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:52)
    	at gk2uvk.tnu2vw.fesvk4(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:9)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.aq9rv5(r8-map-id-030514c31885d77150ebcfd0a7e1ecefa2023112c3e29ba65ffe6f55e712d2be:1)
     */
    public final void A04(US us, String str, Map<String, String> map) {
        A02();
        this.A02 = new 3i(this.A06, us, this.A00, str, null, map);
        if (U7.A1v(this.A06)) {
            this.A01 = new EG(this.A06, us, this.A00, str, false, this.A02, map);
        } else {
            this.A01 = null;
        }
    }

    public C0134cp(dL dLVar, Ua ua) {
        super(dLVar);
        this.A07 = ua;
        this.A06 = dLVar;
        setUpView(dLVar);
    }

    public final void A01() {
        this.A00.A0l(true, 10);
    }

    public final void A02() {
        if (this.A01 != null) {
            this.A01.A07();
            this.A01 = null;
        }
        if (this.A02 != null) {
            this.A02.A0p();
            this.A02 = null;
        }
    }

    public final void A03(Tf tf) {
        this.A00.getEventBus().A05(tf);
    }

    public final void A05(EnumC0146db enumC0146db) {
        this.A00.A0h(enumC0146db, 13);
    }

    public final boolean A06() {
        return this.A00.A0s();
    }

    public E1 getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return this.A00.getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(dL dLVar) {
        this.A00.A0b();
        this.A04 = new 2p(dLVar);
        this.A00.A0i(this.A04);
        this.A03 = new D1(dLVar, this.A07);
        this.A00.A0i(new 3D(dLVar));
        this.A00.A0i(this.A03);
        this.A05 = new 2R(dLVar, true, this.A07);
        this.A00.A0i(this.A05);
        this.A00.A0i(new D4(this.A05, EnumC0160dr.A02, true, true));
        if (!this.A00.A0n()) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.setMargins(A08, A08, A08, A08);
        this.A03.setLayoutParams(layoutParams);
        this.A00.addView(this.A03);
    }

    private void setUpVideo(dL dLVar) {
        this.A00 = new 5y(dLVar);
        this.A00.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        XP.A0I(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC0133co(this));
    }

    private void setUpView(dL dLVar) {
        setUpVideo(dLVar);
        setUpPlugins(dLVar);
    }

    public void setVideoURI(String str) {
        this.A00.setVideoURI(str);
    }

    public void setVolume(float f) {
        this.A00.setVolume(f);
        this.A03.A09();
    }
}
