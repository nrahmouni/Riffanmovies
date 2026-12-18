package com.facebook.video.heroplayer.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.MH;
import com.facebook.ads.redexgen.X.MO;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.WN;
import com.facebook.ads.redexgen.X.WQ;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.im;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7N, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C7N extends im {
    public static byte[] A02;
    public static final String A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{93, 122, 114, 119, 126, 127, 59, 111, 116, 59, 116, 107, 126, 117, 59, 119, 114, 117, 112, 59, 110, 105, 119, 33, 59, 67, 70, 65, 68};
    }

    static {
        A01();
        A03 = C7N.class.getSimpleName();
    }

    public C7N(dL dLVar, US us, String str, Uri uri, Map<String, String> mExtraData, MO mo, boolean z) {
        super(dLVar, us, str, mo, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    public final ME A0H() {
        ME meA0M = ME.A09;
        if (((im) this).A03) {
            meA0M = A0M();
        }
        A0J(this.A01, meA0M);
        return meA0M;
    }

    public final ME A0M() {
        ME me = ME.A09;
        try {
            WN.A0D(new WN(), ((MH) this).A01, WQ.A00(this.A00.getQueryParameter(A00(25, 4, 67))), ((MH) this).A03);
            return me;
        } catch (Exception unused) {
            String str = A00(0, 25, 119) + this.A00.toString();
            return ME.A04;
        }
    }
}
