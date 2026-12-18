package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class h1 implements ListenerSet.Event {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ h1(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.d.a(this.a, this.b, (Player.Listener) obj);
    }
}
