package yd;

import io.bidmachine.media3.exoplayer.ExoPlayerImplInternal;
import io.bidmachine.media3.exoplayer.PlayerMessage;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class l1 implements Runnable {
    public final /* synthetic */ ExoPlayerImplInternal a;
    public final /* synthetic */ PlayerMessage b;

    public /* synthetic */ l1(ExoPlayerImplInternal exoPlayerImplInternal, PlayerMessage playerMessage) {
        this.a = exoPlayerImplInternal;
        this.b = playerMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExoPlayerImplInternal.a(this.a, this.b);
    }
}
