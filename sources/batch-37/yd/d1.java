package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class d1 implements ListenerSet.Event {
    public final /* synthetic */ boolean a;

    public /* synthetic */ d1(boolean z) {
        this.a = z;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.d.f(this.a, (Player.Listener) obj);
    }
}
