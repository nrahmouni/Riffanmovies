package vd;

import io.bidmachine.media3.common.util.Util;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class h implements Runnable {
    public final /* synthetic */ com.google.common.util.concurrent.d a;
    public final /* synthetic */ Runnable b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h(com.google.common.util.concurrent.d dVar, Runnable runnable, Object obj) {
        this.a = dVar;
        this.b = runnable;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Util.b(this.a, this.b, this.c);
    }
}
