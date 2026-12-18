package z6;

import com.inmobi.media.Q0;
import com.inmobi.media.Ya;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class d2 implements Runnable {
    public final /* synthetic */ Q0 a;
    public final /* synthetic */ Ya b;
    public final /* synthetic */ short c;

    public /* synthetic */ d2(Q0 q0, Ya ya, short s) {
        this.a = q0;
        this.b = ya;
        this.c = s;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Q0.a(this.a, this.b, this.c);
    }
}
