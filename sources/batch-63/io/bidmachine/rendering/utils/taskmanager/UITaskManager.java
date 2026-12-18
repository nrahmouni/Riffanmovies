package io.bidmachine.rendering.utils.taskmanager;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class UITaskManager extends SingleThreadTaskManager {
    private static final Handler a = new Handler(Looper.getMainLooper());

    public Handler a() {
        return a;
    }

    @Override // io.bidmachine.rendering.utils.taskmanager.BaseTaskManager
    public /* bridge */ /* synthetic */ void schedule(@NonNull Runnable runnable, long j2) {
        super.schedule(runnable, j2);
    }
}
