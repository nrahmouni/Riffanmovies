package zf;

import android.os.Handler;
import io.bidmachine.rendering.measurer.BaseCompositeMeasurer;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ BaseCompositeMeasurer a;
    public final /* synthetic */ Handler b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ a(BaseCompositeMeasurer baseCompositeMeasurer, Handler handler, Runnable runnable) {
        this.a = baseCompositeMeasurer;
        this.b = handler;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseCompositeMeasurer.a(this.a, this.b, this.c);
    }
}
