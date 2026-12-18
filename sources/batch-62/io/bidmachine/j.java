package io.bidmachine;

import io.bidmachine.utils.BMError;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class j implements LazyValue {
    public final /* synthetic */ BMError a;

    public /* synthetic */ j(BMError bMError) {
        this.a = bMError;
    }

    public final Object get() {
        return AdRequest.c(this.a);
    }
}
