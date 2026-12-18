package te;

import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class l implements Runnable {
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher a;
    public final /* synthetic */ VideoSize b;

    public /* synthetic */ l(VideoRendererEventListener.EventDispatcher eventDispatcher, VideoSize videoSize) {
        this.a = eventDispatcher;
        this.b = videoSize;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoRendererEventListener.EventDispatcher.e(this.a, this.b);
    }
}
