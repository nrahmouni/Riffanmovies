package kotlin.collections;

import ei.j;
import java.util.Iterator;
import java.util.List;
import jh.c0;
import wh.p;

/* JADX INFO: compiled from: SlidingWindow.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class SlidingWindowKt {
    public static final void a(int i, int i2) {
        String str;
        if (i > 0 && i2 > 0) {
            return;
        }
        if (i != i2) {
            str = "Both size " + i + " and step " + i2 + " must be greater than zero.";
        } else {
            str = "size " + i + " must be greater than zero.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public static final <T> Iterator<List<T>> b(Iterator<? extends T> it, int i, int i2, boolean z, boolean z2) {
        p.g(it, "iterator");
        return !it.hasNext() ? c0.a : j.a(new SlidingWindowKt$windowedIterator$1(i, i2, it, z2, z, null));
    }
}
