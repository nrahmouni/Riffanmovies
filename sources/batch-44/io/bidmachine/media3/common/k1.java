package io.bidmachine.media3.common;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final /* synthetic */ class k1 implements Executor {
    public final /* synthetic */ SimpleBasePlayer a;

    public /* synthetic */ k1(SimpleBasePlayer simpleBasePlayer) {
        this.a = simpleBasePlayer;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        SimpleBasePlayer.w(this.a, runnable);
    }
}
