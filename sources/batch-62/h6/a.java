package h6;

import a6.b;
import a6.d;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import i6.c;
import java.util.Map;
import w5.h;
import w5.i;
import w5.j;

/* JADX INFO: compiled from: MaxiCodeReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a implements h {
    public static final j[] b = new j[0];
    public final c a = new c();

    public void reset() {
    }

    public static b b(b bVar) throws NotFoundException {
        int[] iArrF = bVar.f();
        if (iArrF != null) {
            int i2 = iArrF[0];
            int i4 = iArrF[1];
            int i5 = iArrF[2];
            int i7 = iArrF[3];
            b bVar2 = new b(30, 33);
            for (int i8 = 0; i8 < 33; i8++) {
                int i9 = (((i8 * i7) + (i7 / 2)) / 33) + i4;
                for (int i10 = 0; i10 < 30; i10++) {
                    if (bVar.d(((((i10 * i5) + (i5 / 2)) + (((i8 & 1) * i5) / 2)) / 30) + i2, i9)) {
                        bVar2.l(i10, i8);
                    }
                }
            }
            return bVar2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public i a(w5.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        d dVarB = this.a.b(b(bVar.a()), map);
        i iVar = new i(dVarB.h(), dVarB.e(), b, BarcodeFormat.MAXICODE);
        String strB = dVarB.b();
        if (strB != null) {
            iVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        return iVar;
    }
}
