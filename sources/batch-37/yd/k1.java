package yd;

import io.bidmachine.media3.common.Metadata;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class k1 implements ListenerSet.Event {
    public final /* synthetic */ Metadata a;

    public /* synthetic */ k1(Metadata metadata) {
        this.a = metadata;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.d.h(this.a, (Player.Listener) obj);
    }
}
