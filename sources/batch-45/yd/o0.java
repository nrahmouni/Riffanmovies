package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.TrackSelectionParameters;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class o0 implements ListenerSet.Event {
    public final /* synthetic */ TrackSelectionParameters a;

    public /* synthetic */ o0(TrackSelectionParameters trackSelectionParameters) {
        this.a = trackSelectionParameters;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.p(this.a, (Player.Listener) obj);
    }
}
