package com.facebook.video.heroplayer.exocustom;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.ads.redexgen.X.ME;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.WQ;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.im;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7P, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C7P extends im {
    public static byte[] A03;
    public Map<String, String> A00;
    public boolean A01;
    public final Uri A02;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{88, 93, 90, 95, 59, 60, 39, 58, 45, 23, 61, 58, 36, 23, 63, 45, 42, 23, 46, 41, 36, 36, 42, 41, 43, 35};
    }

    public C7P(dL dLVar, US us, String str, Uri uri, Map<String, String> mExtraData) {
        super(dLVar, us, str, null, true, true);
        this.A02 = uri;
        this.A00 = mExtraData;
    }

    public C7P(dL dLVar, US us, String str, Uri uri, Map<String, String> mExtraData, boolean z) {
        this(dLVar, us, str, uri, mExtraData);
        this.A01 = z;
    }

    public final ME A0H() {
        A0J(this.A00, null);
        return ME.A09;
    }

    public final Uri A0M() {
        String queryParameter = this.A02.getQueryParameter(A00(4, 22, 5));
        if (this.A01 && !TextUtils.isEmpty(queryParameter)) {
            return WQ.A00(queryParameter);
        }
        Uri uri = this.A02;
        String url = A00(0, 4, 121);
        return WQ.A00(uri.getQueryParameter(url));
    }
}
