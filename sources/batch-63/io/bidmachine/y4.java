package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class y4 implements LazyValue {
    public final /* synthetic */ NetworkAdapter a;

    public /* synthetic */ y4(NetworkAdapter networkAdapter) {
        this.a = networkAdapter;
    }

    public final Object get() {
        return NetworkRegistry.b.c(this.a);
    }
}
