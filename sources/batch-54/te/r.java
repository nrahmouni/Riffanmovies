package te;

import io.bidmachine.media3.exoplayer.video.VideoRendererEventListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class r implements Runnable {
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;

    public /* synthetic */ r(VideoRendererEventListener.EventDispatcher eventDispatcher, Object obj, long j4) {
        this.a = eventDispatcher;
        this.b = obj;
        this.c = j4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoRendererEventListener.EventDispatcher.c(this.a, this.b, this.c);
    }
}
