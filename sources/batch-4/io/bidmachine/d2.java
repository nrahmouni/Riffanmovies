package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class d2 implements LazyValue {
    public final /* synthetic */ AdRequest a;

    public /* synthetic */ d2(AdRequest adRequest) {
        this.a = adRequest;
    }

    public final Object get() {
        return BidMachineFetcher.b(this.a);
    }
}
