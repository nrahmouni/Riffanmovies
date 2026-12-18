package com.facebook.ads.redexgen.exocustom;

import android.net.Uri;
import android.view.Surface;
import com.facebook.ads.redexgen.X.27;
import com.facebook.ads.redexgen.X.4a;
import com.facebook.ads.redexgen.X.4w;
import com.facebook.ads.redexgen.X.5z;
import com.facebook.ads.redexgen.X.6S;
import com.facebook.ads.redexgen.X.92;
import com.facebook.ads.redexgen.X.99;
import com.facebook.ads.redexgen.X.9V;
import com.facebook.ads.redexgen.X.9Y;
import com.facebook.ads.redexgen.X.CL;
import com.facebook.ads.redexgen.X.CR;
import com.facebook.ads.redexgen.X.EA;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.od;
import com.facebook.ads.redexgen.X.or;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class eF {
    public static byte[] A02;
    public final 9V A00;
    public final C0336lf A01 = new C0336lf();

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-64, -54, -66, -64, 1, -1, 19, 17, 3, -64, -66, -40, -66, -64, -74, -64, -76, -74, 6, -7, 2, -8, -7, 6, -7, 6, -35, 2, -8, -7, 12, -74, -76, -50, -76, -74, -54, 37, -9, -6, 9, 16, -73, 2, -6, 8, 8, -10, -4, -6, -73, -75, -49, -75, -73, -75, 92, -82, -77, -86, -97, 92, 90, 116, 90, 92};
    }

    public eF(dL dLVar) {
        EA trackSelectionFactory = new m5(this.A01);
        92 r3 = new 92(trackSelectionFactory);
        6S loadControl = new nV();
        this.A00 = 5z.A00(new nS(dLVar), r3, loadControl, this.A01);
    }

    public static String A01(od odVar) {
        boolean z = odVar instanceof 9Y;
        String strA00 = A00(36, 2, 118);
        String strA01 = A00(0, 14, 108);
        if (z) {
            9Y r6 = (9Y) odVar;
            return A00(55, 11, 8) + r6.A03 + A00(14, 22, 98) + r6.A02 + strA01 + r6.getCause() + strA00;
        }
        return A00(41, 14, 99) + odVar.getMessage() + strA01 + odVar.getCause() + strA00;
    }

    public static boolean A03() {
        return true;
    }

    public final int A04() {
        return this.A00.A0I();
    }

    public final int A05() {
        return this.A00.A00();
    }

    public final long A06() {
        return this.A00.A7W();
    }

    public final long A07() {
        return this.A00.A7k();
    }

    public final eD A08() {
        or vf = this.A00.A0K();
        if (vf == null) {
            return null;
        }
        return new eD(vf.A0L, vf.A0A);
    }

    public final void A09() {
        this.A00.A0L();
    }

    public final void A0A() {
        this.A00.A02();
    }

    public final void A0B() {
        this.A00.A01();
    }

    public final void A0C(float f) {
        this.A00.A0M(f);
    }

    public final void A0D(long j) {
        this.A00.A04(j);
    }

    public final void A0E(Surface surface) {
        this.A00.A0N(surface);
    }

    public final void A0F(C0139cu c0139cu, Uri uri) {
        if (U7.A2r(c0139cu, A03())) {
            eJ cacheManager = eJ.A06(c0139cu);
            4w cachedDataSourceFactory = cacheManager.A0H(c0139cu);
            this.A00.A0Q(new 99(cachedDataSourceFactory).A04(uri));
            return;
        }
        CL mediaSource = new 99(new C0391nk(c0139cu, 4a.A0j(c0139cu, A00(38, 3, 100)), this.A01)).A04(uri);
        this.A00.A0Q(mediaSource);
    }

    public final void A0G(eC eCVar) {
        this.A00.A0O(new CR(this, eCVar));
    }

    public final void A0H(eE eEVar) {
        this.A00.A0P(new 27(this, eEVar));
    }

    public final void A0I(boolean z) {
        this.A00.A0S(z);
    }

    public final boolean A0J() {
        return this.A00.A0T();
    }

    public final boolean A0K() {
        return this.A00.A0J() != null;
    }
}
