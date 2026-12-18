package p6;

import com.google.zxing.ChecksumException;

/* JADX INFO: compiled from: ErrorCorrection.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class a {
    public final b a = b.f;

    public int a(int[] iArr, int i, int[] iArr2) throws ChecksumException {
        c cVar = new c(this.a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int iB = cVar.b(this.a.c(i2));
            iArr3[i - i2] = iB;
            if (iB != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        c cVarD = this.a.d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int iC = this.a.c((iArr.length - 1) - i3);
                b bVar = this.a;
                cVarD = cVarD.g(new c(bVar, new int[]{bVar.j(0, iC), 1}));
            }
        }
        c[] cVarArrD = d(this.a.b(i, 1), new c(this.a, iArr3), i);
        c cVar2 = cVarArrD[0];
        c cVar3 = cVarArrD[1];
        int[] iArrB = b(cVar2);
        int[] iArrC = c(cVar3, cVar2, iArrB);
        for (int i4 = 0; i4 < iArrB.length; i4++) {
            int length = (iArr.length - 1) - this.a.h(iArrB[i4]);
            if (length < 0) {
                throw ChecksumException.getChecksumInstance();
            }
            iArr[length] = this.a.j(iArr[length], iArrC[i4]);
        }
        return iArrB.length;
    }

    public final int[] b(c cVar) throws ChecksumException {
        int iD = cVar.d();
        int[] iArr = new int[iD];
        int i = 0;
        for (int i2 = 1; i2 < this.a.e() && i < iD; i2++) {
            if (cVar.b(i2) == 0) {
                iArr[i] = this.a.g(i2);
                i++;
            }
        }
        if (i == iD) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    public final int[] c(c cVar, c cVar2, int[] iArr) {
        int iD = cVar2.d();
        int[] iArr2 = new int[iD];
        for (int i = 1; i <= iD; i++) {
            iArr2[iD - i] = this.a.i(i, cVar2.c(i));
        }
        c cVar3 = new c(this.a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int iG = this.a.g(iArr[i2]);
            iArr3[i2] = this.a.i(this.a.j(0, cVar.b(iG)), this.a.g(cVar3.b(iG)));
        }
        return iArr3;
    }

    public final c[] d(c cVar, c cVar2, int i) throws ChecksumException {
        if (cVar.d() < cVar2.d()) {
            cVar2 = cVar;
            cVar = cVar2;
        }
        c cVarF = this.a.f();
        c cVarD = this.a.d();
        while (true) {
            c cVar3 = cVar2;
            cVar2 = cVar;
            cVar = cVar3;
            c cVar4 = cVarD;
            c cVar5 = cVarF;
            cVarF = cVar4;
            if (cVar.d() >= i / 2) {
                if (!cVar.e()) {
                    c cVarF2 = this.a.f();
                    int iG = this.a.g(cVar.c(cVar.d()));
                    while (cVar2.d() >= cVar.d() && !cVar2.e()) {
                        int iD = cVar2.d() - cVar.d();
                        int i2 = this.a.i(cVar2.c(cVar2.d()), iG);
                        cVarF2 = cVarF2.a(this.a.b(iD, i2));
                        cVar2 = cVar2.j(cVar.h(iD, i2));
                    }
                    cVarD = cVarF2.g(cVarF).j(cVar5).i();
                } else {
                    throw ChecksumException.getChecksumInstance();
                }
            } else {
                int iC = cVarF.c(0);
                if (iC != 0) {
                    int iG2 = this.a.g(iC);
                    return new c[]{cVarF.f(iG2), cVar.f(iG2)};
                }
                throw ChecksumException.getChecksumInstance();
            }
        }
    }
}
