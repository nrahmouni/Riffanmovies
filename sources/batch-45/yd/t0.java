package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class t0 implements ListenerSet.Event {
    public final /* synthetic */ boolean a;

    public /* synthetic */ t0(boolean z) {
        this.a = z;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.k(this.a, (Player.Listener) obj);
    }
}
