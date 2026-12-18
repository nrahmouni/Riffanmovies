package bg;

import io.bidmachine.tracking.EventTrackerImpl;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class b implements LazyValue {
    public final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BMError f10b;

    public /* synthetic */ b(int i, BMError bMError) {
        this.a = i;
        this.f10b = bMError;
    }

    public final Object get() {
        return EventTrackerImpl.b(this.a, this.f10b);
    }
}
