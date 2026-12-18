package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class q1 implements LazyValue {
    public final /* synthetic */ BidMachineAd a;
    public final /* synthetic */ String b;

    public /* synthetic */ q1(BidMachineAd bidMachineAd, String str) {
        this.a = bidMachineAd;
        this.b = str;
    }

    public final Object get() {
        return BidMachineAd.a(this.a, this.b);
    }
}
