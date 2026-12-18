package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class h implements LazyValue {
    public final /* synthetic */ String a;
    public final /* synthetic */ Double b;

    public /* synthetic */ h(String str, Double d) {
        this.a = str;
        this.b = d;
    }

    public final Object get() {
        return AdRequest.b(this.a, this.b);
    }
}
