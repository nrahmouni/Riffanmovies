package d6;

import a6.d;
import a6.f;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import e6.c;
import java.util.List;
import java.util.Map;
import w5.h;
import w5.i;
import w5.j;

/* JADX INFO: compiled from: DataMatrixReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class a implements h {
    public static final j[] b = new j[0];
    public final c a = new c();

    public void reset() {
    }

    public i a(w5.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        j[] jVarArrB;
        d dVarB;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            f fVarB = new f6.a(bVar.a()).b();
            d dVarB2 = this.a.b(fVarB.a());
            jVarArrB = fVarB.b();
            dVarB = dVarB2;
        } else {
            dVarB = this.a.b(b(bVar.a()));
            jVarArrB = b;
        }
        i iVar = new i(dVarB.h(), dVarB.e(), jVarArrB, BarcodeFormat.DATA_MATRIX);
        List listA = dVarB.a();
        if (listA != null) {
            iVar.h(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = dVarB.b();
        if (strB != null) {
            iVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        return iVar;
    }

    public static a6.b b(a6.b bVar) throws NotFoundException {
        int[] iArrI = bVar.i();
        int[] iArrE = bVar.e();
        if (iArrI != null && iArrE != null) {
            int iC = c(iArrI, bVar);
            int i = iArrI[1];
            int i2 = iArrE[1];
            int i3 = iArrI[0];
            int i6 = ((iArrE[0] - i3) + 1) / iC;
            int i7 = ((i2 - i) + 1) / iC;
            if (i6 > 0 && i7 > 0) {
                int i8 = iC / 2;
                int i9 = i + i8;
                int i10 = i3 + i8;
                a6.b bVar2 = new a6.b(i6, i7);
                for (int i11 = 0; i11 < i7; i11++) {
                    int i12 = (i11 * iC) + i9;
                    for (int i13 = 0; i13 < i6; i13++) {
                        if (bVar.d((i13 * iC) + i10, i12)) {
                            bVar2.l(i13, i11);
                        }
                    }
                }
                return bVar2;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int c(int[] iArr, a6.b bVar) throws NotFoundException {
        int iJ = bVar.j();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < iJ && bVar.d(i, i2)) {
            i++;
        }
        if (i != iJ) {
            int i3 = i - iArr[0];
            if (i3 != 0) {
                return i3;
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
