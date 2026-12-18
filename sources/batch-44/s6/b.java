package s6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import java.util.Map;
import v6.c;
import v6.f;
import w5.l;

/* JADX INFO: compiled from: QRCodeWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class b implements l {
    public static a6.b b(f fVar, int i, int i2, int i3) {
        v6.b bVarA = fVar.a();
        if (bVarA != null) {
            int iE = bVarA.e();
            int iD = bVarA.d();
            int i4 = i3 << 1;
            int i5 = iE + i4;
            int i6 = i4 + iD;
            int iMax = Math.max(i, i5);
            int iMax2 = Math.max(i2, i6);
            int iMin = Math.min(iMax / i5, iMax2 / i6);
            int i7 = (iMax - (iE * iMin)) / 2;
            int i8 = (iMax2 - (iD * iMin)) / 2;
            a6.b bVar = new a6.b(iMax, iMax2);
            int i9 = 0;
            while (i9 < iD) {
                int i10 = 0;
                int i11 = i7;
                while (i10 < iE) {
                    if (bVarA.b(i10, i9) == 1) {
                        bVar.m(i11, i8, iMin, iMin);
                    }
                    i10++;
                    i11 += iMin;
                }
                i9++;
                i8 += iMin;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }

    public a6.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) throws WriterException {
        if (!str.isEmpty()) {
            if (barcodeFormat == BarcodeFormat.QR_CODE) {
                if (i >= 0 && i2 >= 0) {
                    ErrorCorrectionLevel errorCorrectionLevelValueOf = ErrorCorrectionLevel.L;
                    int i3 = 4;
                    if (map != null) {
                        EncodeHintType encodeHintType = EncodeHintType.ERROR_CORRECTION;
                        if (map.containsKey(encodeHintType)) {
                            errorCorrectionLevelValueOf = ErrorCorrectionLevel.valueOf(map.get(encodeHintType).toString());
                        }
                        EncodeHintType encodeHintType2 = EncodeHintType.MARGIN;
                        if (map.containsKey(encodeHintType2)) {
                            i3 = Integer.parseInt(map.get(encodeHintType2).toString());
                        }
                    }
                    return b(c.n(str, errorCorrectionLevelValueOf, map), i, i2, i3);
                }
                throw new IllegalArgumentException("Requested dimensions are too small: " + i + 'x' + i2);
            }
            throw new IllegalArgumentException("Can only encode QR_CODE, but got ".concat(String.valueOf(barcodeFormat)));
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
