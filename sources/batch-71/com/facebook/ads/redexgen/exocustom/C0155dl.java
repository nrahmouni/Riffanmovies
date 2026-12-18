package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.Kv;
import com.facebook.ads.redexgen.X.LA;
import com.facebook.ads.redexgen.X.SH;
import com.facebook.ads.redexgen.X.SI;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0155dl implements LA {
    public static byte[] A01;
    public static String[] A02 = {"DkadTd3hzRbbbOHMxE7l2HcIgF77c2Wg", "0ZuZJmAU8cZIcQf3szyGmXM5AilOTJtQ", "s7OtZpyonCiYFMYFU1WCjmQvHXym6FPj", "3vySfQzjuhiXchKud6RTPthf0ulaYdWV", "CDvhYqwZm7dYJUP65EPDHmFcAmisUun7", "F", "FueLju8lXT0mR7zmJE5", "4fFvsSsvSh6WJapTHyxRGbQ9SIVR6447"};
    public final /* synthetic */ C0139cu A00;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 23);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {-89, -85, -97, -91, -93};
        String[] strArr = A02;
        if (strArr[4].charAt(11) == strArr[0].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A02;
        strArr2[4] = "8YVOAkqjlCZIfPO923uAjm7vB9HJVDjx";
        strArr2[0] = "zjuPMStvlm1D7VGZIKzQB2odE0473uv0";
        A01 = bArr;
    }

    static {
        A01();
    }

    public C0155dl(C0139cu c0139cu) {
        this.A00 = c0139cu;
    }

    public final void AAq(Throwable th) {
        this.A00.A08().AAy(A00(0, 5, 39), Sv.A1e, new Sw(th));
    }

    public final void AB4(Throwable th) {
        this.A00.A08().AAy(A00(0, 5, 39), Sv.A1g, new Sw(th));
    }

    public final void AGk(String str, int i, String str2, Long l, Long l2, Kv kv) {
        SI.A05(this.A00, kv.A06, kv.A08, kv.A09, kv.A07, kv.A03, i, str2, l, l2, null);
    }

    public final void AGl(String str, boolean z, Kv kv) {
        SI.A04(this.A00, new SH(kv.A06, kv.A08, kv.A07, kv.A03, str), z);
    }
}
