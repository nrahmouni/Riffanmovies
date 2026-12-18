package z6;

import android.os.Handler;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class u5 implements Runnable {
    public final /* synthetic */ com.inmobi.media.i2 a;
    public final /* synthetic */ com.inmobi.media.o2 b;
    public final /* synthetic */ Handler c;

    public /* synthetic */ u5(com.inmobi.media.i2 i2Var, com.inmobi.media.o2 o2Var, Handler handler) {
        this.a = i2Var;
        this.b = o2Var;
        this.c = handler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.o2.a(this.a, this.b, this.c);
    }
}
