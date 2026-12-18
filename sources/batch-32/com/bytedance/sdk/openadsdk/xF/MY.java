package com.bytedance.sdk.openadsdk.xF;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MY {
    private IlO Cc;
    private lEW MY;
    private int tV;
    private ScheduledExecutorService IlO = null;
    private long EO = 0L;

    public interface IlO {
    }

    public void IlO(long j) {
        this.EO = j;
    }

    public boolean MY() {
        ScheduledExecutorService scheduledExecutorService = this.IlO;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService.isShutdown();
        }
        return true;
    }

    public MY(lEW lew, int i) {
        this.MY = lew;
        this.tV = i;
    }

    public void IlO(int i) {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        this.IlO = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.scheduleAtFixedRate(new Runnable() { // from class: com.bytedance.sdk.openadsdk.xF.MY.1
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                long unused = MY.this.EO;
                if (System.currentTimeMillis() - MY.this.EO > MY.this.tV) {
                    MY.this.IlO.shutdown();
                    if (MY.this.MY != null) {
                        MY.this.MY.MY(0, "Automatic detection of stuck");
                    }
                    if (MY.this.Cc != null) {
                        IlO unused2 = MY.this.Cc;
                    }
                }
            }
        }, 0L, i, TimeUnit.MILLISECONDS);
    }

    public void IlO() {
        ScheduledExecutorService scheduledExecutorService = this.IlO;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdown();
        }
    }
}
