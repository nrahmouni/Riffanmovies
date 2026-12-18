package k6;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import j6.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import w5.i;
import w5.j;
import w5.k;

/* JADX INFO: compiled from: RSS14Reader.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class e extends a {
    public static final int[] i = {1, 10, 34, 70, 126};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f42j = {4, 20, 48, 81};
    public static final int[] k = {0, 161, 961, 2015, 2715};
    public static final int[] l = {0, 336, 1036, 1516};
    public static final int[] m = {8, 6, 4, 3, 1};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    public final List<d> g = new ArrayList();
    public final List<d> h = new ArrayList();

    @Override // j6.q
    public i b(int i3, a6.a aVar, Map<DecodeHintType, ?> map) throws NotFoundException {
        q(this.g, v(aVar, false, i3, map));
        aVar.p();
        q(this.h, v(aVar, true, i3, map));
        aVar.p();
        for (d dVar : this.g) {
            if (dVar.c() > 1) {
                for (d dVar2 : this.h) {
                    if (dVar2.c() > 1 && s(dVar, dVar2)) {
                        return t(dVar, dVar2);
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final d v(a6.a aVar, boolean z, int i3, Map<DecodeHintType, ?> map) {
        try {
            c cVarX = x(aVar, i3, z, w(aVar, z));
            k kVar = map == null ? null : (k) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            if (kVar != null) {
                int[] iArrB = cVarX.b();
                float fL = ((iArrB[0] + iArrB[1]) - 1) / 2.0f;
                if (z) {
                    fL = (aVar.l() - 1) - fL;
                }
                kVar.a(new j(fL, i3));
            }
            b bVarU = u(aVar, cVarX, true);
            b bVarU2 = u(aVar, cVarX, false);
            return new d((bVarU.b() * 1597) + bVarU2.b(), bVarU.a() + (bVarU2.a() * 4), cVarX);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public final c x(a6.a aVar, int i3, boolean z, int[] iArr) throws NotFoundException {
        int iL;
        int i4;
        boolean zG = aVar.g(iArr[0]);
        int i5 = iArr[0] - 1;
        while (i5 >= 0 && zG != aVar.g(i5)) {
            i5--;
        }
        int i6 = i5 + 1;
        int i7 = iArr[0] - i6;
        int[] iArrI = i();
        System.arraycopy(iArrI, 0, iArrI, 1, iArrI.length - 1);
        iArrI[0] = i7;
        int iP = a.p(iArrI, o);
        int i8 = iArr[1];
        if (z) {
            int iL2 = (aVar.l() - 1) - i6;
            iL = (aVar.l() - 1) - i8;
            i4 = iL2;
        } else {
            iL = i8;
            i4 = i6;
        }
        return new c(iP, new int[]{i6, iArr[1]}, i4, iL, i3);
    }

    public static void q(Collection<d> collection, d dVar) {
        if (dVar == null) {
            return;
        }
        boolean z = false;
        for (d dVar2 : collection) {
            if (dVar2.b() == dVar.b()) {
                dVar2.e();
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        collection.add(dVar);
    }

    @Override // j6.q
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    public static boolean s(d dVar, d dVar2) {
        int iA = (dVar.a() + (dVar2.a() * 16)) % 79;
        int iC = (dVar.d().c() * 9) + dVar2.d().c();
        if (iC > 72) {
            iC--;
        }
        if (iC > 8) {
            iC--;
        }
        if (iA == iC) {
            return true;
        }
        return false;
    }

    public static i t(d dVar, d dVar2) {
        String strValueOf = String.valueOf((((long) dVar.b()) * 4537077) + ((long) dVar2.b()));
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - strValueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(strValueOf);
        int i3 = 0;
        for (int i4 = 0; i4 < 13; i4++) {
            int iCharAt = sb.charAt(i4) - '0';
            if ((i4 & 1) == 0) {
                iCharAt *= 3;
            }
            i3 += iCharAt;
        }
        int i5 = 10 - (i3 % 10);
        if (i5 == 10) {
            i5 = 0;
        }
        sb.append(i5);
        j[] jVarArrA = dVar.d().a();
        j[] jVarArrA2 = dVar2.d().a();
        return new i(sb.toString(), null, new j[]{jVarArrA[0], jVarArrA[1], jVarArrA2[0], jVarArrA2[1]}, BarcodeFormat.RSS_14);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003c */
    /* JADX WARN: Code duplicated, block: B:25:0x0041 */
    /* JADX WARN: Code duplicated, block: B:26:0x0044 */
    public final void r(boolean z, int i3) throws NotFoundException {
        boolean z2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int iD = b6.a.d(l());
        int iD2 = b6.a.d(j());
        boolean z8 = false;
        boolean z9 = true;
        if (z) {
            if (iD > 12) {
                z2 = false;
                z4 = true;
            } else if (iD < 4) {
                z4 = false;
                z2 = true;
            } else {
                z2 = false;
                z4 = false;
            }
            if (iD2 <= 12) {
                if (iD2 < 4) {
                    z6 = false;
                    z5 = true;
                } else {
                    z5 = false;
                    z6 = false;
                }
            } else {
                z5 = false;
                z6 = true;
            }
        } else {
            if (iD > 11) {
                z2 = false;
                z4 = true;
            } else if (iD < 5) {
                z4 = false;
                z2 = true;
            } else {
                z2 = false;
                z4 = false;
            }
            if (iD2 > 10) {
                z5 = false;
                z6 = true;
            } else if (iD2 < 4) {
                z6 = false;
                z5 = true;
            } else {
                z5 = false;
                z6 = false;
            }
        }
        int i4 = (iD + iD2) - i3;
        if ((iD & 1) == (z ? 1 : 0)) {
            z7 = true;
        } else {
            z7 = false;
        }
        if ((iD2 & 1) == 1) {
            z8 = true;
        }
        if (i4 != -1) {
            if (i4 != 0) {
                if (i4 == 1) {
                    if (z7) {
                        if (!z8) {
                            z4 = true;
                        } else {
                            throw NotFoundException.getNotFoundInstance();
                        }
                    } else if (z8) {
                        z6 = true;
                    } else {
                        throw NotFoundException.getNotFoundInstance();
                    }
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z7) {
                if (z8) {
                    if (iD < iD2) {
                        z6 = true;
                    } else {
                        z5 = true;
                        z4 = true;
                    }
                } else {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else if (z8) {
                throw NotFoundException.getNotFoundInstance();
            }
            z9 = z2;
        } else if (z7) {
            if (z8) {
                throw NotFoundException.getNotFoundInstance();
            }
        } else if (z8) {
            z5 = true;
            z9 = z2;
        } else {
            throw NotFoundException.getNotFoundInstance();
        }
        if (z9) {
            if (!z4) {
                a.n(l(), m());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z4) {
            a.g(l(), m());
        }
        if (z5) {
            if (!z6) {
                a.n(j(), m());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z6) {
            a.g(j(), k());
        }
    }

    public final b u(a6.a aVar, c cVar, boolean z) throws NotFoundException {
        int i3;
        int[] iArrH = h();
        Arrays.fill(iArrH, 0);
        if (z) {
            q.f(aVar, cVar.b()[0], iArrH);
        } else {
            q.e(aVar, cVar.b()[1], iArrH);
            int i4 = 0;
            for (int length = iArrH.length - 1; i4 < length; length--) {
                int i5 = iArrH[i4];
                iArrH[i4] = iArrH[length];
                iArrH[length] = i5;
                i4++;
            }
        }
        if (z) {
            i3 = 16;
        } else {
            i3 = 15;
        }
        float fD = b6.a.d(iArrH) / i3;
        int[] iArrL = l();
        int[] iArrJ = j();
        float[] fArrM = m();
        float[] fArrK = k();
        for (int i6 = 0; i6 < iArrH.length; i6++) {
            float f = iArrH[i6] / fD;
            int i7 = (int) (0.5f + f);
            if (i7 <= 0) {
                i7 = 1;
            } else if (i7 > 8) {
                i7 = 8;
            }
            int i8 = i6 / 2;
            if ((i6 & 1) == 0) {
                iArrL[i8] = i7;
                fArrM[i8] = f - i7;
            } else {
                iArrJ[i8] = i7;
                fArrK[i8] = f - i7;
            }
        }
        r(z, i3);
        int i9 = 0;
        int i10 = 0;
        for (int length2 = iArrL.length - 1; length2 >= 0; length2--) {
            int i11 = iArrL[length2];
            i9 = (i9 * 9) + i11;
            i10 += i11;
        }
        int i12 = 0;
        int i13 = 0;
        for (int length3 = iArrJ.length - 1; length3 >= 0; length3--) {
            int i14 = iArrJ[length3];
            i12 = (i12 * 9) + i14;
            i13 += i14;
        }
        int i15 = i9 + (i12 * 3);
        if (z) {
            if ((i10 & 1) == 0 && i10 <= 12 && i10 >= 4) {
                int i16 = (12 - i10) / 2;
                int i17 = m[i16];
                int i18 = 9 - i17;
                return new b((f.b(iArrL, i17, false) * i[i16]) + f.b(iArrJ, i18, true) + k[i16], i15);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        if ((i13 & 1) == 0 && i13 <= 10 && i13 >= 4) {
            int i19 = (10 - i13) / 2;
            int i20 = n[i19];
            return new b((f.b(iArrJ, 9 - i20, false) * f42j[i19]) + f.b(iArrL, i20, true) + l[i19], i15);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final int[] w(a6.a aVar, boolean z) throws NotFoundException {
        int[] iArrI = i();
        iArrI[0] = 0;
        iArrI[1] = 0;
        iArrI[2] = 0;
        iArrI[3] = 0;
        int iL = aVar.l();
        int i3 = 0;
        boolean z2 = false;
        while (i3 < iL) {
            z2 = !aVar.g(i3);
            if (z == z2) {
                break;
            }
            i3++;
        }
        int i4 = 0;
        int i5 = i3;
        while (i3 < iL) {
            if (aVar.g(i3) != z2) {
                iArrI[i4] = iArrI[i4] + 1;
            } else {
                if (i4 == 3) {
                    if (a.o(iArrI)) {
                        return new int[]{i5, i3};
                    }
                    i5 += iArrI[0] + iArrI[1];
                    iArrI[0] = iArrI[2];
                    iArrI[1] = iArrI[3];
                    iArrI[2] = 0;
                    iArrI[3] = 0;
                    i4--;
                } else {
                    i4++;
                }
                iArrI[i4] = 1;
                z2 = !z2;
            }
            i3++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
