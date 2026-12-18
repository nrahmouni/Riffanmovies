package aj;

import android.content.Context;
import com.yk.e.inf.IComCallback;
import com.yk.e.pl.PreloadManager;
import com.yk.e.util.MainPreloadService;
import java.util.Timer;

/* JADX INFO: compiled from: MainPreloadService.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class x implements IComCallback {
    public final /* synthetic */ Context a;
    public final /* synthetic */ MainPreloadService b;

    public x(MainPreloadService mainPreloadService, Context context) {
        this.b = mainPreloadService;
        this.a = context;
    }

    public final void onFailed(int i, String str) {
        MainPreloadService mainPreloadService = this.b;
        Timer timer = MainPreloadService.IL1Iii;
        mainPreloadService.getClass();
        MainPreloadService.IL1Iii("reqTimer failed, msg = " + str);
    }

    public final void onSuccess() {
        PreloadManager.getInstance(this.a).preloadCacheList4Timer(this.a);
    }
}
