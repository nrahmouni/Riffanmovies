package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class c2 implements LazyValue {
    public final /* synthetic */ String a;

    public /* synthetic */ c2(String str) {
        this.a = str;
    }

    public final Object get() {
        return BidMachineFetcher.a(this.a);
    }
}
