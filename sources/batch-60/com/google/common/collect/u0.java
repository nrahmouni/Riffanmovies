package com.google.common.collect;

import java.util.function.BiConsumer;
import java.util.function.Function;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class u0 implements BiConsumer {
    public final /* synthetic */ Function a;
    public final /* synthetic */ Function b;

    public /* synthetic */ u0(Function function, Function function2) {
        this.a = function;
        this.b = function2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        i1.h(this.a, this.b, (a2) obj, obj2);
    }
}
