package io.bidmachine.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
@UnstableApi
public class SystemClock implements Clock {
    public void onThreadBlocked() {
    }

    public HandlerWrapper createHandler(Looper looper, @Nullable Handler.Callback callback) {
        return new a(new Handler(looper, callback));
    }

    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    public long elapsedRealtime() {
        return android.os.SystemClock.elapsedRealtime();
    }

    public long nanoTime() {
        return System.nanoTime();
    }

    public long uptimeMillis() {
        return android.os.SystemClock.uptimeMillis();
    }
}
