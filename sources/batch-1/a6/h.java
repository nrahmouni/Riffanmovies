package a6;

import com.google.zxing.NotFoundException;

/* JADX INFO: compiled from: GridSampler.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class h {
    public static h a = new e();

    public abstract b c(b bVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException;

    public abstract b d(b bVar, int i, int i2, j jVar) throws NotFoundException;

    public static h b() {
        return a;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035 */
    /* JADX WARN: Code duplicated, block: B:20:0x0039 */
    /* JADX WARN: Code duplicated, block: B:21:0x003b */
    /* JADX WARN: Code duplicated, block: B:40:0x0072 */
    /* JADX WARN: Code duplicated, block: B:42:0x0076 */
    /* JADX WARN: Code duplicated, block: B:43:0x0078 */
    /* JADX WARN: Code duplicated, block: B:55:0x0041 */
    /* JADX WARN: Code duplicated, block: B:63:0x007e */
    public static void a(b bVar, float[] fArr) throws NotFoundException {
        int iJ = bVar.j();
        int iG = bVar.g();
        int length = fArr.length - 1;
        boolean z = true;
        for (int i = 0; i < length && z; i += 2) {
            int i2 = (int) fArr[i];
            int i3 = i + 1;
            int i4 = (int) fArr[i3];
            if (i2 >= -1 && i2 <= iJ && i4 >= -1 && i4 <= iG) {
                if (i2 == -1) {
                    fArr[i] = 0.0f;
                } else {
                    if (i2 == iJ) {
                        fArr[i] = iJ - 1;
                    } else {
                        z = false;
                    }
                    if (i4 == -1) {
                        fArr[i3] = 0.0f;
                    } else {
                        if (i4 == iG) {
                            fArr[i3] = iG - 1;
                        }
                    }
                    z = true;
                }
                z = true;
                if (i4 == -1) {
                    fArr[i3] = 0.0f;
                } else {
                    if (i4 == iG) {
                        fArr[i3] = iG - 1;
                    }
                }
                z = true;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        boolean z2 = true;
        for (int length2 = fArr.length - 2; length2 >= 0 && z2; length2 -= 2) {
            int i5 = (int) fArr[length2];
            int i6 = length2 + 1;
            int i7 = (int) fArr[i6];
            if (i5 >= -1 && i5 <= iJ && i7 >= -1 && i7 <= iG) {
                if (i5 == -1) {
                    fArr[length2] = 0.0f;
                } else {
                    if (i5 == iJ) {
                        fArr[length2] = iJ - 1;
                    } else {
                        z2 = false;
                    }
                    if (i7 == -1) {
                        fArr[i6] = 0.0f;
                    } else {
                        if (i7 == iG) {
                            fArr[i6] = iG - 1;
                        }
                    }
                    z2 = true;
                }
                z2 = true;
                if (i7 == -1) {
                    fArr[i6] = 0.0f;
                } else {
                    if (i7 == iG) {
                        fArr[i6] = iG - 1;
                    }
                }
                z2 = true;
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }
}
