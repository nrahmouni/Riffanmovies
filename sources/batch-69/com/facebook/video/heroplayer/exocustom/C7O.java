package com.facebook.video.heroplayer.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.MH;
import com.facebook.ads.redexgen.X.MO;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.WN;
import com.facebook.ads.redexgen.X.WQ;
import com.facebook.ads.redexgen.X.XP;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.im;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7O, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C7O extends im {
    public static byte[] A02;
    public static String[] A03 = {"FXNBCWXiStej7hPExkUYAqHU7xYJWQz0", "1k", "9V456DvY4LqOh9I9hdT7Vdo5", "hY2FptqSd7XbZZsJCz2yOGxQcUuE9Eo6", "F2N3RsuOcTrAQaEUExDI4U65CqttWDRl", "hYiRMwjZqKFmNKhRfgQ6FfhFwFErfvFO", "BBwXtDWFWjLC6NycZYUWGAP3M0YJ", ""};
    public static final String A04;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 84);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-100, -73, -65, -62, -69, -70, 118, -54, -59, 118, -59, -58, -69, -60, 118, -62, -65, -60, -63, 118, -53, -56, -62, -112, 118, -45, -48, -43, -46};
        if (A03[3].charAt(0) == 'g') {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[4] = "n2WgzR0RMCkX50JDMRkryQ8YygezODnU";
        strArr[5] = "Oz9myBlwI7NBoyftyrFAavzWMm25M0Ie";
    }

    static {
        A01();
        A04 = C7O.class.getSimpleName();
    }

    public C7O(dL dLVar, US us, String str, Uri uri, Map<String, String> mExtraData, MO mo, boolean z) {
        super(dLVar, us, str, mo, z);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    public final ME A0H() {
        ME meA0M = ME.A09;
        if (((im) this).A03) {
            meA0M = A0M();
        }
        if (!XP.A0e(((MH) this).A01, meA0M, this.A01)) {
            A0J(this.A01, meA0M);
        }
        return meA0M;
    }

    public final ME A0M() {
        if (A0K(this.A00)) {
            ME actionOutcome = ME.A0A;
            return actionOutcome;
        }
        try {
            ME actionOutcome2 = WN.A06(new WN(), ((MH) this).A01, WQ.A00(this.A00.getQueryParameter(A00(25, 4, 19))), ((MH) this).A03, this.A01);
            return actionOutcome2;
        } catch (Exception unused) {
            String str = A00(0, 25, 2) + this.A00.toString();
            ME actionOutcome3 = ME.A04;
            return actionOutcome3;
        }
    }
}
