package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: EAN13Writer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class i extends y {
    @Override // j6.r
    public Collection<BarcodeFormat> f() {
        return Collections.singleton(BarcodeFormat.EAN_13);
    }

    @Override // j6.r
    public boolean[] d(String str) {
        int length = str.length();
        if (length != 12) {
            if (length == 13) {
                try {
                    if (!x.h(str)) {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            } else {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
            }
        } else {
            try {
                str = str + x.q(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        }
        r.c(str);
        int i = h.f40j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iB = r.b(zArr, 0, x.d, true) + 0;
        for (int i3 = 1; i3 <= 6; i3++) {
            int iDigit = Character.digit(str.charAt(i3), 10);
            if (((i >> (6 - i3)) & 1) == 1) {
                iDigit += 10;
            }
            iB += r.b(zArr, iB, x.h[iDigit], false);
        }
        int iB2 = iB + r.b(zArr, iB, x.e, false);
        for (int i4 = 7; i4 <= 12; i4++) {
            iB2 += r.b(zArr, iB2, x.g[Character.digit(str.charAt(i4), 10)], true);
        }
        r.b(zArr, iB2, x.d, true);
        return zArr;
    }
}
