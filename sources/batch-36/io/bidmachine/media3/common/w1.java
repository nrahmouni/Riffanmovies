package io.bidmachine.media3.common;

import java.util.List;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class w1 implements k5.p {
    public final /* synthetic */ SimpleBasePlayer a;
    public final /* synthetic */ List b;
    public final /* synthetic */ SimpleBasePlayer.State c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;

    public /* synthetic */ w1(SimpleBasePlayer simpleBasePlayer, List list, SimpleBasePlayer.State state, int i, long j2) {
        this.a = simpleBasePlayer;
        this.b = list;
        this.c = state;
        this.d = i;
        this.e = j2;
    }

    public final Object get() {
        return SimpleBasePlayer.F(this.a, this.b, this.c, this.d, this.e);
    }
}
