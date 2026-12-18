package o6;

import w5.j;

/* JADX INFO: compiled from: DetectionResultRowIndicatorColumn.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g extends f {
    public final boolean c;

    public final void l(d[] dVarArr, a aVar) {
        for (int i = 0; i < dVarArr.length; i++) {
            d dVar = dVarArr[i];
            if (dVar != null) {
                int iE = dVar.e() % 30;
                int iC = dVar.c();
                if (iC > aVar.c()) {
                    dVarArr[i] = null;
                } else {
                    if (!this.c) {
                        iC += 2;
                    }
                    int i2 = iC % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && iE + 1 != aVar.a()) {
                                dVarArr[i] = null;
                            }
                        } else if (iE / 3 != aVar.b() || iE % 3 != aVar.d()) {
                            dVarArr[i] = null;
                        }
                    } else if ((iE * 3) + 1 != aVar.e()) {
                        dVarArr[i] = null;
                    }
                }
            }
        }
    }

    public boolean k() {
        return this.c;
    }

    @Override // o6.f
    public String toString() {
        return "IsLeft: " + this.c + '\n' + super.toString();
    }

    public g(c cVar, boolean z) {
        super(cVar);
        this.c = z;
    }

    public void g(a aVar) {
        j jVarI;
        j jVarC;
        boolean z;
        d[] dVarArrD = d();
        m();
        l(dVarArrD, aVar);
        c cVarA = a();
        if (this.c) {
            jVarI = cVarA.h();
        } else {
            jVarI = cVarA.i();
        }
        if (this.c) {
            jVarC = cVarA.b();
        } else {
            jVarC = cVarA.c();
        }
        int iE = e((int) jVarC.d());
        int iC = -1;
        int i = 0;
        int iMax = 1;
        for (int iE2 = e((int) jVarI.d()); iE2 < iE; iE2++) {
            d dVar = dVarArrD[iE2];
            if (dVar != null) {
                int iC2 = dVar.c() - iC;
                if (iC2 == 0) {
                    i++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i);
                        iC = dVar.c();
                    } else if (iC2 >= 0 && dVar.c() < aVar.c() && iC2 <= iE2) {
                        if (iMax > 2) {
                            iC2 *= iMax - 2;
                        }
                        if (iC2 >= iE2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        for (int i2 = 1; i2 <= iC2 && !z; i2++) {
                            if (dVarArrD[iE2 - i2] != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            dVarArrD[iE2] = null;
                        } else {
                            iC = dVar.c();
                        }
                    } else {
                        dVarArrD[iE2] = null;
                    }
                    i = 1;
                }
            }
        }
    }

    public final void h(a aVar) {
        j jVarI;
        j jVarC;
        c cVarA = a();
        if (this.c) {
            jVarI = cVarA.h();
        } else {
            jVarI = cVarA.i();
        }
        if (this.c) {
            jVarC = cVarA.b();
        } else {
            jVarC = cVarA.c();
        }
        int iE = e((int) jVarC.d());
        d[] dVarArrD = d();
        int iC = -1;
        int i = 0;
        int iMax = 1;
        for (int iE2 = e((int) jVarI.d()); iE2 < iE; iE2++) {
            d dVar = dVarArrD[iE2];
            if (dVar != null) {
                dVar.j();
                int iC2 = dVar.c() - iC;
                if (iC2 == 0) {
                    i++;
                } else {
                    if (iC2 == 1) {
                        iMax = Math.max(iMax, i);
                        iC = dVar.c();
                    } else if (dVar.c() >= aVar.c()) {
                        dVarArrD[iE2] = null;
                    } else {
                        iC = dVar.c();
                    }
                    i = 1;
                }
            }
        }
    }

    public a i() {
        d[] dVarArrD = d();
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (d dVar : dVarArrD) {
            if (dVar != null) {
                dVar.j();
                int iE = dVar.e() % 30;
                int iC = dVar.c();
                if (!this.c) {
                    iC += 2;
                }
                int i = iC % 3;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            bVar.b(iE + 1);
                        }
                    } else {
                        bVar4.b(iE / 3);
                        bVar3.b(iE % 3);
                    }
                } else {
                    bVar2.b((iE * 3) + 1);
                }
            }
        }
        if (bVar.a().length != 0 && bVar2.a().length != 0 && bVar3.a().length != 0 && bVar4.a().length != 0 && bVar.a()[0] > 0 && bVar2.a()[0] + bVar3.a()[0] >= 3 && bVar2.a()[0] + bVar3.a()[0] <= 90) {
            a aVar = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0]);
            l(dVarArrD, aVar);
            return aVar;
        }
        return null;
    }

    public int[] j() {
        int iC;
        a aVarI = i();
        if (aVarI == null) {
            return null;
        }
        h(aVarI);
        int iC2 = aVarI.c();
        int[] iArr = new int[iC2];
        for (d dVar : d()) {
            if (dVar != null && (iC = dVar.c()) < iC2) {
                iArr[iC] = iArr[iC] + 1;
            }
        }
        return iArr;
    }

    public final void m() {
        for (d dVar : d()) {
            if (dVar != null) {
                dVar.j();
            }
        }
    }
}
