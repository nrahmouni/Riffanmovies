package ee;

import io.bidmachine.media3.exoplayer.hls.HlsSampleStreamWrapper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ HlsSampleStreamWrapper a;

    public /* synthetic */ e(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
        this.a = hlsSampleStreamWrapper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HlsSampleStreamWrapper.c(this.a);
    }
}
