package com.fyber.inneractive.sdk.protobuf;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class o1 {
    public static final o1 f = new o1(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    public o1() {
        this(0, new int[8], new Object[8], true);
    }

    public static o1 a(o1 o1Var, o1 o1Var2) {
        int i = o1Var.a + o1Var2.a;
        int[] iArrCopyOf = Arrays.copyOf(o1Var.b, i);
        System.arraycopy(o1Var2.b, 0, iArrCopyOf, o1Var.a, o1Var2.a);
        Object[] objArrCopyOf = Arrays.copyOf(o1Var.c, i);
        System.arraycopy(o1Var2.c, 0, objArrCopyOf, o1Var.a, o1Var2.a);
        return new o1(i, iArrCopyOf, objArrCopyOf, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        int i = this.a;
        if (i == o1Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = o1Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = o1Var.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public o1(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final boolean a(int i, w wVar) throws n0 {
        int iT;
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            a(i, Long.valueOf(wVar.l()));
            return true;
        }
        if (i3 == 1) {
            a(i, Long.valueOf(wVar.i()));
            return true;
        }
        if (i3 == 2) {
            a(i, wVar.e());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 == 5) {
                a(i, Integer.valueOf(wVar.h()));
                return true;
            }
            int i4 = o0.a;
            throw new n0();
        }
        o1 o1Var = new o1();
        do {
            iT = wVar.t();
            if (iT == 0) {
                break;
            }
        } while (o1Var.a(iT, wVar));
        wVar.a((i2 << 3) | 4);
        a(i, o1Var);
        return true;
    }

    public final void a(int i, Object obj) {
        if (this.e) {
            int i2 = this.a;
            int[] iArr = this.b;
            if (i2 == iArr.length) {
                int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
                this.b = Arrays.copyOf(iArr, i3);
                this.c = Arrays.copyOf(this.c, i3);
            }
            int[] iArr2 = this.b;
            int i4 = this.a;
            iArr2[i4] = i;
            this.c[i4] = obj;
            this.a = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void a(C c) {
        if (this.a == 0) {
            return;
        }
        c.getClass();
        for (int i = 0; i < this.a; i++) {
            int i2 = this.b[i];
            Object obj = this.c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                c.a.b(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                c.a.a(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                c.a.a(i3, (s) obj);
            } else if (i4 == 3) {
                c.a.c(i3, 3);
                ((o1) obj).a(c);
                c.a.c(i3, 4);
            } else if (i4 == 5) {
                c.a.a(i3, ((Integer) obj).intValue());
            } else {
                int i5 = o0.a;
                throw new RuntimeException(new n0());
            }
        }
    }

    public final int a() {
        int iB;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 == 0) {
                iB = B.b(i4) + B.a(((Long) this.c[i2]).longValue());
            } else if (i5 == 1) {
                ((Long) this.c[i2]).getClass();
                iB = B.b(i4) + 8;
            } else if (i5 != 2) {
                if (i5 == 3) {
                    iA = ((o1) this.c[i2]).a() + (B.b(i4) * 2) + iA;
                } else if (i5 == 5) {
                    ((Integer) this.c[i2]).getClass();
                    iB = B.b(i4) + 4;
                } else {
                    int i6 = o0.a;
                    throw new IllegalStateException(new n0());
                }
            } else {
                iB = B.a((s) this.c[i2]) + B.b(i4);
            }
            iA = iB + iA;
        }
        this.d = iA;
        return iA;
    }
}
