package z6;

import android.content.Context;
import com.inmobi.media.Q5;
import com.inmobi.media.Ya;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class k2 implements Runnable {
    public final /* synthetic */ Q5 a;
    public final /* synthetic */ Ya b;
    public final /* synthetic */ Context c;

    public /* synthetic */ k2(Q5 q5, Ya ya, Context context) {
        this.a = q5;
        this.b = ya;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q5.a(this.a, this.b, this.c);
    }
}
