package io.bidmachine.media3.common;

import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class s0 implements ListenerSet.Event {
    public final /* synthetic */ SimpleBasePlayer.State a;

    public /* synthetic */ s0(SimpleBasePlayer.State state) {
        this.a = state;
    }

    @Override // io.bidmachine.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.l0(this.a, (Player.Listener) obj);
    }
}
