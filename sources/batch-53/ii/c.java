package ii;

import hi.w0;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class c implements w0 {
    public final /* synthetic */ HandlerContext a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ c(HandlerContext handlerContext, Runnable runnable) {
        this.a = handlerContext;
        this.b = runnable;
    }

    public final void dispose() {
        HandlerContext.w(this.a, this.b);
    }
}
