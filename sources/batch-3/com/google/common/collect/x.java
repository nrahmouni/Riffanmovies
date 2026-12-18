package com.google.common.collect;

import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class x implements Function {
    public final /* synthetic */ Function a;

    public /* synthetic */ x(Function function) {
        this.a = function;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return i1.k(this.a, obj);
    }
}
