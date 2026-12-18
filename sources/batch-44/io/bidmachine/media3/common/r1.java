package io.bidmachine.media3.common;

import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class r1 implements k5.p {
    public final /* synthetic */ SimpleBasePlayer a;
    public final /* synthetic */ SimpleBasePlayer.State b;
    public final /* synthetic */ List c;
    public final /* synthetic */ int d;

    public /* synthetic */ r1(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state, List list, int i) {
        this.a = simpleBasePlayer;
        this.b = state;
        this.c = list;
        this.d = i;
    }

    public final Object get() {
        return SimpleBasePlayer.Y(this.a, this.b, this.c, this.d);
    }
}
