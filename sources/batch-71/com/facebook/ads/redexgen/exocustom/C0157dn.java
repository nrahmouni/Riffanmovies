package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.SF;
import com.facebook.ads.redexgen.X.SI;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Vt;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0157dn extends Vt {
    public static byte[] A02;
    public final /* synthetic */ C0156dm A00;
    public final /* synthetic */ AtomicBoolean A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 78);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{14, 44, 46, 51, 48, -21, 49, 44, 52, 55, -7, -110, -80, -78, -73, -76, 111, -62, -60, -78, -78, -76, -62, -62, 125};
    }

    public C0157dn(C0156dm c0156dm, AtomicBoolean atomicBoolean) {
        this.A00 = c0156dm;
        this.A01 = atomicBoolean;
    }

    public final void A07() {
        if (this.A00.A00 != null) {
            if (this.A01.get()) {
                SF.A0G(this.A00.A02, UZ.A0H);
                SI.A02(SF.A07(this.A00.A02), this.A00.A01, SI.A00, A00(11, 14, 1), SF.A00(this.A00.A02));
                this.A00.A02.A0U();
                this.A00.A00.ACq();
                return;
            }
            SF.A0G(this.A00.A02, UZ.A0G);
            SI.A02(SF.A07(this.A00.A02), this.A00.A01, SI.A04, A00(0, 11, 125), SF.A00(this.A00.A02));
            this.A00.A02.A0V();
            this.A00.A00.ACh();
        }
    }
}
