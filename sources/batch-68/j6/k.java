package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: EAN8Writer.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class k extends y {
    @Override // j6.r
    public Collection<BarcodeFormat> f() {
        return Collections.singleton(BarcodeFormat.EAN_8);
    }

    @Override // j6.r
    public boolean[] d(String str) {
        int length = str.length();
        if (length != 7) {
            if (length == 8) {
                try {
                    if (!x.h(str)) {
                        throw new IllegalArgumentException("Contents do not pass checksum");
                    }
                } catch (FormatException unused) {
                    throw new IllegalArgumentException("Illegal contents");
                }
            } else {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length)));
            }
        } else {
            try {
                str = str + x.q(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        }
        r.c(str);
        boolean[] zArr = new boolean[67];
        int iB = r.b(zArr, 0, x.d, true) + 0;
        for (int i = 0; i <= 3; i++) {
            iB += r.b(zArr, iB, x.g[Character.digit(str.charAt(i), 10)], false);
        }
        int iB2 = iB + r.b(zArr, iB, x.e, false);
        for (int i3 = 4; i3 <= 7; i3++) {
            iB2 += r.b(zArr, iB2, x.g[Character.digit(str.charAt(i3), 10)], true);
        }
        r.b(zArr, iB2, x.d, true);
        return zArr;
    }
}
