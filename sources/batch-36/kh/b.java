package kh;

import java.util.Arrays;
import wh.p;

/* JADX INFO: compiled from: ListBuilder.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public static final <E> E[] a(int i) {
        if (i >= 0) {
            return (E[]) new Object[i];
        }
        throw new IllegalArgumentException("capacity must be non-negative.".toString());
    }

    public static final <T> T[] b(T[] tArr, int i) {
        p.g(tArr, "<this>");
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i);
        p.f(tArr2, "copyOf(...)");
        return tArr2;
    }

    public static final <E> void c(E[] eArr, int i) {
        p.g(eArr, "<this>");
        eArr[i] = null;
    }

    public static final <E> void d(E[] eArr, int i, int i2) {
        p.g(eArr, "<this>");
        while (i < i2) {
            c(eArr, i);
            i++;
        }
    }
}
