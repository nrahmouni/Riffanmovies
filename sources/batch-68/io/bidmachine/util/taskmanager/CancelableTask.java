package io.bidmachine.util.taskmanager;

import io.bidmachine.util.Cancelable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CancelableTask.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public abstract class CancelableTask implements Runnable, Cancelable {
    private final AtomicBoolean isCanceled = new AtomicBoolean(false);

    public abstract void runTask();

    @Override // io.bidmachine.util.Cancelable
    public boolean isCanceled() {
        return this.isCanceled.get();
    }

    @Override // io.bidmachine.util.Cancelable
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
