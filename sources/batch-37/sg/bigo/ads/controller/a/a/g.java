package sg.bigo.ads.controller.a.a;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.r;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class g {
    public static final long c = r.a.a(30);

    @Nullable
    public static <T extends a> T a(List<T> list) {
        if (k.a(list)) {
            return null;
        }
        T t3 = (T) k.a(list);
        if (t3 != null) {
            t3.d = false;
        }
        return t3;
    }

    public abstract sg.bigo.ads.controller.a.k a(String str);

    public void a(boolean z) {
    }

    @NonNull
    public String toString() {
        return super.toString();
    }
}
