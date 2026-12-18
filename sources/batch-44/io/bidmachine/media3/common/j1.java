package io.bidmachine.media3.common;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class j1 implements Runnable {
    public final /* synthetic */ SimpleBasePlayer a;
    public final /* synthetic */ o5.i b;

    public /* synthetic */ j1(SimpleBasePlayer simpleBasePlayer, o5.i iVar) {
        this.a = simpleBasePlayer;
        this.b = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SimpleBasePlayer.a(this.a, this.b);
    }
}
