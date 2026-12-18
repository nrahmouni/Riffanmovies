package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class k1 implements LazyValue {
    public final /* synthetic */ Boolean a;

    public /* synthetic */ k1(Boolean bool) {
        this.a = bool;
    }

    public final Object get() {
        return BidMachine.g(this.a);
    }
}
