package com.vungle.ads.internal.task;

import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import wh.p;

/* JADX INFO: compiled from: PriorityRunnable.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class PriorityRunnable implements VungleThreadPoolExecutor.ComparableRunnable {
    public abstract int getPriority();

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        p.g(obj, "other");
        if (!(obj instanceof PriorityRunnable)) {
            return -1;
        }
        return p.i(((PriorityRunnable) obj).getPriority(), getPriority());
    }
}
