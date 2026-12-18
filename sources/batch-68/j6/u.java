package j6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: UPCEANExtension2Support.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class u {
    public final int[] a = new int[4];
    public final StringBuilder b = new StringBuilder();

    public final int a(a6.a aVar, int[] iArr, StringBuilder sb) throws NotFoundException {
        int[] iArr2 = this.a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iL = aVar.l();
        int iK = iArr[1];
        int i = 0;
        for (int i3 = 0; i3 < 2 && iK < iL; i3++) {
            int i4 = x.i(aVar, iArr2, iK, x.h);
            sb.append((char) ((i4 % 10) + 48));
            for (int i5 : iArr2) {
                iK += i5;
            }
            if (i4 >= 10) {
                i |= 1 << (1 - i3);
            }
            if (i3 != 1) {
                iK = aVar.k(aVar.j(iK));
            }
        }
        if (sb.length() != 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        if (Integer.parseInt(sb.toString()) % 4 == i) {
            return iK;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public w5.i b(int i, a6.a aVar, int[] iArr) throws NotFoundException {
        StringBuilder sb = this.b;
        sb.setLength(0);
        int iA = a(aVar, iArr, sb);
        String string = sb.toString();
        Map<ResultMetadataType, Object> mapC = c(string);
        float f = i;
        w5.i iVar = new w5.i(string, null, new w5.j[]{new w5.j((iArr[0] + iArr[1]) / 2.0f, f), new w5.j(iA, f)}, BarcodeFormat.UPC_EAN_EXTENSION);
        if (mapC != null) {
            iVar.g(mapC);
        }
        return iVar;
    }

    public static Map<ResultMetadataType, Object> c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(ResultMetadataType.class);
        enumMap.put(ResultMetadataType.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }
}
