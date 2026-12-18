package z6;

import android.content.Context;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class h5 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ com.inmobi.media.h1 b;

    public /* synthetic */ h5(Context context, com.inmobi.media.h1 h1Var) {
        this.a = context;
        this.b = h1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.h1.a(this.a, this.b);
    }
}
