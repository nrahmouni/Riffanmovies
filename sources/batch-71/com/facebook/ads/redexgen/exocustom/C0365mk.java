package com.facebook.ads.redexgen.exocustom;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.facebook.ads.redexgen.X.At;
import com.facebook.ads.redexgen.X.Aw;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0365mk implements Aw {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{13, 27, 29, 11, 12, 27, 83, 14, 18, 31, 7, 28, 31, 29, 21, 10, 21, 24, 25, 19, 83, 29, 10, 31};
    }

    public C0365mk() {
    }

    public /* synthetic */ C0365mk(At at) {
        this();
    }

    public final int A7H() {
        return MediaCodecList.getCodecCount();
    }

    public final MediaCodecInfo A7I(int i) {
        return MediaCodecList.getCodecInfoAt(i);
    }

    public final boolean AAI(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return false;
    }

    public final boolean AAJ(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return A00(0, 15, 117).equals(str) && A00(15, 9, 119).equals(str2);
    }

    public final boolean AIK() {
        return false;
    }
}
