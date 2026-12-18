package ae;

import android.media.AudioRouting;
import io.bidmachine.media3.exoplayer.audio.DefaultAudioSink;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class v implements AudioRouting.OnRoutingChangedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DefaultAudioSink.f f18a;

    public /* synthetic */ v(DefaultAudioSink.f fVar) {
        this.f18a = fVar;
    }

    @Override // android.media.AudioRouting.OnRoutingChangedListener
    public final void onRoutingChanged(AudioRouting audioRouting) {
        DefaultAudioSink.f.a(this.f18a, audioRouting);
    }
}
