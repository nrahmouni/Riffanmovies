package jh;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: _ArraysJvm.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class l extends k {

    /* JADX INFO: compiled from: _ArraysJvm.kt */
    public static final class a extends d<Byte> implements RandomAccess {
        public final /* synthetic */ byte[] a;

        public a(byte[] bArr) {
            this.a = bArr;
        }

        @Override // jh.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Byte) {
                return f(((Number) obj).byteValue());
            }
            return false;
        }

        public boolean f(byte b) {
            return n.r(this.a, b);
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: g, reason: from bridge method before code generation */
        public Byte get(int i) {
            return Byte.valueOf(this.a[i]);
        }

        @Override // jh.b
        public int getSize() {
            return this.a.length;
        }

        public int h(byte b) {
            return n.G(this.a, b);
        }

        public int i(byte b) {
            return n.P(this.a, b);
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Byte) {
                return h(((Number) obj).byteValue());
            }
            return -1;
        }

        @Override // jh.b, java.util.Collection
        public boolean isEmpty() {
            return this.a.length == 0;
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Byte) {
                return i(((Number) obj).byteValue());
            }
            return -1;
        }
    }

    public static final List<Byte> c(byte[] bArr) {
        wh.p.g(bArr, "<this>");
        return new a(bArr);
    }

    public static final <T> List<T> d(T[] tArr) {
        wh.p.g(tArr, "<this>");
        List<T> listA = o.a(tArr);
        wh.p.f(listA, "asList(...)");
        return listA;
    }

    public static final byte[] e(byte[] bArr, byte[] bArr2, int i, int i2, int i3) {
        wh.p.g(bArr, "<this>");
        wh.p.g(bArr2, "destination");
        System.arraycopy(bArr, i2, bArr2, i, i3 - i2);
        return bArr2;
    }

    public static final <T> T[] f(T[] tArr, T[] tArr2, int i, int i2, int i3) {
        wh.p.g(tArr, "<this>");
        wh.p.g(tArr2, "destination");
        System.arraycopy(tArr, i2, tArr2, i, i3 - i2);
        return tArr2;
    }

    public static /* synthetic */ byte[] g(byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i = 0;
        }
        if ((i5 & 4) != 0) {
            i2 = 0;
        }
        if ((i5 & 8) != 0) {
            i3 = bArr.length;
        }
        return e(bArr, bArr2, i, i2, i3);
    }

    public static /* synthetic */ Object[] h(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i = 0;
        }
        if ((i5 & 4) != 0) {
            i2 = 0;
        }
        if ((i5 & 8) != 0) {
            i3 = objArr.length;
        }
        return f(objArr, objArr2, i, i2, i3);
    }

    public static final byte[] i(byte[] bArr, int i, int i2) {
        wh.p.g(bArr, "<this>");
        j.b(i2, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2);
        wh.p.f(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static final <T> T[] j(T[] tArr, int i, int i2) {
        wh.p.g(tArr, "<this>");
        j.b(i2, tArr.length);
        T[] tArr2 = (T[]) Arrays.copyOfRange(tArr, i, i2);
        wh.p.f(tArr2, "copyOfRange(...)");
        return tArr2;
    }

    public static final void k(int[] iArr, int i, int i2, int i3) {
        wh.p.g(iArr, "<this>");
        Arrays.fill(iArr, i2, i3, i);
    }

    public static final <T> void l(T[] tArr, T t, int i, int i2) {
        wh.p.g(tArr, "<this>");
        Arrays.fill(tArr, i, i2, t);
    }

    public static /* synthetic */ void m(int[] iArr, int i, int i2, int i3, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = iArr.length;
        }
        k(iArr, i, i2, i3);
    }

    public static /* synthetic */ void n(Object[] objArr, Object obj, int i, int i2, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = objArr.length;
        }
        l(objArr, obj, i, i2);
    }

    public static final <T> void o(T[] tArr) {
        wh.p.g(tArr, "<this>");
        if (tArr.length > 1) {
            Arrays.sort(tArr);
        }
    }

    public static final <T> void p(T[] tArr, Comparator<? super T> comparator) {
        wh.p.g(tArr, "<this>");
        wh.p.g(comparator, "comparator");
        if (tArr.length > 1) {
            Arrays.sort(tArr, comparator);
        }
    }
}
