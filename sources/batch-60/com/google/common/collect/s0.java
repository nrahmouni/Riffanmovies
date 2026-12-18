package com.google.common.collect;

import java.util.Comparator;
import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class s0 implements Supplier {
    public final /* synthetic */ Comparator a;

    public /* synthetic */ s0(Comparator comparator) {
        this.a = comparator;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return i1.p(this.a);
    }
}
