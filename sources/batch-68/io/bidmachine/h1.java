package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class h1 implements LazyValue {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;

    public /* synthetic */ h1(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final Object get() {
        return BidMachine.a(this.a, this.b);
    }
}
