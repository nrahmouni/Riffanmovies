package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class y0 implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ Player.PositionInfo b;
    public final /* synthetic */ Player.PositionInfo c;

    public /* synthetic */ y0(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        this.a = i;
        this.b = positionInfo;
        this.c = positionInfo2;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.o(this.a, this.b, this.c, (Player.Listener) obj);
    }
}
