package yd;

import io.bidmachine.media3.common.FlagSet;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class h0 implements ListenerSet.IterationFinishedEvent {
    public final /* synthetic */ io.bidmachine.media3.exoplayer.a a;

    public /* synthetic */ h0(io.bidmachine.media3.exoplayer.a aVar) {
        this.a = aVar;
    }

    public final void invoke(Object obj, FlagSet flagSet) {
        io.bidmachine.media3.exoplayer.a.b(this.a, (Player.Listener) obj, flagSet);
    }
}
