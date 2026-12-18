package io.bidmachine.media3.common;

import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final /* synthetic */ class q implements ListenerSet.Event {
    public final /* synthetic */ SimpleBasePlayer.State a;

    public /* synthetic */ q(SimpleBasePlayer.State state) {
        this.a = state;
    }

    public final void invoke(Object obj) {
        SimpleBasePlayer.h0(this.a, (Player.Listener) obj);
    }
}
