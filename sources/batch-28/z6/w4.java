package z6;

import com.inmobi.media.d9;
import com.inmobi.media.q8;
import com.inmobi.media.t8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class w4 implements Runnable {
    public final /* synthetic */ q8 a;
    public final /* synthetic */ t8 b;

    public /* synthetic */ w4(q8 q8Var, t8 t8Var) {
        this.a = q8Var;
        this.b = t8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d9.a(this.a, this.b);
    }
}
