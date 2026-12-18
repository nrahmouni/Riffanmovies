package io.bidmachine.media3.common;

import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class j0 implements ListenerSet.Event {
    public final /* synthetic */ SimpleBasePlayer.State a;

    public /* synthetic */ j0(SimpleBasePlayer.State state) {
        this.a = state;
    }

    public final void invoke(Object obj) {
        SimpleBasePlayer.E(this.a, (Player.Listener) obj);
    }
}
