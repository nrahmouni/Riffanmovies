package sd;

import io.bidmachine.internal.utils.visibility.VisibilityTrackerImpl;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c implements LazyValue {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;

    public /* synthetic */ c(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final Object get() {
        return VisibilityTrackerImpl.j(this.a, this.b);
    }
}
