package x5;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import w5.l;

/* JADX INFO: compiled from: AztecWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c implements l {
    public static a6.b b(String str, BarcodeFormat barcodeFormat, int i, int i2, Charset charset, int i3, int i4) {
        if (barcodeFormat == BarcodeFormat.AZTEC) {
            return c(z5.c.d(str.getBytes(charset), i3, i4), i, i2);
        }
        throw new IllegalArgumentException("Can only encode AZTEC, but got ".concat(String.valueOf(barcodeFormat)));
    }

    public a6.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        Charset charsetForName = StandardCharsets.ISO_8859_1;
        int i3 = 33;
        int i4 = 0;
        if (map != null) {
            EncodeHintType encodeHintType = EncodeHintType.CHARACTER_SET;
            if (map.containsKey(encodeHintType)) {
                charsetForName = Charset.forName(map.get(encodeHintType).toString());
            }
            EncodeHintType encodeHintType2 = EncodeHintType.ERROR_CORRECTION;
            i3 = map.containsKey(encodeHintType2) ? Integer.parseInt(map.get(encodeHintType2).toString()) : 33;
            EncodeHintType encodeHintType3 = EncodeHintType.AZTEC_LAYERS;
            if (map.containsKey(encodeHintType3)) {
                i4 = Integer.parseInt(map.get(encodeHintType3).toString());
            }
        }
        return b(str, barcodeFormat, i, i2, charsetForName, i3, i4);
    }

    public static a6.b c(z5.a aVar, int i, int i2) {
        a6.b bVarA = aVar.a();
        if (bVarA != null) {
            int iJ = bVarA.j();
            int iG = bVarA.g();
            int iMax = Math.max(i, iJ);
            int iMax2 = Math.max(i2, iG);
            int iMin = Math.min(iMax / iJ, iMax2 / iG);
            int i3 = (iMax - (iJ * iMin)) / 2;
            int i4 = (iMax2 - (iG * iMin)) / 2;
            a6.b bVar = new a6.b(iMax, iMax2);
            int i5 = 0;
            while (i5 < iG) {
                int i6 = 0;
                int i7 = i3;
                while (i6 < iJ) {
                    if (bVarA.d(i6, i5)) {
                        bVar.m(i7, i4, iMin, iMin);
                    }
                    i6++;
                    i7 += iMin;
                }
                i5++;
                i4 += iMin;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }
}
