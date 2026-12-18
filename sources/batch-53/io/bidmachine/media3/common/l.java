package io.bidmachine.media3.common;

import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class l implements ListenerSet.Event {
    public final /* synthetic */ SimpleBasePlayer.State a;
    public final /* synthetic */ int b;

    public /* synthetic */ l(SimpleBasePlayer.State state, int i) {
        this.a = state;
        this.b = i;
    }

    public final void invoke(Object obj) {
        SimpleBasePlayer.j(this.a, this.b, (Player.Listener) obj);
    }
}
