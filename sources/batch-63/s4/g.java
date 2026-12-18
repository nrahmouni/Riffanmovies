package s4;

import e5.k;
import e5.r;
import o3.u;

/* JADX INFO: compiled from: CeaUtil.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class g {
    public static int c(r rVar) {
        int i = 0;
        while (rVar.a() != 0) {
            int iY = rVar.y();
            i += iY;
            if (iY != 255) {
                return i;
            }
        }
        return -1;
    }

    public static void a(long j2, r rVar, u[] uVarArr) {
        int iJ;
        boolean z;
        while (true) {
            boolean z2 = true;
            if (rVar.a() > 1) {
                int iC = c(rVar);
                int iC2 = c(rVar);
                int iC3 = rVar.c() + iC2;
                if (iC2 != -1 && iC2 <= rVar.a()) {
                    if (iC == 4 && iC2 >= 8) {
                        int iY = rVar.y();
                        int iE = rVar.E();
                        if (iE == 49) {
                            iJ = rVar.j();
                        } else {
                            iJ = 0;
                        }
                        int iY2 = rVar.y();
                        if (iE == 47) {
                            rVar.M(1);
                        }
                        if (iY == 181 && ((iE == 49 || iE == 47) && iY2 == 3)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (iE == 49) {
                            if (iJ != 1195456820) {
                                z2 = false;
                            }
                            z &= z2;
                        }
                        if (z) {
                            b(j2, rVar, uVarArr);
                        }
                    }
                } else {
                    k.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                    iC3 = rVar.d();
                }
                rVar.L(iC3);
            } else {
                return;
            }
        }
    }

    public static void b(long j2, r rVar, u[] uVarArr) {
        boolean z;
        int iY = rVar.y();
        if ((iY & 64) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return;
        }
        rVar.M(1);
        int i = (iY & 31) * 3;
        int iC = rVar.c();
        for (u uVar : uVarArr) {
            rVar.L(iC);
            uVar.d(rVar, i);
            uVar.c(j2, 1, i, 0, null);
        }
    }
}
