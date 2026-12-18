package sd;

import io.bidmachine.internal.utils.visibility.VisibilityTrackerImpl;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class l implements LazyValue {
    public final /* synthetic */ String a;

    public /* synthetic */ l(String str) {
        this.a = str;
    }

    public final Object get() {
        return VisibilityTrackerImpl.i(this.a);
    }
}
