package ii;

import android.os.Looper;
import hi.x1;
import java.util.List;
import kotlinx.coroutines.android.HandlerContext;
import mi.s;

/* JADX INFO: compiled from: HandlerDispatcher.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a implements s {
    public int a() {
        return 1073741823;
    }

    public String b() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    public x1 c(List<? extends s> list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new HandlerContext(e.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }
}
