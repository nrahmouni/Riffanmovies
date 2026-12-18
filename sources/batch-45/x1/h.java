package x1;

import wh.p;

/* JADX INFO: compiled from: Operator.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h {
    public static final h a = new h();

    public static final void a(a aVar, a aVar2) {
        if (g2.a.d(h.class)) {
            return;
        }
        try {
            p.g(aVar, "x");
            p.g(aVar2, "b");
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            int iB3 = aVar.b(2);
            float[] fArrA = aVar.a();
            float[] fArrA2 = aVar2.a();
            if (iB <= 0) {
                return;
            }
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (iB2 > 0) {
                    int i3 = 0;
                    while (true) {
                        int i4 = i3 + 1;
                        if (iB3 > 0) {
                            int i5 = 0;
                            while (true) {
                                int i6 = i5 + 1;
                                int i7 = (i * iB2 * iB3) + (i3 * iB3) + i5;
                                fArrA[i7] = fArrA[i7] + fArrA2[i5];
                                if (i6 >= iB3) {
                                    break;
                                } else {
                                    i5 = i6;
                                }
                            }
                        }
                        if (i4 >= iB2) {
                            break;
                        } else {
                            i3 = i4;
                        }
                    }
                }
                if (i2 >= iB) {
                    return;
                } else {
                    i = i2;
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, h.class);
        }
    }

    public static final a b(a[] aVarArr) {
        int iB;
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            p.g(aVarArr, "tensors");
            int i = 0;
            int iB2 = aVarArr[0].b(0);
            int length = aVarArr.length - 1;
            if (length >= 0) {
                int i2 = 0;
                iB = 0;
                while (true) {
                    int i3 = i2 + 1;
                    iB += aVarArr[i2].b(1);
                    if (i3 > length) {
                        break;
                    }
                    i2 = i3;
                }
            } else {
                iB = 0;
            }
            a aVar = new a(new int[]{iB2, iB});
            float[] fArrA = aVar.a();
            if (iB2 > 0) {
                int i4 = 0;
                while (true) {
                    int i5 = i4 + 1;
                    int i6 = i4 * iB;
                    int length2 = aVarArr.length - 1;
                    if (length2 >= 0) {
                        int i7 = i;
                        while (true) {
                            int i8 = i7 + 1;
                            float[] fArrA2 = aVarArr[i7].a();
                            int iB3 = aVarArr[i7].b(1);
                            System.arraycopy(fArrA2, i4 * iB3, fArrA, i6, iB3);
                            i6 += iB3;
                            if (i8 > length2) {
                                break;
                            }
                            i7 = i8;
                        }
                    }
                    if (i5 >= iB2) {
                        break;
                    }
                    i4 = i5;
                    i = 0;
                }
            }
            return aVar;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final a c(a aVar, a aVar2) {
        Throwable th;
        Class<h> cls;
        Class<h> cls2;
        a aVar3;
        Class<h> cls3 = h.class;
        if (g2.a.d(cls3)) {
            return null;
        }
        try {
            p.g(aVar, "x");
            p.g(aVar2, "w");
            int i = 0;
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            int iB3 = aVar.b(2);
            int iB4 = aVar2.b(0);
            int i2 = (iB2 - iB4) + 1;
            int iB5 = aVar2.b(2);
            a aVar4 = new a(new int[]{iB, i2, iB5});
            float[] fArrA = aVar.a();
            float[] fArrA2 = aVar4.a();
            float[] fArrA3 = aVar2.a();
            if (iB <= 0) {
                return aVar4;
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (iB5 > 0) {
                    int i5 = i;
                    while (true) {
                        int i6 = i5 + 1;
                        if (i2 > 0) {
                            int i7 = 0;
                            while (true) {
                                int i8 = i7 + 1;
                                float f = 0.0f;
                                try {
                                    if (iB4 > 0) {
                                        int i9 = 0;
                                        while (true) {
                                            cls2 = cls3;
                                            int i10 = i9 + 1;
                                            if (iB3 > 0) {
                                                int i11 = 0;
                                                while (true) {
                                                    aVar3 = aVar4;
                                                    int i12 = i11 + 1;
                                                    f += fArrA[(iB2 * iB3 * i3) + ((i9 + i7) * iB3) + i11] * fArrA3[(((i9 * iB3) + i11) * iB5) + i5];
                                                    if (i12 >= iB3) {
                                                        break;
                                                    }
                                                    i11 = i12;
                                                    aVar4 = aVar3;
                                                }
                                            } else {
                                                aVar3 = aVar4;
                                            }
                                            if (i10 >= iB4) {
                                                break;
                                            }
                                            i9 = i10;
                                            cls3 = cls2;
                                            aVar4 = aVar3;
                                        }
                                    } else {
                                        cls2 = cls3;
                                        aVar3 = aVar4;
                                    }
                                    fArrA2[(i2 * iB5 * i3) + (i7 * iB5) + i5] = f;
                                    if (i8 >= i2) {
                                        break;
                                    }
                                    i7 = i8;
                                    cls3 = cls2;
                                    aVar4 = aVar3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cls = cls2;
                                    g2.a.b(th, cls);
                                    return null;
                                }
                            }
                        } else {
                            cls2 = cls3;
                            aVar3 = aVar4;
                        }
                        if (i6 >= iB5) {
                            break;
                        }
                        i5 = i6;
                        cls3 = cls2;
                        aVar4 = aVar3;
                    }
                } else {
                    cls2 = cls3;
                    aVar3 = aVar4;
                }
                if (i4 >= iB) {
                    return aVar3;
                }
                i3 = i4;
                cls3 = cls2;
                aVar4 = aVar3;
                i = 0;
            }
        } catch (Throwable th3) {
            th = th3;
            cls = cls3;
        }
    }

    public static final a d(a aVar, a aVar2, a aVar3) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            p.g(aVar, "x");
            p.g(aVar2, "w");
            p.g(aVar3, "b");
            int iB = aVar.b(0);
            int iB2 = aVar3.b(0);
            a aVarH = h(aVar, aVar2);
            float[] fArrA = aVar3.a();
            float[] fArrA2 = aVarH.a();
            if (iB > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (iB2 > 0) {
                        int i3 = 0;
                        while (true) {
                            int i4 = i3 + 1;
                            int i5 = (i * iB2) + i3;
                            fArrA2[i5] = fArrA2[i5] + fArrA[i3];
                            if (i4 >= iB2) {
                                break;
                            }
                            i3 = i4;
                        }
                    }
                    if (i2 >= iB) {
                        break;
                    }
                    i = i2;
                }
            }
            return aVarH;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final a e(String[] strArr, int i, a aVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            p.g(strArr, "texts");
            p.g(aVar, "w");
            int length = strArr.length;
            int iB = aVar.b(1);
            a aVar2 = new a(new int[]{length, i, iB});
            float[] fArrA = aVar2.a();
            float[] fArrA2 = aVar.a();
            if (length > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    int[] iArrD = i.a.d(strArr[i2], i);
                    if (i > 0) {
                        int i4 = 0;
                        while (true) {
                            int i5 = i4 + 1;
                            System.arraycopy(fArrA2, iArrD[i4] * iB, fArrA, (iB * i * i2) + (i4 * iB), iB);
                            if (i5 >= i) {
                                break;
                            }
                            i4 = i5;
                        }
                    }
                    if (i3 >= length) {
                        break;
                    }
                    i2 = i3;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final void f(a aVar, int i) {
        if (g2.a.d(h.class)) {
            return;
        }
        try {
            p.g(aVar, "x");
            if (i >= aVar.c()) {
                return;
            }
            int iC = aVar.c();
            int iB = 1;
            if (i < iC) {
                int i2 = i;
                while (true) {
                    int i3 = i2 + 1;
                    iB *= aVar.b(i2);
                    if (i3 >= iC) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
            }
            int[] iArr = new int[i + 1];
            int i4 = 0;
            if (i > 0) {
                while (true) {
                    int i5 = i4 + 1;
                    iArr[i4] = aVar.b(i4);
                    if (i5 >= i) {
                        break;
                    } else {
                        i4 = i5;
                    }
                }
            }
            iArr[i] = iB;
            aVar.d(iArr);
        } catch (Throwable th) {
            g2.a.b(th, h.class);
        }
    }

    public static final a g(a aVar, int i) {
        int i2;
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            p.g(aVar, "x");
            int i3 = 0;
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            int iB3 = aVar.b(2);
            int i4 = (iB2 - i) + 1;
            a aVar2 = new a(new int[]{iB, i4, iB3});
            float[] fArrA = aVar.a();
            float[] fArrA2 = aVar2.a();
            if (iB > 0) {
                int i5 = 0;
                while (true) {
                    int i6 = i5 + 1;
                    if (iB3 > 0) {
                        int i7 = i3;
                        while (true) {
                            int i8 = i7 + 1;
                            if (i4 > 0) {
                                int i9 = i3;
                                while (true) {
                                    int i10 = i9 + 1;
                                    int i11 = i9 * iB3;
                                    int i12 = (i5 * i4 * iB3) + i11 + i7;
                                    int i13 = (i5 * iB2 * iB3) + i11 + i7;
                                    fArrA2[i12] = Float.MIN_VALUE;
                                    if (i > 0) {
                                        int i14 = 0;
                                        while (true) {
                                            int i15 = i14 + 1;
                                            i2 = iB2;
                                            fArrA2[i12] = Math.max(fArrA2[i12], fArrA[i13 + (i14 * iB3)]);
                                            if (i15 >= i) {
                                                break;
                                            }
                                            i14 = i15;
                                            iB2 = i2;
                                        }
                                    } else {
                                        i2 = iB2;
                                    }
                                    if (i10 >= i4) {
                                        break;
                                    }
                                    i9 = i10;
                                    iB2 = i2;
                                }
                            } else {
                                i2 = iB2;
                            }
                            if (i8 >= iB3) {
                                break;
                            }
                            i7 = i8;
                            iB2 = i2;
                            i3 = 0;
                        }
                    } else {
                        i2 = iB2;
                    }
                    if (i6 >= iB) {
                        break;
                    }
                    i5 = i6;
                    iB2 = i2;
                    i3 = 0;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final a h(a aVar, a aVar2) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            p.g(aVar, "x");
            p.g(aVar2, "w");
            int i = 0;
            int iB = aVar.b(0);
            int iB2 = aVar2.b(0);
            int iB3 = aVar2.b(1);
            a aVar3 = new a(new int[]{iB, iB3});
            float[] fArrA = aVar.a();
            float[] fArrA2 = aVar2.a();
            float[] fArrA3 = aVar3.a();
            if (iB > 0) {
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    if (iB3 > 0) {
                        int i4 = i;
                        while (true) {
                            int i5 = i4 + 1;
                            int i6 = (i2 * iB3) + i4;
                            fArrA3[i6] = 0.0f;
                            if (iB2 > 0) {
                                int i7 = i;
                                while (true) {
                                    int i8 = i7 + 1;
                                    fArrA3[i6] = fArrA3[i6] + (fArrA[(i2 * iB2) + i7] * fArrA2[(i7 * iB3) + i4]);
                                    if (i8 >= iB2) {
                                        break;
                                    }
                                    i7 = i8;
                                }
                            }
                            if (i5 >= iB3) {
                                break;
                            }
                            i4 = i5;
                            i = 0;
                        }
                    }
                    if (i3 >= iB) {
                        break;
                    }
                    i2 = i3;
                    i = 0;
                }
            }
            return aVar3;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final void i(a aVar) {
        if (g2.a.d(h.class)) {
            return;
        }
        try {
            p.g(aVar, "x");
            float[] fArrA = aVar.a();
            int i = 0;
            int length = fArrA.length - 1;
            if (length < 0) {
                return;
            }
            while (true) {
                int i2 = i + 1;
                if (fArrA[i] < 0.0f) {
                    fArrA[i] = 0.0f;
                }
                if (i2 > length) {
                    return;
                } else {
                    i = i2;
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, h.class);
        }
    }

    public static final void j(a aVar) {
        if (g2.a.d(h.class)) {
            return;
        }
        try {
            p.g(aVar, "x");
            int i = 0;
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            float[] fArrA = aVar.a();
            if (iB <= 0) {
                return;
            }
            while (true) {
                int i2 = i + 1;
                int i3 = i * iB2;
                int i4 = i3 + iB2;
                float f = Float.MIN_VALUE;
                float f2 = 0.0f;
                if (i3 < i4) {
                    int i5 = i3;
                    while (true) {
                        int i6 = i5 + 1;
                        float f3 = fArrA[i5];
                        if (f3 > f) {
                            f = f3;
                        }
                        if (i6 >= i4) {
                            break;
                        } else {
                            i5 = i6;
                        }
                    }
                }
                if (i3 < i4) {
                    int i7 = i3;
                    while (true) {
                        int i8 = i7 + 1;
                        float fExp = (float) Math.exp(fArrA[i7] - f);
                        fArrA[i7] = fExp;
                        f2 += fExp;
                        if (i8 >= i4) {
                            break;
                        } else {
                            i7 = i8;
                        }
                    }
                }
                if (i3 < i4) {
                    while (true) {
                        int i9 = i3 + 1;
                        fArrA[i3] = fArrA[i3] / f2;
                        if (i9 >= i4) {
                            break;
                        } else {
                            i3 = i9;
                        }
                    }
                }
                if (i2 >= iB) {
                    return;
                } else {
                    i = i2;
                }
            }
        } catch (Throwable th) {
            g2.a.b(th, h.class);
        }
    }

    public static final a k(a aVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            p.g(aVar, "x");
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            a aVar2 = new a(new int[]{iB2, iB});
            float[] fArrA = aVar.a();
            float[] fArrA2 = aVar2.a();
            if (iB > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (iB2 > 0) {
                        int i3 = 0;
                        while (true) {
                            int i4 = i3 + 1;
                            fArrA2[(i3 * iB) + i] = fArrA[(i * iB2) + i3];
                            if (i4 >= iB2) {
                                break;
                            }
                            i3 = i4;
                        }
                    }
                    if (i2 >= iB) {
                        break;
                    }
                    i = i2;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }

    public static final a l(a aVar) {
        if (g2.a.d(h.class)) {
            return null;
        }
        try {
            p.g(aVar, "x");
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            int iB3 = aVar.b(2);
            a aVar2 = new a(new int[]{iB3, iB2, iB});
            float[] fArrA = aVar.a();
            float[] fArrA2 = aVar2.a();
            if (iB > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    if (iB2 > 0) {
                        int i3 = 0;
                        while (true) {
                            int i4 = i3 + 1;
                            if (iB3 > 0) {
                                int i5 = 0;
                                while (true) {
                                    int i6 = i5 + 1;
                                    fArrA2[(i5 * iB * iB2) + (i3 * iB) + i] = fArrA[(i * iB2 * iB3) + (i3 * iB3) + i5];
                                    if (i6 >= iB3) {
                                        break;
                                    }
                                    i5 = i6;
                                }
                            }
                            if (i4 >= iB2) {
                                break;
                            }
                            i3 = i4;
                        }
                    }
                    if (i2 >= iB) {
                        break;
                    }
                    i = i2;
                }
            }
            return aVar2;
        } catch (Throwable th) {
            g2.a.b(th, h.class);
            return null;
        }
    }
}
