package d6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import g6.e;
import g6.i;
import g6.j;
import g6.k;
import java.util.Map;
import w5.c;
import w5.l;

/* JADX INFO: compiled from: DataMatrixWriter.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class b implements l {
    public static a6.b b(v6.b bVar, int i, int i2) {
        a6.b bVar2;
        int iE = bVar.e();
        int iD = bVar.d();
        int iMax = Math.max(i, iE);
        int iMax2 = Math.max(i2, iD);
        int iMin = Math.min(iMax / iE, iMax2 / iD);
        int i3 = (iMax - (iE * iMin)) / 2;
        int i6 = (iMax2 - (iD * iMin)) / 2;
        if (i2 >= iD && i >= iE) {
            bVar2 = new a6.b(i, i2);
        } else {
            bVar2 = new a6.b(iE, iD);
            i3 = 0;
            i6 = 0;
        }
        bVar2.clear();
        int i7 = 0;
        while (i7 < iD) {
            int i8 = i3;
            int i9 = 0;
            while (i9 < iE) {
                if (bVar.b(i9, i7) == 1) {
                    bVar2.m(i8, i6, iMin, iMin);
                }
                i9++;
                i8 += iMin;
            }
            i7++;
            i6 += iMin;
        }
        return bVar2;
    }

    public static a6.b c(e eVar, k kVar, int i, int i2) {
        boolean z;
        boolean z2;
        int iH = kVar.h();
        int iG = kVar.g();
        v6.b bVar = new v6.b(kVar.j(), kVar.i());
        int i3 = 0;
        for (int i6 = 0; i6 < iG; i6++) {
            if (i6 % kVar.e == 0) {
                int i7 = 0;
                for (int i8 = 0; i8 < kVar.j(); i8++) {
                    if (i8 % 2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bVar.g(i7, i3, z2);
                    i7++;
                }
                i3++;
            }
            int i9 = 0;
            for (int i10 = 0; i10 < iH; i10++) {
                if (i10 % kVar.d == 0) {
                    bVar.g(i9, i3, true);
                    i9++;
                }
                bVar.g(i9, i3, eVar.e(i10, i6));
                i9++;
                int i11 = kVar.d;
                if (i10 % i11 == i11 - 1) {
                    if (i6 % 2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bVar.g(i9, i3, z);
                    i9++;
                }
            }
            i3++;
            int i12 = kVar.e;
            if (i6 % i12 == i12 - 1) {
                int i13 = 0;
                for (int i14 = 0; i14 < kVar.j(); i14++) {
                    bVar.g(i13, i3, true);
                    i13++;
                }
                i3++;
            }
        }
        return b(bVar, i, i2);
    }

    public a6.b a(String str, BarcodeFormat barcodeFormat, int i, int i2, Map<EncodeHintType, ?> map) {
        c cVar;
        if (!str.isEmpty()) {
            if (barcodeFormat == BarcodeFormat.DATA_MATRIX) {
                if (i >= 0 && i2 >= 0) {
                    SymbolShapeHint symbolShapeHint = SymbolShapeHint.FORCE_NONE;
                    c cVar2 = null;
                    if (map != null) {
                        SymbolShapeHint symbolShapeHint2 = (SymbolShapeHint) map.get(EncodeHintType.DATA_MATRIX_SHAPE);
                        if (symbolShapeHint2 != null) {
                            symbolShapeHint = symbolShapeHint2;
                        }
                        c cVar3 = (c) map.get(EncodeHintType.MIN_SIZE);
                        if (cVar3 == null) {
                            cVar3 = null;
                        }
                        cVar = (c) map.get(EncodeHintType.MAX_SIZE);
                        if (cVar == null) {
                            cVar = null;
                        }
                        cVar2 = cVar3;
                    } else {
                        cVar = null;
                    }
                    String strB = j.b(str, symbolShapeHint, cVar2, cVar);
                    k kVarL = k.l(strB.length(), symbolShapeHint, cVar2, cVar, true);
                    e eVar = new e(i.b(strB, kVarL), kVarL.h(), kVarL.g());
                    eVar.h();
                    return c(eVar, kVarL, i, i2);
                }
                throw new IllegalArgumentException("Requested dimensions can't be negative: " + i + 'x' + i2);
            }
            throw new IllegalArgumentException("Can only encode DATA_MATRIX, but got ".concat(String.valueOf(barcodeFormat)));
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
