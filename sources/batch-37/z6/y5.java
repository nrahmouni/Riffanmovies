package z6;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class y5 implements Runnable {
    public final /* synthetic */ com.inmobi.media.f5 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ long c;

    public /* synthetic */ y5(com.inmobi.media.f5 f5Var, Context context, long j) {
        this.a = f5Var;
        this.b = context;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.r.a(this.a, this.b, this.c);
    }
}
