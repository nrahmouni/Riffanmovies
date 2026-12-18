package te;

import io.bidmachine.media3.common.util.HandlerWrapper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class a implements Executor {
    public final /* synthetic */ HandlerWrapper a;

    public /* synthetic */ a(HandlerWrapper handlerWrapper) {
        this.a = handlerWrapper;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.post(runnable);
    }
}
