package io.bidmachine;

import android.content.Context;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class w2 implements LazyValue {
    public final /* synthetic */ Context a;

    public /* synthetic */ w2(Context context) {
        this.a = context;
    }

    public final Object get() {
        return BuildInfo.a(this.a);
    }
}
