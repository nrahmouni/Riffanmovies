package z6;

import android.content.Context;
import android.view.WindowInsets;
import com.inmobi.media.N3;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class p1 implements Runnable {
    public final /* synthetic */ WindowInsets a;
    public final /* synthetic */ Context b;

    public /* synthetic */ p1(WindowInsets windowInsets, Context context) {
        this.a = windowInsets;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N3.b(this.a, this.b);
    }
}
