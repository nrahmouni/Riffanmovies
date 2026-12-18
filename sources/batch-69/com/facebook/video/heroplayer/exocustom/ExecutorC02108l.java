package com.facebook.video.heroplayer.exocustom;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8l, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final /* synthetic */ class ExecutorC02108l implements Executor {
    public final /* synthetic */ Handler A00;

    public /* synthetic */ ExecutorC02108l(Handler handler) {
        this.A00 = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.A00.post(runnable);
    }
}
