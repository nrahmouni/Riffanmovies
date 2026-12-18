package vd;

import io.bidmachine.media3.common.util.Util;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ com.google.common.util.concurrent.d a;
    public final /* synthetic */ o5.i b;

    public /* synthetic */ f(com.google.common.util.concurrent.d dVar, o5.i iVar) {
        this.a = dVar;
        this.b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Util.e(this.a, this.b);
    }
}
