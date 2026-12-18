package com.facebook.video.heroplayer.exocustom;

import android.net.Uri;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.oL;
import com.facebook.ads.redexgen.X.oN;
import com.facebook.ads.redexgen.X.oi;
import com.facebook.ads.redexgen.X.ok;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.97, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass97 extends Timeline {
    public static byte[] A0D;
    public static final oi A0E;
    public static final Object A0F;
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final long A06;
    public final ok A07;
    public final oi A08;
    public final Object A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0D, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A0D = new byte[]{-79, -57, -52, -59, -54, -61, -82, -61, -48, -57, -51, -62, -78, -57, -53, -61, -54, -57, -52, -61};
    }

    static {
        A01();
        A0F = new Object();
        A0E = new C2I().A03(A00(0, 20, 44)).A00(Uri.EMPTY).A05();
    }

    public AnonymousClass97(long j, long j2, long j3, long j4, long j5, long j6, long j7, boolean z, boolean z2, boolean z3, Object obj, oi oiVar, ok okVar) {
        this.A02 = j;
        this.A06 = j2;
        this.A00 = j3;
        this.A01 = j4;
        this.A04 = j5;
        this.A05 = j6;
        this.A03 = j7;
        this.A0B = z;
        this.A0A = z2;
        this.A0C = z3;
        this.A09 = obj;
        this.A08 = (oi) C3M.A01(oiVar);
        this.A07 = okVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnonymousClass97(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, oi oiVar) {
        ok okVar;
        if (z3) {
            okVar = oiVar.A02;
        } else {
            okVar = null;
        }
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, false, obj, oiVar, okVar);
    }

    public AnonymousClass97(long j, boolean z, boolean z2, boolean z3, Object obj, oi oiVar) {
        this(j, j, 0L, 0L, z, z2, z3, obj, oiVar);
    }

    public final int A06() {
        return 1;
    }

    public final int A07() {
        return 1;
    }

    public final int A0A(Object obj) {
        return A0F.equals(obj) ? 0 : -1;
    }

    public final oN A0I(int i, oN oNVar, boolean z) {
        C3M.A00(i, 0, 1);
        return oNVar.A0F(null, z ? A0F : null, 0, this.A01, -this.A05);
    }

    public final oL A0L(int i, oL oLVar, long j) {
        C3M.A00(i, 0, 1);
        long j2 = this.A03;
        if (this.A0A && !this.A0C && j != 0) {
            if (this.A04 == -9223372036854775807L) {
                j2 = -9223372036854775807L;
            } else {
                j2 += j;
                if (j2 > this.A04) {
                    j2 = -9223372036854775807L;
                }
            }
        }
        return oLVar.A07(oL.A0K, this.A08, this.A09, this.A02, this.A06, -9223372036854775807L, this.A0B, this.A0A, null, j2, this.A04, 0, 0, this.A05);
    }

    public final Object A0M(int i) {
        C3M.A00(i, 0, 1);
        return A0F;
    }
}
