package z6;

import com.inmobi.media.X1;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class q6 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ com.inmobi.media.f5 c;
    public final /* synthetic */ X1 d;

    public /* synthetic */ q6(String str, boolean z, com.inmobi.media.f5 f5Var, X1 x1) {
        this.a = str;
        this.b = z;
        this.c = f5Var;
        this.d = x1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.u2.a(this.a, this.b, this.c, this.d);
    }
}
