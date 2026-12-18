package yd;

import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class k0 implements ListenerSet.Event {
    public final /* synthetic */ float a;

    public /* synthetic */ k0(float f) {
        this.a = f;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.f(this.a, (Player.Listener) obj);
    }
}
