package lh;

import java.util.Comparator;
import wh.p;

/* JADX INFO: compiled from: Comparisons.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c implements Comparator<Comparable<? super Object>> {
    public static final c a = new c();

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        p.g(comparable, "a");
        p.g(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return d.a;
    }
}
