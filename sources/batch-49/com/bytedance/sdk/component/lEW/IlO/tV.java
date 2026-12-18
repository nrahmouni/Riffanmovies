package com.bytedance.sdk.component.lEW.IlO;

import com.bytedance.sdk.component.lEW.IlO.EO;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class tV<T extends EO> {
    private int IlO;
    private BlockingQueue<T> MY = new LinkedBlockingQueue();

    public static tV IlO(int i) {
        return new tV(i);
    }

    public T IlO() {
        return this.MY.poll();
    }

    private tV(int i) {
        this.IlO = i;
    }

    public boolean IlO(T t) {
        if (t == null) {
            return false;
        }
        t.IlO();
        if (this.MY.size() >= this.IlO) {
            return false;
        }
        return this.MY.offer(t);
    }
}
