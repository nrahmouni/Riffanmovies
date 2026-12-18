package fi;

import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: UStrings.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class i0 {
    public static final byte a(String str) {
        wh.p.g(str, "<this>");
        ih.j jVarB = b(str);
        if (jVarB != null) {
            return jVarB.f();
        }
        x.p(str);
        throw new KotlinNothingValueException();
    }

    public static final ih.j b(String str) {
        wh.p.g(str, "<this>");
        return c(str, 10);
    }

    public static final ih.j c(String str, int i) {
        wh.p.g(str, "<this>");
        ih.l lVarF = f(str, i);
        if (lVarF == null) {
            return null;
        }
        int iF = lVarF.f();
        if (e0.a(iF, ih.l.b(255)) > 0) {
            return null;
        }
        return ih.j.a(ih.j.b((byte) iF));
    }

    public static final int d(String str) {
        wh.p.g(str, "<this>");
        ih.l lVarE = e(str);
        if (lVarE != null) {
            return lVarE.f();
        }
        x.p(str);
        throw new KotlinNothingValueException();
    }

    public static final ih.l e(String str) {
        wh.p.g(str, "<this>");
        return f(str, 10);
    }

    public static final ih.l f(String str, int i) {
        wh.p.g(str, "<this>");
        a.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i2 = 0;
        char cCharAt = str.charAt(0);
        int i3 = 1;
        if (wh.p.i(cCharAt, 48) >= 0) {
            i3 = 0;
        } else if (length == 1 || cCharAt != '+') {
            return null;
        }
        int iB = ih.l.b(i);
        int iA = 119304647;
        while (i3 < length) {
            int iB2 = a.b(str.charAt(i3), i);
            if (iB2 < 0) {
                return null;
            }
            if (e0.a(i2, iA) > 0) {
                if (iA == 119304647) {
                    iA = h0.a(-1, iB);
                    if (e0.a(i2, iA) > 0) {
                    }
                }
                return null;
            }
            int iB3 = ih.l.b(i2 * iB);
            int iB4 = ih.l.b(ih.l.b(iB2) + iB3);
            if (e0.a(iB4, iB3) < 0) {
                return null;
            }
            i3++;
            i2 = iB4;
        }
        return ih.l.a(i2);
    }

    public static final long g(String str) {
        wh.p.g(str, "<this>");
        ih.n nVarH = h(str);
        if (nVarH != null) {
            return nVarH.f();
        }
        x.p(str);
        throw new KotlinNothingValueException();
    }

    public static final ih.n h(String str) {
        wh.p.g(str, "<this>");
        return i(str, 10);
    }

    public static final ih.n i(String str, int i) {
        wh.p.g(str, "<this>");
        a.a(i);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        long j = -1;
        int i2 = 0;
        char cCharAt = str.charAt(0);
        if (wh.p.i(cCharAt, 48) < 0) {
            if (length == 1 || cCharAt != '+') {
                return null;
            }
            i2 = 1;
        }
        long jB = ih.n.b(i);
        long j2 = 0;
        long jA = 512409557603043100L;
        while (i2 < length) {
            int iB = a.b(str.charAt(i2), i);
            if (iB < 0) {
                return null;
            }
            if (f0.a(j2, jA) > 0) {
                if (jA == 512409557603043100L) {
                    jA = g0.a(j, jB);
                    if (f0.a(j2, jA) > 0) {
                    }
                }
                return null;
            }
            long jB2 = ih.n.b(j2 * jB);
            long jB3 = ih.n.b(ih.n.b(((long) ih.l.b(iB)) & 4294967295L) + jB2);
            if (f0.a(jB3, jB2) < 0) {
                return null;
            }
            i2++;
            j2 = jB3;
            j = -1;
        }
        return ih.n.a(j2);
    }

    public static final short j(String str) {
        wh.p.g(str, "<this>");
        ih.q qVarK = k(str);
        if (qVarK != null) {
            return qVarK.f();
        }
        x.p(str);
        throw new KotlinNothingValueException();
    }

    public static final ih.q k(String str) {
        wh.p.g(str, "<this>");
        return l(str, 10);
    }

    public static final ih.q l(String str, int i) {
        wh.p.g(str, "<this>");
        ih.l lVarF = f(str, i);
        if (lVarF == null) {
            return null;
        }
        int iF = lVarF.f();
        if (e0.a(iF, ih.l.b(65535)) > 0) {
            return null;
        }
        return ih.q.a(ih.q.b((short) iF));
    }
}
