package com.facebook.video.heroplayer.exocustom;

import android.animation.AnimatorSet;
import android.net.Uri;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.facebook.ads.redexgen.X.Td;
import com.facebook.ads.redexgen.X.Te;
import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.WQ;
import com.facebook.ads.redexgen.X.XJ;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.dP;
import com.facebook.ads.redexgen.X.dQ;
import com.facebook.ads.redexgen.X.dT;
import com.facebook.ads.redexgen.X.dY;
import com.facebook.ads.redexgen.X.db;
import com.facebook.ads.redexgen.X.dc;
import com.facebook.ads.redexgen.X.eF;
import com.facebook.ads.redexgen.X.eS;
import com.facebook.ads.redexgen.X.eU;
import com.facebook.ads.redexgen.X.eV;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class E1 extends RelativeLayout implements eV, dQ {
    public static byte[] A0F;
    public static String[] A0G = {"3L6CoO6YtrcW", "MjcsiBOYcGfrGyZBxeZgAjKXsDYhFJK", "NbVxNqWnj3", "Ob7MM92eIAC3XgmL", "XSQst8sM3v9Waw60ED5t21eOsn1IQUtw", "wvdS5a619fbySZdqvbmzcB7w", "WLvo7626w9dzVwCTBg7InBeeg1a7HKE3", "kYDrs41aRZaYTR0SA8npQuCfjZz7Tio6"};
    public static final DW A0H;
    public static final DQ A0I;
    public static final DO A0J;
    public static final DJ A0K;
    public static final DI A0L;
    public static final DF A0M;
    public static final DD A0N;
    public static final DC A0O;
    public float A00;
    public int A01;
    public Ua A02;
    public dY A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public final Handler A08;
    public final Handler A09;
    public final View.OnTouchListener A0A;
    public final dL A0B;
    public final Te<Tf, Td> A0C;
    public final List<dc> A0D;
    public final eS A0E;

    public static String A0G(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0G;
            if (strArr[5].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[6] = "HxnswxUpcuHv1wuLD4berTHtADZcXTin";
            strArr2[4] = "I3xDTi7RY5fAtwEllKfD6KKH3DCBcY9z";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 57);
            i4++;
        }
    }

    public static void A0J() {
        A0F = new byte[]{93, -80, -94, -96, 93, -79, -84, -79, -98, -87, 93, -76, -98, -79, -96, -91, 93, -79, -90, -86, -94, 125, -81, -84, -84, -97, -88, -82, -90, -77, 90, -101, -82, 90};
    }

    static {
        A0J();
        A0J = new DO();
        A0H = new DW();
        A0K = new DJ();
        A0L = new DI();
        A0I = new DQ();
        A0M = new DF();
        A0O = new DC();
        A0N = new DD();
    }

    public E1(dL dLVar) {
        super(dLVar);
        this.A0D = new ArrayList();
        this.A08 = new Handler();
        this.A09 = new Handler();
        this.A0C = new Te<>();
        this.A06 = true;
        this.A01 = 200;
        this.A00 = 1.0f;
        this.A0A = new dP(this);
        this.A0B = dLVar;
        if (A0W(dLVar)) {
            this.A0E = new CM(dLVar);
        } else {
            this.A0E = new CJ(dLVar);
        }
        A0H();
    }

    public E1(dL dLVar, AttributeSet attributeSet) {
        super(dLVar, attributeSet);
        this.A0D = new ArrayList();
        this.A08 = new Handler();
        this.A09 = new Handler();
        this.A0C = new Te<>();
        this.A06 = true;
        this.A01 = 200;
        this.A00 = 1.0f;
        this.A0A = new dP(this);
        this.A0B = dLVar;
        if (A0W(dLVar)) {
            this.A0E = new CM(dLVar, attributeSet);
        } else {
            this.A0E = new CJ(dLVar, attributeSet);
        }
        A0H();
    }

    public E1(dL dLVar, AttributeSet attributeSet, int i) {
        super(dLVar, attributeSet, i);
        this.A0D = new ArrayList();
        this.A08 = new Handler();
        this.A09 = new Handler();
        this.A0C = new Te<>();
        this.A06 = true;
        this.A01 = 200;
        this.A00 = 1.0f;
        this.A0A = new dP(this);
        this.A0B = dLVar;
        if (A0W(dLVar)) {
            this.A0E = new CM(dLVar, attributeSet, i);
        } else {
            this.A0E = new CJ(dLVar, attributeSet, i);
        }
        A0H();
    }

    private float A06(eS eSVar) {
        int videoHeight = eSVar.getVideoHeight();
        if (videoHeight == 0) {
            return 1.0f;
        }
        int height = eSVar.getVideoWidth();
        return height / videoHeight;
    }

    public static /* synthetic */ DJ A0E() {
        DJ dj = A0K;
        if (A0G[7].charAt(27) == '4') {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[5] = "Ykw7x5qbt5Y8x48JghoZKWeO";
        strArr[0] = "cKnPTPxPmv7r";
        return dj;
    }

    private void A0H() {
        this.A07 = U7.A0t(this.A0B);
        this.A0B.A0F().A3V();
        this.A0E.setRequestedVolume(1.0f);
        this.A0E.setVideoStateChangeListener(this);
        this.A03 = new dY(this.A0B, this.A0E);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        XP.A0I(this.A03);
        addView(this.A03, layoutParams);
        setOnTouchListener(this.A0A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0I() {
        this.A08.postDelayed(new EF(this), this.A01);
    }

    private final void A0K() {
        for (dc dcVar : this.A0D) {
            boolean z = dcVar instanceof AbstractC0319Da;
            String[] strArr = A0G;
            if (strArr[6].charAt(13) != strArr[4].charAt(13)) {
                throw new RuntimeException();
            }
            A0G[3] = "f6iKlyOeYddBSkQQnaXOCc7KzH8j";
            if (z) {
                A0R((AbstractC0319Da) dcVar);
            }
            dcVar.AAm(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0L(int i) {
        if (U7.A10(this.A0B)) {
            Toast.makeText(this.A0B, A0G(21, 13, 1) + (i / 1000.0f) + A0G(0, 21, 4), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0M(UZ uz) {
        if (this.A02 == null) {
            return;
        }
        this.A02.A04(uz, null);
    }

    private void A0Q(dc dcVar) {
        if (dcVar instanceof AbstractC0319Da) {
            A0S((AbstractC0319Da) dcVar);
        }
        dcVar.AJk(this);
    }

    private void A0R(AbstractC0319Da abstractC0319Da) {
        if (abstractC0319Da.getParent() == null) {
            if (abstractC0319Da instanceof C00642p) {
                this.A03.A02(abstractC0319Da);
            } else {
                addView(abstractC0319Da);
            }
        }
    }

    private void A0S(AbstractC0319Da abstractC0319Da) {
        if (abstractC0319Da instanceof C00642p) {
            this.A03.A03(abstractC0319Da);
        } else {
            XP.A0H(abstractC0319Da);
        }
    }

    public static boolean A0T(float f) {
        return f <= 0.7f;
    }

    public static boolean A0U(float f) {
        return f == 1.0f;
    }

    public static boolean A0V(float f) {
        return f >= 1.2f;
    }

    private boolean A0W(dL dLVar) {
        return U7.A2t(dLVar, eF.A03());
    }

    public final void A0Z() {
        this.A0E.setVideoStateChangeListener(null);
        this.A0E.destroy();
    }

    public final void A0a() {
        if (A0q()) {
            return;
        }
        this.A0E.A9V();
    }

    public final void A0b() {
        Iterator<dc> it = this.A0D.iterator();
        while (it.hasNext()) {
            A0Q(it.next());
        }
        this.A0D.clear();
    }

    public final void A0c(int i) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A03.getLayoutParams();
        layoutParams.removeRule(13);
        layoutParams.removeRule(10);
        layoutParams.removeRule(9);
        if (this.A00 == 1.0f) {
            this.A00 = A06(this.A0E);
        }
        if (i == 1) {
            layoutParams.addRule(10);
        } else if (A0V(this.A00)) {
            layoutParams.addRule(13);
        } else {
            layoutParams.addRule(9);
        }
        dY dYVar = this.A03;
        if (A0G[3].length() == 1) {
            throw new RuntimeException();
        }
        A0G[7] = "Fk13SNDKaQVX0dV87s1e6TAwbDOb9nQX";
        dYVar.setLayoutParams(layoutParams);
    }

    public final void A0d(int i) {
        this.A08.removeCallbacksAndMessages(null);
        this.A0E.seekTo(i);
    }

    public final void A0e(int i) {
        this.A0E.AJU(i);
    }

    public final void A0f(AnimatorSet animatorSet, boolean z) {
        this.A03.A01(animatorSet, z);
    }

    public final void A0g(dT dTVar) {
        E8 e8 = new E8(this);
        if (this.A07) {
            XJ.A00(e8);
        } else {
            this.A09.post(e8);
        }
        this.A0E.AJH(dTVar.A03());
    }

    public final void A0h(db dbVar, int i) {
        if (this.A04 && this.A0E.getState() == eU.A06) {
            this.A04 = false;
        }
        this.A0E.AJM(dbVar, i);
        if (A0G[7].charAt(27) == '4') {
            throw new RuntimeException();
        }
        A0G[3] = "hMpnI8E";
    }

    public final void A0i(dc dcVar) {
        this.A0D.add(dcVar);
    }

    public final void A0j(dc dcVar) {
        this.A0D.remove(dcVar);
        A0Q(dcVar);
    }

    public final void A0k(boolean z) {
        A0l(z, 0);
    }

    public final void A0l(boolean z, int i) {
        if (A0q()) {
            return;
        }
        this.A0E.AG7(z, i);
    }

    public final void A0m(boolean z, boolean z2, int i) {
        this.A06 = z2;
        A0l(z, i);
    }

    public final boolean A0n() {
        return this.A0E.A9i();
    }

    public final boolean A0o() {
        return this.A0E.A9j();
    }

    public final boolean A0p() {
        return getVolume() == 0.0f;
    }

    public final boolean A0q() {
        return getState() == eU.A05;
    }

    public final boolean A0r() {
        return A0q() && this.A0E.AAT();
    }

    public final boolean A0s() {
        return getState() == eU.A0A;
    }

    public final boolean A0t() {
        return this.A07;
    }

    public final boolean AAH() {
        return A0W(this.A0B);
    }

    public final boolean AAM() {
        return this.A05;
    }

    public final void ADK(final long j, final long j2, final long j3, final float f) {
        if (!U7.A1v(this.A0B)) {
            return;
        }
        this.A0C.A02(new DZ(j, j2, j3, f) { // from class: com.facebook.ads.redexgen.X.3Z
        });
    }

    public final void AE9() {
        A0l(true, 4);
    }

    public final void AEA() {
        A0h(db.A04, 6);
    }

    public final void AF9(int i, int i2) {
        EB eb = new EB(this, i, i2);
        if (this.A07) {
            XJ.A00(eb);
        } else {
            this.A09.post(eb);
        }
        A0I();
        if (A0G[3].length() == 1) {
            throw new RuntimeException();
        }
        A0G[7] = "9p5A7Zams3NJ3CBp1FBA5yfXzv5AdeGa";
    }

    public final void AFt(eU eUVar) {
        int currentPositionInMillis = getCurrentPositionInMillis();
        int currentPositionMS = getDuration();
        ED ed = new ED(this, eUVar, currentPositionInMillis, currentPositionMS);
        if (this.A07) {
            XJ.A00(ed);
        } else {
            this.A09.post(ed);
        }
    }

    public int getCurrentPositionInMillis() {
        return this.A0E.getCurrentPosition();
    }

    public int getDuration() {
        return this.A0E.getDuration();
    }

    public Te<Tf, Td> getEventBus() {
        return this.A0C;
    }

    public long getInitialBufferTime() {
        return this.A0E.getInitialBufferTime();
    }

    public List<dc> getPlugins() {
        return this.A0D;
    }

    public eU getState() {
        return this.A0E.getState();
    }

    public Handler getStateHandler() {
        return this.A09;
    }

    public TextureView getTextureView() {
        return (TextureView) this.A0E;
    }

    public int getVideoHeight() {
        return this.A0E.getVideoHeight();
    }

    public View getVideoImplView() {
        return this.A0E.getView();
    }

    public int getVideoProgressReportIntervalMs() {
        return this.A01;
    }

    public db getVideoStartReason() {
        return this.A0E.getStartReason();
    }

    public View getVideoView() {
        return this.A03;
    }

    public int getVideoWidth() {
        return this.A0E.getVideoWidth();
    }

    public float getVolume() {
        return this.A0E.getVolume();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        this.A0C.A02(A0N);
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.A0C.A02(A0O);
        super.onDetachedFromWindow();
    }

    public void setControlsAnchorView(View view) {
        if (this.A0E != null) {
            this.A0E.setControlsAnchorView(view);
        }
    }

    public void setFunnelLoggingHandler(Ua ua) {
        this.A02 = ua;
    }

    public void setIsFullScreen(boolean z) {
        this.A05 = z;
        this.A0E.setFullScreen(z);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
    }

    public void setRoundedCornerVideoView(float f) {
        this.A03.setRoundedCornersVideoStyle(f);
    }

    public void setVideoMPD(String str) {
        this.A0E.setVideoMPD(str);
    }

    public void setVideoProgressReportIntervalMs(int i) {
        this.A01 = i;
    }

    public void setVideoURI(Uri uri) {
        if (uri == null) {
            A0b();
        } else {
            A0K();
            if (A0G[2].length() != 10) {
                throw new RuntimeException();
            }
            A0G[2] = "2vtziZXFfU";
            this.A0E.setup(uri);
        }
        this.A04 = false;
    }

    public void setVideoURI(String str) {
        this.A0B.A0F().A3c(str);
        setVideoURI(str != null ? WQ.A00(str) : null);
    }

    public void setVolume(float f) {
        if (f == 1.0f) {
            A0M(UZ.A0n);
            this.A0B.A0F().A3g();
        } else {
            A0M(UZ.A0m);
            this.A0B.A0F().A3f();
        }
        this.A0E.setRequestedVolume(f);
        getEventBus().A02(A0M);
    }
}
