package te;

import io.bidmachine.media3.exoplayer.video.CompositingVideoSinkProvider;
import io.bidmachine.media3.exoplayer.video.VideoSink;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class g implements Runnable {
    public final /* synthetic */ CompositingVideoSinkProvider.f a;
    public final /* synthetic */ VideoSink.Listener b;

    public /* synthetic */ g(CompositingVideoSinkProvider.f fVar, VideoSink.Listener listener) {
        this.a = fVar;
        this.b = listener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CompositingVideoSinkProvider.f.a(this.a, this.b);
    }
}
