package io.bidmachine;

import io.bidmachine.utils.lazy.LazyValue;
import java.net.URLConnection;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class x0 implements LazyValue {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ URLConnection b;

    public /* synthetic */ x0(Throwable th, URLConnection uRLConnection) {
        this.a = th;
        this.b = uRLConnection;
    }

    public final Object get() {
        return ApiRequest.a(this.a, this.b);
    }
}
