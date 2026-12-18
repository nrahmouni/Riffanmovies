package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.VideoSize;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class f1 implements ListenerSet.Event {
    public final /* synthetic */ VideoSize a;

    public /* synthetic */ f1(VideoSize videoSize) {
        this.a = videoSize;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.d.d(this.a, (Player.Listener) obj);
    }
}
