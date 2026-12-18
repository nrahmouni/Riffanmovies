package yd;

import io.bidmachine.media3.common.MediaMetadata;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class c0 implements ListenerSet.Event {
    public final /* synthetic */ MediaMetadata a;

    public /* synthetic */ c0(MediaMetadata mediaMetadata) {
        this.a = mediaMetadata;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.w(this.a, (Player.Listener) obj);
    }
}
