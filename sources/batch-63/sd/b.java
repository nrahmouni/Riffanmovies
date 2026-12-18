package sd;

import android.view.View;
import io.bidmachine.internal.utils.visibility.VisibilityTrackerImpl;
import io.bidmachine.utils.lazy.LazyValue;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements LazyValue {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ String c;
    public final /* synthetic */ View d;

    public /* synthetic */ b(float f, float f2, String str, View view) {
        this.a = f;
        this.b = f2;
        this.c = str;
        this.d = view;
    }

    public final Object get() {
        return VisibilityTrackerImpl.a(this.a, this.b, this.c, this.d);
    }
}
