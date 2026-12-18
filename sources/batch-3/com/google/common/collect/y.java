package com.google.common.collect;

import java.util.function.Supplier;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class y implements Supplier {
    public final /* synthetic */ MultimapBuilder.f a;

    public /* synthetic */ y(MultimapBuilder.f fVar) {
        this.a = fVar;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.a.g();
    }
}
