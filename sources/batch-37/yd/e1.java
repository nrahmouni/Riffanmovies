package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.text.CueGroup;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class e1 implements ListenerSet.Event {
    public final /* synthetic */ CueGroup a;

    public /* synthetic */ e1(CueGroup cueGroup) {
        this.a = cueGroup;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.d.c(this.a, (Player.Listener) obj);
    }
}
