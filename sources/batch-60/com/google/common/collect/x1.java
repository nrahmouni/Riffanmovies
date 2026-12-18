package com.google.common.collect;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class x1 implements Comparator {
    public final /* synthetic */ Comparator a;

    public /* synthetic */ x1(Comparator comparator) {
        this.a = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ImmutableSortedMap.a(this.a, (Map.Entry) obj, (Map.Entry) obj2);
    }
}
