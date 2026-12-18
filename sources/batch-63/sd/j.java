package sd;

import io.bidmachine.internal.utils.visibility.VisibilityTrackerImpl;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class j implements LazyValue {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ String c;

    public /* synthetic */ j(float f, float f2, String str) {
        this.a = f;
        this.b = f2;
        this.c = str;
    }

    public final Object get() {
        return VisibilityTrackerImpl.g(this.a, this.b, this.c);
    }
}
