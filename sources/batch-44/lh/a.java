package lh;

import java.util.Comparator;
import wh.p;

/* JADX INFO: compiled from: Comparisons.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class a {
    public static final <T extends Comparable<?>> int a(T t, T t3) {
        if (t == t3) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t3 == null) {
            return 1;
        }
        return t.compareTo(t3);
    }

    public static final <T extends Comparable<? super T>> Comparator<T> b() {
        c cVar = c.a;
        p.e(cVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return cVar;
    }
}
