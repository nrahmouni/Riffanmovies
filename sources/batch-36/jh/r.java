package jh;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CollectionsJVM.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class r {
    public static final <T> Object[] a(T[] tArr, boolean z) {
        wh.p.g(tArr, "<this>");
        if (z && wh.p.b(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        wh.p.f(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    public static final <T> T[] c(int i, T[] tArr) {
        wh.p.g(tArr, "array");
        if (i < tArr.length) {
            tArr[i] = null;
        }
        return tArr;
    }

    public static final <T> List<T> b(T t) {
        List<T> listSingletonList = Collections.singletonList(t);
        wh.p.f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }
}
