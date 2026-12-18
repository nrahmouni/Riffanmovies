package z6;

import android.view.View;
import com.inmobi.media.La;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class q5 implements Runnable {
    public final /* synthetic */ com.inmobi.media.n0 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ La e;

    public /* synthetic */ q5(com.inmobi.media.n0 n0Var, View view, long j, boolean z, La la) {
        this.a = n0Var;
        this.b = view;
        this.c = j;
        this.d = z;
        this.e = la;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.n0.a(this.a, this.b, this.c, this.d, this.e);
    }
}
