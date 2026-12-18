package com.bytedance.sdk.component.vCE.IlO.IlO.MY;

import com.bytedance.sdk.component.vCE.IlO.tV.IlO;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public abstract class tV<T extends com.bytedance.sdk.component.vCE.IlO.tV.IlO> {
    private Queue<String> EO;
    private com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO IlO;
    private Queue<T> MY = new ConcurrentLinkedQueue();
    private String tV;

    public void IlO(T t) {
        Queue<T> queue = this.MY;
        if (queue == null || t == null) {
            return;
        }
        queue.offer(t);
    }

    public synchronized boolean MY(int i, int i2) {
        int size = this.MY.size();
        int iIlO = this.IlO.IlO();
        if (i != 2 && i != 1) {
            return size >= iIlO;
        }
        if (com.bytedance.sdk.component.vCE.IlO.EO.IlO.EO()) {
            return size > 0;
        }
        return size >= iIlO;
    }

    public tV(com.bytedance.sdk.component.vCE.IlO.tV.MY.IlO ilO, Queue<String> queue, String str) {
        this.IlO = ilO;
        this.EO = queue;
        this.tV = str;
    }

    public synchronized List<com.bytedance.sdk.component.vCE.IlO.tV.IlO> IlO(int i, int i2) {
        if (!MY(i, i2)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.IlO.IlO());
        do {
            T tPoll = this.MY.poll();
            if (tPoll == null) {
                break;
            }
            arrayList.add(tPoll);
        } while (arrayList.size() != this.IlO.MY());
        return arrayList;
    }

    public synchronized void IlO(int i, List<T> list) {
        try {
            if (i != -1 && i != 200 && i != 509) {
                this.MY.addAll(list);
            } else {
                this.MY.size();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
