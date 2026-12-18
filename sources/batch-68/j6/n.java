package j6;

import com.google.zxing.BarcodeFormat;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: ITFWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class n extends r {
    public static final int[] b = {1, 1, 1, 1};
    public static final int[] c = {3, 1, 1};
    public static final int[][] d = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // j6.r
    public Collection<BarcodeFormat> f() {
        return Collections.singleton(BarcodeFormat.ITF);
    }

    @Override // j6.r
    public boolean[] d(String str) {
        int length = str.length();
        if (length % 2 == 0) {
            if (length <= 80) {
                r.c(str);
                boolean[] zArr = new boolean[(length * 9) + 9];
                int iB = r.b(zArr, 0, b, true);
                for (int i = 0; i < length; i += 2) {
                    int iDigit = Character.digit(str.charAt(i), 10);
                    int iDigit2 = Character.digit(str.charAt(i + 1), 10);
                    int[] iArr = new int[10];
                    for (int i3 = 0; i3 < 5; i3++) {
                        int i4 = i3 * 2;
                        int[][] iArr2 = d;
                        iArr[i4] = iArr2[iDigit][i3];
                        iArr[i4 + 1] = iArr2[iDigit2][i3];
                    }
                    iB += r.b(zArr, iB, iArr, true);
                }
                r.b(zArr, iB, c, true);
                return zArr;
            }
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        throw new IllegalArgumentException("The length of the input should be even");
    }
}
