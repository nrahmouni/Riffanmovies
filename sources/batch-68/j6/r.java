package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: OneDimensionalCodeWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class r implements w5.l {
    public static final Pattern a = Pattern.compile("[0-9]+");

    public static int b(boolean[] zArr, int i, int[] iArr, boolean z) {
        int i3 = 0;
        for (int i4 : iArr) {
            int i5 = 0;
            while (i5 < i4) {
                zArr[i] = z;
                i5++;
                i++;
            }
            i3 += i4;
            z = !z;
        }
        return i3;
    }

    public static a6.b g(boolean[] zArr, int i, int i3, int i4) {
        int length = zArr.length;
        int i5 = i4 + length;
        int iMax = Math.max(i, i5);
        int iMax2 = Math.max(1, i3);
        int i6 = iMax / i5;
        int i7 = (iMax - (length * i6)) / 2;
        a6.b bVar = new a6.b(iMax, iMax2);
        int i8 = 0;
        while (i8 < length) {
            if (zArr[i8]) {
                bVar.m(i7, 0, i6, iMax2);
            }
            i8++;
            i7 += i6;
        }
        return bVar;
    }

    public abstract boolean[] d(String str);

    public int e() {
        return 10;
    }

    public abstract Collection<BarcodeFormat> f();

    public static void c(String str) {
        if (!a.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    public a6.b a(String str, BarcodeFormat barcodeFormat, int i, int i3, Map<EncodeHintType, ?> map) {
        if (!str.isEmpty()) {
            if (i >= 0 && i3 >= 0) {
                Collection<BarcodeFormat> collectionF = f();
                if (collectionF != null && !collectionF.contains(barcodeFormat)) {
                    throw new IllegalArgumentException("Can only encode " + collectionF + ", but got " + barcodeFormat);
                }
                int iE = e();
                if (map != null) {
                    EncodeHintType encodeHintType = EncodeHintType.MARGIN;
                    if (map.containsKey(encodeHintType)) {
                        iE = Integer.parseInt(map.get(encodeHintType).toString());
                    }
                }
                return g(d(str), i, i3, iE);
            }
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i + 'x' + i3);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
