package yd;

import io.bidmachine.media3.common.DeviceInfo;
import io.bidmachine.media3.common.Player;
import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class i1 implements ListenerSet.Event {
    public final /* synthetic */ DeviceInfo a;

    public /* synthetic */ i1(DeviceInfo deviceInfo) {
        this.a = deviceInfo;
    }

    public final void invoke(Object obj) {
        io.bidmachine.media3.exoplayer.a.d.g(this.a, (Player.Listener) obj);
    }
}
