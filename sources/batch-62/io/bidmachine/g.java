package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class g implements LazyValue {
    public final /* synthetic */ AdRequest a;
    public final /* synthetic */ LazyValue b;

    public /* synthetic */ g(AdRequest adRequest, LazyValue lazyValue) {
        this.a = adRequest;
        this.b = lazyValue;
    }

    public final Object get() {
        return AdRequest.h(this.a, this.b);
    }
}
