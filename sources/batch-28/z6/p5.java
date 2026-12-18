package z6;

import android.net.Network;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final /* synthetic */ class p5 implements Runnable {
    public final /* synthetic */ Network a;

    public /* synthetic */ p5(Network network) {
        this.a = network;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.inmobi.media.m3.b(this.a);
    }
}
