package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class i1 implements LazyValue {
    public final /* synthetic */ boolean a;

    public /* synthetic */ i1(boolean z) {
        this.a = z;
    }

    public final Object get() {
        return BidMachine.f(this.a);
    }
}
