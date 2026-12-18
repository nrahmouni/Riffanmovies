package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import wh.p;

/* JADX INFO: compiled from: HandlerScheduler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class HandlerScheduler {
    private final Handler handler = new Handler(Looper.getMainLooper());

    public final void schedule(Runnable runnable, String str, long j) {
        p.g(runnable, "runnable");
        p.g(str, "tag");
        this.handler.postAtTime(runnable, str, calculateTime(j));
    }

    public final void cancel(String str) {
        p.g(str, "tag");
        this.handler.removeCallbacksAndMessages(str);
    }

    public final void cancelAll() {
        this.handler.removeCallbacksAndMessages(null);
    }

    public final void schedule(Runnable runnable, long j) {
        p.g(runnable, "runnable");
        this.handler.postAtTime(runnable, calculateTime(j));
    }

    private final long calculateTime(long j) {
        return SystemClock.uptimeMillis() + j;
    }
}
