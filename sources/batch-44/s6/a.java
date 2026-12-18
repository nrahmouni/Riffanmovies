package s6;

import a6.d;
import a6.f;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ResultMetadataType;
import java.util.List;
import java.util.Map;
import t6.c;
import t6.e;
import w5.h;
import w5.i;
import w5.j;

/* JADX INFO: compiled from: QRCodeReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a implements h {
    public static final j[] b = new j[0];
    public final c a = new c();

    public void reset() {
    }

    public final i a(w5.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        j[] jVarArrB;
        d dVarB;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            f fVarE = new u6.c(bVar.a()).e(map);
            d dVarB2 = this.a.b(fVarE.a(), map);
            jVarArrB = fVarE.b();
            dVarB = dVarB2;
        } else {
            dVarB = this.a.b(b(bVar.a()), map);
            jVarArrB = b;
        }
        if (dVarB.d() instanceof e) {
            ((e) dVarB.d()).a(jVarArrB);
        }
        i iVar = new i(dVarB.h(), dVarB.e(), jVarArrB, BarcodeFormat.QR_CODE);
        List listA = dVarB.a();
        if (listA != null) {
            iVar.h(ResultMetadataType.BYTE_SEGMENTS, listA);
        }
        String strB = dVarB.b();
        if (strB != null) {
            iVar.h(ResultMetadataType.ERROR_CORRECTION_LEVEL, strB);
        }
        if (dVarB.i()) {
            iVar.h(ResultMetadataType.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(dVarB.g()));
            iVar.h(ResultMetadataType.STRUCTURED_APPEND_PARITY, Integer.valueOf(dVarB.f()));
        }
        return iVar;
    }

    public static a6.b b(a6.b bVar) throws NotFoundException {
        int[] iArrI = bVar.i();
        int[] iArrE = bVar.e();
        if (iArrI != null && iArrE != null) {
            float fC = c(iArrI, bVar);
            int i = iArrI[1];
            int i2 = iArrE[1];
            int i3 = iArrI[0];
            int i4 = iArrE[0];
            if (i3 < i4 && i < i2) {
                int i5 = i2 - i;
                if (i5 != i4 - i3 && (i4 = i3 + i5) >= bVar.j()) {
                    throw NotFoundException.getNotFoundInstance();
                }
                int iRound = Math.round(((i4 - i3) + 1) / fC);
                int iRound2 = Math.round((i5 + 1) / fC);
                if (iRound > 0 && iRound2 > 0) {
                    if (iRound2 == iRound) {
                        int i6 = (int) (fC / 2.0f);
                        int i7 = i + i6;
                        int i8 = i3 + i6;
                        int i9 = (((int) ((iRound - 1) * fC)) + i8) - i4;
                        if (i9 > 0) {
                            if (i9 <= i6) {
                                i8 -= i9;
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        int i10 = (((int) ((iRound2 - 1) * fC)) + i7) - i2;
                        if (i10 > 0) {
                            if (i10 <= i6) {
                                i7 -= i10;
                            } else {
                                throw NotFoundException.getNotFoundInstance();
                            }
                        }
                        a6.b bVar2 = new a6.b(iRound, iRound2);
                        for (int i11 = 0; i11 < iRound2; i11++) {
                            int i12 = ((int) (i11 * fC)) + i7;
                            for (int i13 = 0; i13 < iRound; i13++) {
                                if (bVar.d(((int) (i13 * fC)) + i8, i12)) {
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
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static float c(int[] iArr, a6.b bVar) throws NotFoundException {
        int iG = bVar.g();
        int iJ = bVar.j();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < iJ && i2 < iG) {
            if (z != bVar.d(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i != iJ && i2 != iG) {
            return (i - iArr[0]) / 7.0f;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
