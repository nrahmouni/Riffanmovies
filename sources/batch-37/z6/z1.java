package z6;

import android.content.Context;
import com.inmobi.media.Q0;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class z1 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ Q0 b;

    public /* synthetic */ z1(Context context, Q0 q0) {
        this.a = context;
        this.b = q0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q0.a(this.a, this.b);
    }
}
