package jh;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: compiled from: _Arrays.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class n extends l {
    public static final <T> T A(T[] tArr) {
        wh.p.g(tArr, "<this>");
        if (tArr.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return tArr[0];
    }

    public static final <T> T B(T[] tArr) {
        wh.p.g(tArr, "<this>");
        if (tArr.length == 0) {
            return null;
        }
        return tArr[0];
    }

    public static final int C(int[] iArr) {
        wh.p.g(iArr, "<this>");
        return iArr.length - 1;
    }

    public static final int D(long[] jArr) {
        wh.p.g(jArr, "<this>");
        return jArr.length - 1;
    }

    public static final <T> int E(T[] tArr) {
        wh.p.g(tArr, "<this>");
        return tArr.length - 1;
    }

    public static final <T> T F(T[] tArr, int i) {
        wh.p.g(tArr, "<this>");
        boolean z = false;
        if (i >= 0 && i < tArr.length) {
            z = true;
        }
        if (z) {
            return tArr[i];
        }
        return null;
    }

    public static final int G(byte[] bArr, byte b) {
        wh.p.g(bArr, "<this>");
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            if (b == bArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final int H(char[] cArr, char c) {
        wh.p.g(cArr, "<this>");
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            if (c == cArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final int I(int[] iArr, int i) {
        wh.p.g(iArr, "<this>");
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (i == iArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public static final int J(long[] jArr, long j2) {
        wh.p.g(jArr, "<this>");
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            if (j2 == jArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final <T> int K(T[] tArr, T t) {
        wh.p.g(tArr, "<this>");
        int i = 0;
        if (t == null) {
            int length = tArr.length;
            while (i < length) {
                if (tArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = tArr.length;
        while (i < length2) {
            if (wh.p.b(t, tArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final int L(short[] sArr, short s) {
        wh.p.g(sArr, "<this>");
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            if (s == sArr[i]) {
                return i;
            }
        }
        return -1;
    }

    public static final <T, A extends Appendable> A M(T[] tArr, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vh.l<? super T, ? extends CharSequence> lVar) throws IOException {
        wh.p.g(tArr, "<this>");
        wh.p.g(a, "buffer");
        wh.p.g(charSequence, "separator");
        wh.p.g(charSequence2, "prefix");
        wh.p.g(charSequence3, "postfix");
        wh.p.g(charSequence4, "truncated");
        a.append(charSequence2);
        int i2 = 0;
        for (T t : tArr) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            fi.o.a(a, t, lVar);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final <T> String N(T[] tArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vh.l<? super T, ? extends CharSequence> lVar) {
        wh.p.g(tArr, "<this>");
        wh.p.g(charSequence, "separator");
        wh.p.g(charSequence2, "prefix");
        wh.p.g(charSequence3, "postfix");
        wh.p.g(charSequence4, "truncated");
        return ((StringBuilder) M(tArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, lVar)).toString();
    }

    public static /* synthetic */ String O(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, vh.l lVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            lVar = null;
        }
        return N(objArr, charSequence, charSequence5, charSequence6, i3, charSequence7, lVar);
    }

    public static final int P(byte[] bArr, byte b) {
        wh.p.g(bArr, "<this>");
        int length = bArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (b == bArr[length]) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static final char Q(char[] cArr) {
        wh.p.g(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static final <T> T R(T[] tArr) {
        wh.p.g(tArr, "<this>");
        if (tArr.length == 1) {
            return tArr[0];
        }
        return null;
    }

    public static final List<Byte> S(byte[] bArr, ci.g gVar) {
        wh.p.g(bArr, "<this>");
        wh.p.g(gVar, "indices");
        return gVar.isEmpty() ? s.h() : l.c(l.i(bArr, gVar.m().intValue(), gVar.l().intValue() + 1));
    }

    public static final float T(float[] fArr) {
        wh.p.g(fArr, "<this>");
        float f = 0.0f;
        for (float f2 : fArr) {
            f += f2;
        }
        return f;
    }

    public static final <T> List<T> U(T[] tArr, int i) {
        wh.p.g(tArr, "<this>");
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return s.h();
        }
        int length = tArr.length;
        if (i >= length) {
            return X(tArr);
        }
        if (i == 1) {
            return r.b(tArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = length - i; i2 < length; i2++) {
            arrayList.add(tArr[i2]);
        }
        return arrayList;
    }

    public static final <T, C extends Collection<? super T>> C V(T[] tArr, C c) {
        wh.p.g(tArr, "<this>");
        wh.p.g(c, "destination");
        for (T t : tArr) {
            c.add(t);
        }
        return c;
    }

    public static final <T> HashSet<T> W(T[] tArr) {
        wh.p.g(tArr, "<this>");
        return (HashSet) V(tArr, new HashSet(k0.e(tArr.length)));
    }

    public static final <T> List<T> X(T[] tArr) {
        wh.p.g(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? Z(tArr) : r.b(tArr[0]);
        }
        return s.h();
    }

    public static final List<Integer> Y(int[] iArr) {
        wh.p.g(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(Integer.valueOf(i));
        }
        return arrayList;
    }

    public static final <T> List<T> Z(T[] tArr) {
        wh.p.g(tArr, "<this>");
        return new ArrayList(s.e(tArr));
    }

    public static final <T> Set<T> a0(T[] tArr) {
        wh.p.g(tArr, "<this>");
        int length = tArr.length;
        if (length != 0) {
            return length != 1 ? (Set) V(tArr, new LinkedHashSet(k0.e(tArr.length))) : o0.a(tArr[0]);
        }
        return p0.b();
    }

    public static final <T> Iterable<d0<T>> b0(final T[] tArr) {
        wh.p.g(tArr, "<this>");
        return new e0(new vh.a() { // from class: jh.m
            public final Object invoke() {
                return n.c0(tArr);
            }
        });
    }

    public static final boolean r(byte[] bArr, byte b) {
        wh.p.g(bArr, "<this>");
        return G(bArr, b) >= 0;
    }

    public static final boolean s(char[] cArr, char c) {
        wh.p.g(cArr, "<this>");
        return H(cArr, c) >= 0;
    }

    public static final boolean t(int[] iArr, int i) {
        wh.p.g(iArr, "<this>");
        return I(iArr, i) >= 0;
    }

    public static final boolean u(long[] jArr, long j2) {
        wh.p.g(jArr, "<this>");
        return J(jArr, j2) >= 0;
    }

    public static final <T> boolean v(T[] tArr, T t) {
        wh.p.g(tArr, "<this>");
        return K(tArr, t) >= 0;
    }

    public static final boolean w(short[] sArr, short s) {
        wh.p.g(sArr, "<this>");
        return L(sArr, s) >= 0;
    }

    public static final <T> List<T> x(T[] tArr, int i) {
        wh.p.g(tArr, "<this>");
        if (i >= 0) {
            return U(tArr, ci.i.b(tArr.length - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    public static final <T> List<T> y(T[] tArr) {
        wh.p.g(tArr, "<this>");
        return (List) z(tArr, new ArrayList());
    }

    public static final <C extends Collection<? super T>, T> C z(T[] tArr, C c) {
        wh.p.g(tArr, "<this>");
        wh.p.g(c, "destination");
        for (T t : tArr) {
            if (t != null) {
                c.add(t);
            }
        }
        return c;
    }

    public static final Iterator c0(Object[] objArr) {
        return wh.b.a(objArr);
    }
}
