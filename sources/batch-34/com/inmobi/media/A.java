package com.inmobi.media;

import android.os.Looper;
import android.util.SparseArray;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class A {
    public static final A a = new A();
    public static final SparseArray b;
    public static final ThreadPoolExecutor c;

    static {
        String simpleName = A.class.getSimpleName();
        b = new SparseArray();
        LinkedHashMap linkedHashMap = K2.a;
        AdConfig adConfig = (AdConfig) V4.a("ads", "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", null);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(adConfig.getMaxPoolSize(), adConfig.getMaxPoolSize(), 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new p5(simpleName.concat("-AD")));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        c = threadPoolExecutor;
    }

    public static void a(int i, E1 e1) {
        wh.p.g(e1, "task");
        if (wh.p.b(Looper.myLooper(), Looper.getMainLooper())) {
            c(i, e1);
            return;
        }
        P6 p6 = (P6) m4.d.getValue();
        z6.a aVar = new z6.a(i, e1);
        p6.getClass();
        wh.p.g(aVar, "runnable");
        p6.a.post(aVar);
    }

    public static final void b(int i, E1 e1) {
        wh.p.g(e1, "$task");
        c(i, e1);
    }

    public static void c(int i, E1 e1) {
        try {
            SparseArray sparseArray = b;
            Queue linkedList = (Queue) sparseArray.get(i);
            if (linkedList == null) {
                linkedList = new LinkedList();
                sparseArray.put(i, linkedList);
            }
            linkedList.add(e1);
            E1 e2 = (E1) linkedList.peek();
            if (linkedList.size() != 1 || e2 == null) {
                return;
            }
            try {
                c.execute(e2);
            } catch (OutOfMemoryError unused) {
                e2.c();
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }
}
