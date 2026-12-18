package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: UPCEANExtension5Support.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class v {
    public static final int[] c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};
    public final int[] a = new int[4];
    public final StringBuilder b = new StringBuilder();

    public static int c(int i) throws NotFoundException {
        for (int i3 = 0; i3 < 10; i3++) {
            if (i == c[i3]) {
                return i3;
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static String e(String str) {
        byte b = 0;
        char cCharAt = str.charAt(0);
        String str2 = "";
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt == '5') {
            str2 = "$";
        } else if (cCharAt == '9') {
            switch (str.hashCode()) {
                case 54118329:
                    if (!str.equals("90000")) {
                        b = -1;
                    }
                    break;
                case 54395376:
                    b = !str.equals("99990") ? (byte) -1 : (byte) 1;
                    break;
                case 54395377:
                    b = !str.equals("99991") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    return null;
                case 1:
                    return "Used";
                case 2:
                    return "0.00";
            }
        }
        int i = Integer.parseInt(str.substring(1));
        String strValueOf = String.valueOf(i / 100);
        int i3 = i % 100;
        return str2 + strValueOf + '.' + (i3 < 10 ? "0".concat(String.valueOf(i3)) : String.valueOf(i3));
    }

    public final int a(a6.a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int iK = iArr[1];
        int i = 0;
        for (int i3 = 0; i3 < 5 && iK < iL; i3++) {
            int i4 = x.i(aVar, iArr2, iK, x.h);
            sb.append((char) ((i4 % 10) + 48));
            for (int i5 : iArr2) {
                iK += i5;
            }
            if (i4 >= 10) {
                i |= 1 << (4 - i3);
            }
            if (i3 != 4) {
                iK = aVar.k(aVar.j(iK));
            }
        }
        if (sb.length() != 5) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (d(sb.toString()) == c(i)) {
            return iK;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public w5.i b(int i, a6.a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        String string = sb.toString();
        Map<ResultMetadataType, Object> mapF = f(string);
        float f = i;
        w5.i iVar = new w5.i(string, null, new w5.j[]{new w5.j((iArr[0] + iArr[1]) / 2.0f, f), new w5.j(iA, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapF != null) {
            iVar.g(mapF);
        }
        return iVar;
    }

    public static int d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i = length - 2; i >= 0; i -= 2) {
            iCharAt += charSequence.charAt(i) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i3 = length - 1; i3 >= 0; i3 -= 2) {
            iCharAt2 += charSequence.charAt(i3) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    public static Map<ResultMetadataType, Object> f(String str) {
        String strE;
        if (str.length() != 5 || (strE = e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put(ResultMetadataType.SUGGESTED_PRICE, strE);
        return enumMap;
    }
}
