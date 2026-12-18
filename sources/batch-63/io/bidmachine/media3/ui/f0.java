package io.bidmachine.media3.ui;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class f0 implements Runnable {
    public final /* synthetic */ PlayerView a;

    public /* synthetic */ f0(PlayerView playerView) {
        this.a = playerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.invalidate();
    }
}
