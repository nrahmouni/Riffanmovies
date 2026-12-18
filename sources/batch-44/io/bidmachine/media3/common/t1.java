package io.bidmachine.media3.common;

import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class t1 implements ListenerSet.IterationFinishedEvent {
    public final /* synthetic */ SimpleBasePlayer a;

    public /* synthetic */ t1(SimpleBasePlayer simpleBasePlayer) {
        this.a = simpleBasePlayer;
    }

    public final void invoke(Object obj, FlagSet flagSet) {
        SimpleBasePlayer.a0(this.a, (Player.Listener) obj, flagSet);
    }
}
