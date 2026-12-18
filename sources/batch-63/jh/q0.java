package jh;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: _Sets.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class q0 extends p0 {
    public static final <T> Set<T> g(Set<? extends T> set, T t) {
        wh.p.g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(k0.e(set.size()));
        boolean z = false;
        for (T t2 : set) {
            boolean z2 = true;
            if (!z && wh.p.b(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(t2);
            }
        }
        return linkedHashSet;
    }

    public static final <T> Set<T> h(Set<? extends T> set, Iterable<? extends T> iterable) {
        int size;
        wh.p.g(set, "<this>");
        wh.p.g(iterable, "elements");
        Integer numS = t.s(iterable);
        if (numS != null) {
            size = set.size() + numS.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(k0.e(size));
        linkedHashSet.addAll(set);
        x.w(linkedHashSet, iterable);
        return linkedHashSet;
    }

    public static final <T> Set<T> i(Set<? extends T> set, T t) {
        wh.p.g(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(k0.e(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t);
        return linkedHashSet;
    }
}
