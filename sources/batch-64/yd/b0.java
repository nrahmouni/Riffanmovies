package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b0 implements ListenerSet.Event {
    public final /* synthetic */ h2 a;
    public final /* synthetic */ int b;

    public /* synthetic */ b0(h2 h2Var, int i) {
        this.a = h2Var;
        this.b = i;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.i(this.a, this.b, (Player.Listener) obj);
    }
}
