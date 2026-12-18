package io.bidmachine.media3.common;

import io.bidmachine.media3.common.util.ListenerSet;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class q0 implements ListenerSet.Event {
    public final /* synthetic */ MediaMetadata a;

    public /* synthetic */ q0(MediaMetadata mediaMetadata) {
        this.a = mediaMetadata;
    }

    public final void invoke(Object obj) {
        SimpleBasePlayer.O(this.a, (Player.Listener) obj);
    }
}
