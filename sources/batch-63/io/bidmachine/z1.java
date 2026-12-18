package io.bidmachine;

import io.bidmachine.utils.BMError;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class z1 implements LazyValue {
    public final /* synthetic */ int a;
    public final /* synthetic */ BMError b;

    public /* synthetic */ z1(int i, BMError bMError) {
        this.a = i;
        this.b = bMError;
    }

    public final Object get() {
        return a2.a(this.a, this.b);
    }
}
