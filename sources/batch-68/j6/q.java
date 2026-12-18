package j6;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.ResultMetadataType;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: OneDReader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class q implements w5.h {
    public static float d(int[] iArr, int[] iArr2, float f) {
        int length = iArr.length;
        int i = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            i += iArr[i4];
            i3 += iArr2[i4];
        }
        if (i < i3) {
            return Float.POSITIVE_INFINITY;
        }
        float f2 = i;
        float f3 = f2 / i3;
        float f4 = f * f3;
        float f5 = 0.0f;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            float f6 = iArr2[i5] * f3;
            float f8 = i6;
            float f9 = f8 > f6 ? f8 - f6 : f6 - f8;
            if (f9 > f4) {
                return Float.POSITIVE_INFINITY;
            }
            f5 += f9;
        }
        return f5 / f2;
    }

    public static void e(a6.a aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i3 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int iL = aVar.l();
        if (i >= iL) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z = !aVar.g(i);
        while (i < iL) {
            if (aVar.g(i) == z) {
                i3++;
                if (i3 == length) {
                    break;
                }
                iArr[i3] = 1;
                z = !z;
            } else {
                iArr[i3] = iArr[i3] + 1;
            }
            i++;
        }
        if (i3 != length) {
            if (i3 != length - 1 || i != iL) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public static void f(a6.a aVar, int i, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean zG = aVar.g(i);
        while (i > 0 && length >= 0) {
            i--;
            if (aVar.g(i) != zG) {
                length--;
                zG = !zG;
            }
        }
        if (length >= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        e(aVar, i + 1, iArr);
    }

    public abstract w5.i b(int i, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    public void reset() {
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0074 */
    public final w5.i c(w5.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        Map<DecodeHintType, ?> map2;
        int i;
        int i3;
        Map<DecodeHintType, ?> map3 = map;
        int iD = bVar.d();
        int iC = bVar.c();
        a6.a aVar = new a6.a(iD);
        int i4 = 0;
        int i5 = 1;
        boolean z = map3 != null && map3.containsKey(DecodeHintType.TRY_HARDER);
        int iMax = Math.max(1, iC >> (z ? 8 : 5));
        int i6 = z ? iC : 15;
        int i7 = iC / 2;
        int i8 = 0;
        while (i8 < i6) {
            int i9 = i8 + 1;
            int i10 = i9 / 2;
            if (((i8 & 1) == 0 ? i5 : i4) == 0) {
                i10 = -i10;
            }
            int i11 = (i10 * iMax) + i7;
            if (i11 < 0 || i11 >= iC) {
                break;
            }
            try {
                aVar = bVar.b(i11, aVar);
                int i12 = i4;
                while (i12 < 2) {
                    if (i12 == i5) {
                        aVar.p();
                        if (map3 != null) {
                            DecodeHintType decodeHintType = DecodeHintType.NEED_RESULT_POINT_CALLBACK;
                            if (map3.containsKey(decodeHintType)) {
                                EnumMap enumMap = new EnumMap(DecodeHintType.class);
                                enumMap.putAll(map3);
                                enumMap.remove(decodeHintType);
                                map3 = enumMap;
                            }
                        }
                    }
                    try {
                        w5.i iVarB = b(i11, aVar, map3);
                        if (i12 == i5) {
                            try {
                                iVarB.h(ResultMetadataType.ORIENTATION, 180);
                                w5.j[] jVarArrE = iVarB.e();
                                if (jVarArrE != null) {
                                    map2 = map3;
                                    float f = iD;
                                    try {
                                        i = iD;
                                        try {
                                            jVarArrE[0] = new w5.j((f - jVarArrE[i4].c()) - 1.0f, jVarArrE[i4].d());
                                            i3 = 1;
                                            try {
                                                jVarArrE[1] = new w5.j((f - jVarArrE[1].c()) - 1.0f, jVarArrE[1].d());
                                            } catch (ReaderException unused) {
                                                continue;
                                                i12++;
                                                i5 = i3;
                                                map3 = map2;
                                                iD = i;
                                                i4 = 0;
                                            }
                                        } catch (ReaderException unused2) {
                                            i3 = 1;
                                            i12++;
                                            i5 = i3;
                                            map3 = map2;
                                            iD = i;
                                            i4 = 0;
                                        }
                                    } catch (ReaderException unused3) {
                                        i = iD;
                                        i3 = 1;
                                        i12++;
                                        i5 = i3;
                                        map3 = map2;
                                        iD = i;
                                        i4 = 0;
                                    }
                                }
                            } catch (ReaderException unused4) {
                                map2 = map3;
                            }
                        }
                        return iVarB;
                    } catch (ReaderException unused5) {
                        map2 = map3;
                        i = iD;
                        i3 = i5;
                    }
                }
            } catch (NotFoundException unused6) {
            }
            i8 = i9;
            i5 = i5;
            iD = iD;
            i4 = 0;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public w5.i a(w5.b bVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        boolean z;
        try {
            return c(bVar, map);
        } catch (NotFoundException e) {
            if (map != null && map.containsKey(DecodeHintType.TRY_HARDER)) {
                z = true;
            } else {
                z = false;
            }
            if (z && bVar.e()) {
                w5.b bVarF = bVar.f();
                w5.i iVarC = c(bVarF, map);
                Map mapD = iVarC.d();
                int iIntValue = 270;
                if (mapD != null) {
                    ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                    if (mapD.containsKey(resultMetadataType)) {
                        iIntValue = (((Integer) mapD.get(resultMetadataType)).intValue() + 270) % 360;
                    }
                }
                iVarC.h(ResultMetadataType.ORIENTATION, Integer.valueOf(iIntValue));
                w5.j[] jVarArrE = iVarC.e();
                if (jVarArrE != null) {
                    int iC = bVarF.c();
                    for (int i = 0; i < jVarArrE.length; i++) {
                        jVarArrE[i] = new w5.j((iC - jVarArrE[i].d()) - 1.0f, jVarArrE[i].c());
                    }
                }
                return iVarC;
            }
            throw e;
        }
    }
}
