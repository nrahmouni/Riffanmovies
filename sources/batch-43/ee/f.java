package ee;

import io.bidmachine.media3.exoplayer.hls.HlsSampleStreamWrapper;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ HlsSampleStreamWrapper a;
    public final /* synthetic */ io.bidmachine.media3.exoplayer.hls.a b;

    public /* synthetic */ f(HlsSampleStreamWrapper hlsSampleStreamWrapper, io.bidmachine.media3.exoplayer.hls.a aVar) {
        this.a = hlsSampleStreamWrapper;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HlsSampleStreamWrapper.a(this.a, this.b);
    }
}
