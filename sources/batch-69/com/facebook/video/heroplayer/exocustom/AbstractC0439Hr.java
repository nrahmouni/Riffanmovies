package com.facebook.video.heroplayer.exocustom;

import android.content.res.Configuration;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.Hs;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.Wf;
import com.facebook.ads.redexgen.X.Wh;
import com.facebook.ads.redexgen.X.Wl;
import com.facebook.ads.redexgen.X.XH;
import com.facebook.ads.redexgen.X.Xn;
import com.facebook.ads.redexgen.X.YY;
import com.facebook.ads.redexgen.X.cR;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.eW;
import com.facebook.ads.redexgen.X.eX;
import com.facebook.ads.redexgen.X.hy;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0439Hr extends RelativeLayout implements Wf {
    public static byte[] A0E;
    public static String[] A0F = {"uUMDphsbcltlMAasrXzhzXIIsD27sBrh", "kD4ASPr1mkkPPQg7686pKphnCznMXNdE", "3u4w9tHTXiQc09zCQQwrpogVyGpuea0B", "uLxjLzdSNqmjg5WlrsUTBNxe2IHJHDsH", "sowIyJkgs7pChNHWV216bYY5IvqkL5", "woZqrf3JBfr8DagdWcXdOyEt75sBOiDm", "mZPGIv6MosabarlDevuwzM4J02qRjqBR", "rZe00TaCIEKWr55DYJNI366SEGcMY1oV"};
    public static final int A0G;
    public String A00;
    public boolean A01;
    public final int A02;
    public final eW A03;
    public final boolean A04;
    public final boolean A05;
    public final hy A06;
    public final dL A07;
    public final US A08;
    public final Wh A09;
    public final XH A0A;
    public final Xn A0B;
    public final YY A0C;
    public final eX A0D;

    public static String A16(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A17() {
        A0E = new byte[]{95, 16, 25, 95, 5, 32, 100};
        if (A0F[4].length() == 22) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[2] = "lGg0879wdsNhw7V1Qtd20OQ8gEXobd5O";
        strArr[0] = "a2lydBkKvgM6UKG9QoQR6B5cBx9Kev1F";
    }

    public abstract ME A1A(String str);

    public abstract void A1D();

    public abstract void A1E();

    public abstract void A1G(boolean z);

    public abstract void A1H(boolean z);

    public abstract boolean A1I();

    public abstract boolean A1J();

    public abstract boolean A1K();

    public abstract cR getFullScreenAdStyle();

    static {
        A17();
        A0G = (int) (Wl.A02 * 80.0f);
    }

    public AbstractC0439Hr(dL dLVar, YY yy, US us, hy hyVar, int i, boolean z, boolean z2, Xn xn, int i2) {
        super(dLVar);
        this.A0A = new XH();
        this.A01 = false;
        this.A00 = A16(0, 0, 48);
        this.A03 = new Hs(this);
        this.A02 = i;
        this.A07 = dLVar;
        this.A05 = z;
        this.A04 = z2;
        this.A0B = xn;
        this.A0C = yy;
        this.A06 = hyVar;
        this.A08 = us;
        this.A0D = new eX(this, 1, new WeakReference(this.A03), dLVar);
        this.A0D.A0W(hyVar.A0i());
        this.A0D.A0X(hyVar.A0j());
        this.A09 = Wh.A00(this.A07, this.A06, this);
        if (this.A06.A1U()) {
            this.A00 = A15(this.A02, i2);
        }
    }

    public static String A15(int i, int i2) {
        return A16(4, 3, 9) + (i + 1) + A16(0, 4, 50) + i2;
    }

    public void A1B() {
        this.A09.A03();
    }

    public final void A1C() {
        if (!this.A01) {
            this.A0D.A0U();
            this.A01 = true;
        }
    }

    public void A1F(boolean z) {
    }

    public hy getAdDataBundle() {
        return this.A06;
    }

    public eX getAdViewabilityChecker() {
        return this.A0D;
    }

    public XH getTouchDataRecorder() {
        return this.A0A;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
