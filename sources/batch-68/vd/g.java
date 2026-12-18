package vd;

import io.bidmachine.media3.common.util.Util;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ o5.i a;
    public final /* synthetic */ com.google.common.util.concurrent.d b;
    public final /* synthetic */ o5.b c;

    public /* synthetic */ g(o5.i iVar, com.google.common.util.concurrent.d dVar, o5.b bVar) {
        this.a = iVar;
        this.b = dVar;
        this.c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Util.a(this.a, this.b, this.c);
    }
}
