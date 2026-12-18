package ee;

import io.bidmachine.media3.exoplayer.hls.HlsSampleStreamWrapper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ HlsSampleStreamWrapper.Callback a;

    public /* synthetic */ g(HlsSampleStreamWrapper.Callback callback) {
        this.a = callback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.onPrepared();
    }
}
