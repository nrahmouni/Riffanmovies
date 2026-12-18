package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class x4 implements LazyValue {
    public final /* synthetic */ String a;

    public /* synthetic */ x4(String str) {
        this.a = str;
    }

    public final Object get() {
        return NetworkRegistry.b.a(this.a);
    }
}
