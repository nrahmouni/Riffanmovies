package te;

import io.bidmachine.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class q implements Runnable {
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher a;
    public final /* synthetic */ Exception b;

    public /* synthetic */ q(VideoRendererEventListener.EventDispatcher eventDispatcher, Exception exc) {
        this.a = eventDispatcher;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoRendererEventListener.EventDispatcher.b(this.a, this.b);
    }
}
