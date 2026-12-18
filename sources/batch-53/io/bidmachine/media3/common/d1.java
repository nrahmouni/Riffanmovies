package io.bidmachine.media3.common;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class d1 implements k5.p {
    public final /* synthetic */ SimpleBasePlayer.State a;
    public final /* synthetic */ PlaybackParameters b;

    public /* synthetic */ d1(SimpleBasePlayer.State state, PlaybackParameters playbackParameters) {
        this.a = state;
        this.b = playbackParameters;
    }

    public final Object get() {
        return SimpleBasePlayer.T(this.a, this.b);
    }
}
