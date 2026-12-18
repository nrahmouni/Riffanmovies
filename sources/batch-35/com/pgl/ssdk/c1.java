package com.pgl.ssdk;

import com.pgl.ssdk.b1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c1<T extends b1> {
    private int a;
    private BlockingQueue<T> b = new LinkedBlockingQueue();

    public static c1 a(int i) {
        return new c1(i);
    }

    public T a() {
        return this.b.poll();
    }

    private c1(int i) {
        this.a = i;
    }
}
