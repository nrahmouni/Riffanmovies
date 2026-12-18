package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class j1 implements ListenerSet.Event {
    public final /* synthetic */ io.bidmachine.media3.exoplayer.a.d a;

    public /* synthetic */ j1(io.bidmachine.media3.exoplayer.a.d dVar) {
        this.a = dVar;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.d.b(this.a, (Player.Listener) obj);
    }
}
