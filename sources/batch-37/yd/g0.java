package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class g0 implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ g0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.v(this.a, this.b, (Player.Listener) obj);
    }
}
