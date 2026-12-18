package te;

import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.exoplayer.video.CompositingVideoSinkProvider;
import io.bidmachine.media3.exoplayer.video.VideoSink;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class f implements Runnable {
    public final /* synthetic */ CompositingVideoSinkProvider.f a;
    public final /* synthetic */ VideoSink.Listener b;
    public final /* synthetic */ VideoSize c;

    public /* synthetic */ f(CompositingVideoSinkProvider.f fVar, VideoSink.Listener listener, VideoSize videoSize) {
        this.a = fVar;
        this.b = listener;
        this.c = videoSize;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CompositingVideoSinkProvider.f.b(this.a, this.b, this.c);
    }
}
