package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class vCE extends com.bytedance.sdk.component.MY.IlO.tV {
    private ExecutorService IlO;
    private List<com.bytedance.sdk.component.MY.IlO.MY> MY = new CopyOnWriteArrayList();
    private List<com.bytedance.sdk.component.MY.IlO.MY> EO = new CopyOnWriteArrayList();
    private AtomicInteger tV = new AtomicInteger(64);

    public void IlO(int i) {
        this.tV.set(i);
    }

    public List<com.bytedance.sdk.component.MY.IlO.MY> EO() {
        return this.MY;
    }

    public int IlO() {
        return this.tV.get();
    }

    public ExecutorService MY() {
        return this.IlO;
    }

    public List<com.bytedance.sdk.component.MY.IlO.MY> tV() {
        return this.EO;
    }

    public vCE() {
        if (this.IlO == null) {
            this.IlO = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 20L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: com.bytedance.sdk.component.MY.IlO.IlO.IlO.vCE.1
                @Override // java.util.concurrent.ThreadFactory
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "systemHttp Dispatcher");
                    thread.setDaemon(false);
                    thread.setPriority(10);
                    return thread;
                }
            });
        }
    }
}
