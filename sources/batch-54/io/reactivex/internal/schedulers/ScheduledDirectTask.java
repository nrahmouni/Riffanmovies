package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class ScheduledDirectTask extends AbstractDirectTask implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        ((AbstractDirectTask) this).runner = Thread.currentThread();
        try {
            ((AbstractDirectTask) this).runnable.run();
            return null;
        } finally {
            lazySet(AbstractDirectTask.FINISHED);
            ((AbstractDirectTask) this).runner = null;
        }
    }

    public ScheduledDirectTask(Runnable runnable) {
        super(runnable);
    }

    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }
}
