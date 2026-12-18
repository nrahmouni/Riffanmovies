package ae;

import io.bidmachine.media3.exoplayer.audio.AudioCapabilities;
import io.bidmachine.media3.exoplayer.audio.AudioCapabilitiesReceiver;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class u implements AudioCapabilitiesReceiver.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DefaultAudioSink f17a;

    public /* synthetic */ u(DefaultAudioSink defaultAudioSink) {
        this.f17a = defaultAudioSink;
    }

    public final void onAudioCapabilitiesChanged(AudioCapabilities audioCapabilities) {
        this.f17a.onAudioCapabilitiesChanged(audioCapabilities);
    }
}
