package z6;

import com.inmobi.media.C8;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class n4 implements Runnable {
    public final /* synthetic */ com.inmobi.media.b6 a;
    public final /* synthetic */ C8 b;

    public /* synthetic */ n4(com.inmobi.media.b6 b6Var, C8 c8) {
        this.a = b6Var;
        this.b = c8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.b6.a(this.a, this.b);
    }
}
