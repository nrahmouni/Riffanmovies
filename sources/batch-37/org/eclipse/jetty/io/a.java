package org.eclipse.jetty.io;

import ik.h;

/* JADX INFO: compiled from: AbstractBuffers.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class a implements Buffers {
    public final Buffers.Type a;
    public final int b;
    public final Buffers.Type c;
    public final int d;
    public final Buffers.Type e;

    /* JADX INFO: renamed from: org.eclipse.jetty.io.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractBuffers.java */
    public static /* synthetic */ class C0010a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Buffers.Type.values().length];
            a = iArr;
            try {
                iArr[Buffers.Type.BYTE_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Buffers.Type.DIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Buffers.Type.INDIRECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.b;
    }

    public final ik.d h() {
        int i = C0010a.a[this.c.ordinal()];
        if (i == 1) {
            return new h(this.d);
        }
        if (i == 2) {
            return new kk.b(this.d);
        }
        if (i == 3) {
            return new kk.c(this.d);
        }
        throw new IllegalStateException();
    }

    public final ik.d i(int i) {
        int i2 = C0010a.a[this.e.ordinal()];
        if (i2 == 1) {
            return new h(i);
        }
        if (i2 == 2) {
            return new kk.b(i);
        }
        if (i2 == 3) {
            return new kk.c(i);
        }
        throw new IllegalStateException();
    }

    public final ik.d j() {
        int i = C0010a.a[this.a.ordinal()];
        if (i == 1) {
            return new h(this.b);
        }
        if (i == 2) {
            return new kk.b(this.b);
        }
        if (i == 3) {
            return new kk.c(this.b);
        }
        throw new IllegalStateException();
    }

    public a(Buffers.Type type, int i, Buffers.Type type2, int i2, Buffers.Type type3) {
        this.a = type;
        this.b = i;
        this.c = type2;
        this.d = i2;
        this.e = type3;
    }

    public final boolean f(ik.d dVar) {
        if (dVar.b0() != this.d) {
            return false;
        }
        int i = C0010a.a[this.c.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                return dVar instanceof kk.c;
            }
            return dVar instanceof kk.b;
        }
        if (!(dVar instanceof h) || (dVar instanceof kk.c)) {
            return false;
        }
        return true;
    }

    public final boolean g(ik.d dVar) {
        if (dVar.b0() != this.b) {
            return false;
        }
        int i = C0010a.a[this.a.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                return dVar instanceof kk.c;
            }
            return dVar instanceof kk.b;
        }
        if (!(dVar instanceof h) || (dVar instanceof kk.c)) {
            return false;
        }
        return true;
    }
}
