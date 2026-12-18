package te;

import io.bidmachine.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class k implements Runnable {
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;

    public /* synthetic */ k(VideoRendererEventListener.EventDispatcher eventDispatcher, long j4, int i) {
        this.a = eventDispatcher;
        this.b = j4;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoRendererEventListener.EventDispatcher.g(this.a, this.b, this.c);
    }
}
