package io.bidmachine.utils.task;

import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class CancelableTask implements Runnable {

    @NonNull
    private final AtomicBoolean isCanceled = new AtomicBoolean(false);

    public abstract void runTask();

    public boolean isCanceled() {
        return this.isCanceled.get();
    }

    public void setCancel(boolean z) {
        this.isCanceled.set(z);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isCanceled()) {
            return;
        }
        runTask();
    }
}
