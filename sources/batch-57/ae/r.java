package ae;

import android.media.AudioTrack;
import android.os.Handler;
import io.bidmachine.media3.common.util.ConditionVariable;
import io.bidmachine.media3.exoplayer.audio.AudioSink;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioTrack f14a;
    public final /* synthetic */ AudioSink.Listener b;
    public final /* synthetic */ Handler c;
    public final /* synthetic */ AudioSink.AudioTrackConfig d;
    public final /* synthetic */ ConditionVariable e;

    public /* synthetic */ r(AudioTrack audioTrack, AudioSink.Listener listener, Handler handler, AudioSink.AudioTrackConfig audioTrackConfig, ConditionVariable conditionVariable) {
        this.f14a = audioTrack;
        this.b = listener;
        this.c = handler;
        this.d = audioTrackConfig;
        this.e = conditionVariable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DefaultAudioSink.a(this.f14a, this.b, this.c, this.d, this.e);
    }
}
