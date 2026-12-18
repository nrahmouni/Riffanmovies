package com.google.common.collect;

import java.lang.Comparable;
import java.util.Set;

/* JADX INFO: compiled from: RangeSet.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface i2<C extends Comparable> {
    Set<Range<C>> asRanges();

    i2<C> complement();

    boolean encloses(Range<C> range);

    boolean isEmpty();

    void removeAll(i2<C> i2Var);

    i2<C> subRangeSet(Range<C> range);
}
