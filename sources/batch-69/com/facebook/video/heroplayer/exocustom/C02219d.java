package com.facebook.video.heroplayer.exocustom;

import android.net.Uri;
import com.facebook.ads.redexgen.X.nb;
import com.facebook.ads.redexgen.X.nl;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C02219d implements nl {
    public static byte[] A00;
    public static final InterfaceC01234w A01;
    public static final C02219d A02;

    public static /* synthetic */ C02219d A00() {
        return new C02219d();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 126);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{23, 43, 38, 36, 34, 47, 40, 43, 35, 34, 53, 3, 38, 51, 38, 20, 40, 50, 53, 36, 34, 103, 36, 38, 41, 41, 40, 51, 103, 37, 34, 103, 40, 55, 34, 41, 34, 35};
    }

    public final /* synthetic */ Map A8l() {
        return AbstractC01224v.A00(this);
    }

    static {
        A02();
        A02 = new C02219d();
        A01 = new nb();
    }

    public final void A3v(C5H c5h) {
    }

    public final Uri A9H() {
        return null;
    }

    public final long AFy(AnonymousClass56 anonymousClass56) throws IOException {
        throw new IOException(A01(0, 38, 57));
    }

    public final void close() {
    }

    @Override // com.facebook.video.heroplayer.exocustom.AnonymousClass20
    public final int read(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException();
    }
}
