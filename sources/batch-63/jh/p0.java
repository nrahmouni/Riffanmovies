package jh;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: Sets.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class p0 extends o0 {
    public static final <T> Set<T> b() {
        return EmptySet.INSTANCE;
    }

    public static final <T> HashSet<T> c(T... tArr) {
        wh.p.g(tArr, "elements");
        return (HashSet) n.V(tArr, new HashSet(k0.e(tArr.length)));
    }

    public static final <T> Set<T> d(T... tArr) {
        wh.p.g(tArr, "elements");
        return (Set) n.V(tArr, new LinkedHashSet(k0.e(tArr.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Set<T> e(Set<? extends T> set) {
        wh.p.g(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : o0.a(set.iterator().next());
        }
        return b();
    }

    public static final <T> Set<T> f(T... tArr) {
        wh.p.g(tArr, "elements");
        return n.a0(tArr);
    }
}
