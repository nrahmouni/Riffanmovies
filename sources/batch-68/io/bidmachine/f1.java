package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class f1 implements LazyValue {
    public final /* synthetic */ String a;
    public final /* synthetic */ List b;

    public /* synthetic */ f1(String str, List list) {
        this.a = str;
        this.b = list;
    }

    public final Object get() {
        return BidMachine.e(this.a, this.b);
    }
}
