package kj;

import android.text.TextUtils;
import ej.c;
import ej.l;
import fj.f;
import fj.g;

/* JADX INFO: compiled from: DanmakuUtils.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class a {
    public static boolean b(int i, int i2, float[] fArr, float[] fArr2) {
        if (i != i2) {
            return false;
        }
        if (i == 1) {
            return fArr2[0] < fArr[2];
        }
        return i == 6 && fArr2[2] > fArr[0];
    }

    public static int f(int i, int i2, int i3) {
        return i * i2 * i3;
    }

    public static final boolean g(c cVar, c cVar2) {
        if (cVar == cVar2) {
            return false;
        }
        CharSequence charSequence = cVar.c;
        CharSequence charSequence2 = cVar2.c;
        if (charSequence == charSequence2) {
            return true;
        }
        return charSequence != null && charSequence.equals(charSequence2);
    }

    public static f a(c cVar, l lVar, f fVar, int i) {
        if (fVar == null) {
            fVar = new f();
        }
        fVar.i((int) Math.ceil(cVar.o), (int) Math.ceil(cVar.p), lVar.f(), false, i);
        g gVarJ = fVar.j();
        if (gVarJ != null) {
            ((ej.a) lVar).s(cVar, gVarJ.a, 0.0f, 0.0f, true);
            if (lVar.isHardwareAccelerated()) {
                gVarJ.e(lVar.getWidth(), lVar.getHeight(), lVar.p(), lVar.k());
            }
        }
        return fVar;
    }

    public static final int d(c cVar, c cVar2) {
        if (cVar == cVar2) {
            return 0;
        }
        if (cVar == null) {
            return -1;
        }
        if (cVar2 == null) {
            return 1;
        }
        long j2 = cVar.j() - cVar2.j();
        if (j2 > 0) {
            return 1;
        }
        if (j2 < 0) {
            return -1;
        }
        int i = cVar.r - cVar2.r;
        if (i != 0) {
            return i < 0 ? -1 : 1;
        }
        return cVar.hashCode() - cVar.hashCode();
    }

    public static void e(c cVar, CharSequence charSequence) {
        cVar.c = charSequence;
        if (TextUtils.isEmpty(charSequence) || !charSequence.toString().contains("/n")) {
            return;
        }
        String[] strArrSplit = String.valueOf(cVar.c).split("/n", -1);
        if (strArrSplit.length > 1) {
            cVar.d = strArrSplit;
        }
    }

    public static boolean c(l lVar, c cVar, c cVar2, long j2) {
        float[] fArrH = cVar.h(lVar, j2);
        float[] fArrH2 = cVar2.h(lVar, j2);
        if (fArrH != null && fArrH2 != null) {
            return b(cVar.getType(), cVar2.getType(), fArrH, fArrH2);
        }
        return false;
    }

    public static boolean h(l lVar, c cVar, c cVar2, long j2, long j4) {
        int type = cVar.getType();
        if (type != cVar2.getType() || cVar.r()) {
            return false;
        }
        long jB = cVar2.b() - cVar.b();
        if (jB <= 0) {
            return true;
        }
        if (Math.abs(jB) >= j2 || cVar.v() || cVar2.v()) {
            return false;
        }
        if (type == 5 || type == 4) {
            return true;
        }
        if (!c(lVar, cVar, cVar2, j4) && !c(lVar, cVar, cVar2, cVar.b() + cVar.f())) {
            return false;
        }
        return true;
    }
}
