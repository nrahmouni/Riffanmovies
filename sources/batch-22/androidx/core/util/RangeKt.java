package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Range;
import androidx.annotation.RequiresApi;
import wh.p;

/* JADX INFO: compiled from: Range.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class RangeKt {
    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> plus(Range<T> range, T t) {
        p.g(range, "<this>");
        p.g(t, "value");
        Range<T> rangeExtend = range.extend(t);
        p.f(rangeExtend, "extend(value)");
        return rangeExtend;
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> and(Range<T> range, Range<T> range2) {
        p.g(range, "<this>");
        p.g(range2, "other");
        Range<T> rangeIntersect = range.intersect(range2);
        p.f(rangeIntersect, "intersect(other)");
        return rangeIntersect;
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> plus(Range<T> range, Range<T> range2) {
        p.g(range, "<this>");
        p.g(range2, "other");
        Range<T> rangeExtend = range.extend(range2);
        p.f(rangeExtend, "extend(other)");
        return rangeExtend;
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> rangeTo(T t, T t2) {
        p.g(t, "<this>");
        p.g(t2, "that");
        return new Range<>(t, t2);
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> ci.d<T> toClosedRange(final Range<T> range) {
        p.g(range, "<this>");
        return (ci.d<T>) new ci.d<T>() { // from class: androidx.core.util.RangeKt.toClosedRange.1
            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            public Comparable getEndInclusive() {
                return range.getUpper();
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            public Comparable getStart() {
                return range.getLower();
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)Z */
            public boolean contains(Comparable comparable) {
                return ci.d.a.a(this, comparable);
            }

            public boolean isEmpty() {
                return ci.d.a.b(this);
            }
        };
    }

    @RequiresApi(21)
    public static final <T extends Comparable<? super T>> Range<T> toRange(ci.d<T> dVar) {
        p.g(dVar, "<this>");
        return new Range<>(dVar.getStart(), dVar.getEndInclusive());
    }
}
