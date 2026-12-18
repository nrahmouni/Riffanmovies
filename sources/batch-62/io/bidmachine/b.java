package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements LazyValue {
    public final /* synthetic */ NetworkConfig a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(NetworkConfig networkConfig, String str) {
        this.a = networkConfig;
        this.b = str;
    }

    public final Object get() {
        return AdRequest.i(this.a, this.b);
    }
}
