package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;
import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class g1 implements ListenerSet.Event {
    public final /* synthetic */ List a;

    public /* synthetic */ g1(List list) {
        this.a = list;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.d.e(this.a, (Player.Listener) obj);
    }
}
