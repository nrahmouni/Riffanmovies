package ae;

import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DefaultAudioSink f16a;

    public /* synthetic */ t(DefaultAudioSink defaultAudioSink) {
        this.f16a = defaultAudioSink;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultAudioSink.c(this.f16a);
    }
}
