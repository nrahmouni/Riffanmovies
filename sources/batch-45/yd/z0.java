package yd;

import io.bidmachine.media3.common.MediaItem;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class z0 implements ListenerSet.Event {
    public final /* synthetic */ MediaItem a;
    public final /* synthetic */ int b;

    public /* synthetic */ z0(MediaItem mediaItem, int i) {
        this.a = mediaItem;
        this.b = i;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.m(this.a, this.b, (Player.Listener) obj);
    }
}
