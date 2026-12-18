package z6;

import com.inmobi.media.K1;
import com.inmobi.media.Ya;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class o0 implements Runnable {
    public final /* synthetic */ K1 a;
    public final /* synthetic */ Ya b;
    public final /* synthetic */ int c;

    public /* synthetic */ o0(K1 k1, Ya ya, int i) {
        this.a = k1;
        this.b = ya;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1.a(this.a, this.b, this.c);
    }
}
