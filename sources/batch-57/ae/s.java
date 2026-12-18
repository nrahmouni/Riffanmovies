package ae;

import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioSink.Listener f15a;
    public final /* synthetic */ AudioSink.AudioTrackConfig b;

    public /* synthetic */ s(AudioSink.Listener listener, AudioSink.AudioTrackConfig audioTrackConfig) {
        this.f15a = listener;
        this.b = audioTrackConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultAudioSink.b(this.f15a, this.b);
    }
}
