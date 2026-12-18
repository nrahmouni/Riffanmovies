package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.Queue;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class E1 implements Runnable {
    public final WeakReference b;
    public final String a = E1.class.getSimpleName();
    public final Handler c = new Handler(Looper.getMainLooper());

    public abstract void a();

    public static final void a(E1 e1) {
        wh.p.g(e1, "this$0");
        Object obj = e1.b.get();
        if (obj != null) {
            A a = A.a;
            int iHashCode = obj.hashCode();
            try {
                SparseArray sparseArray = A.b;
                Queue queue = (Queue) sparseArray.get(iHashCode);
                if (queue != null) {
                    queue.poll();
                    E1 e2 = (E1) queue.peek();
                    if (queue.size() > 0 && e2 != null) {
                        try {
                            A.c.execute(e2);
                        } catch (OutOfMemoryError unused) {
                            e2.c();
                        }
                    }
                    if (queue.size() == 0) {
                        sparseArray.remove(iHashCode);
                    }
                }
            } catch (Exception e) {
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        }
    }

    public final void b() {
        this.c.post(new z6.m(this));
    }

    public void c() {
        String str = this.a;
        wh.p.f(str, "TAG");
        I6.a((byte) 1, str, "Could not execute runnable due to OutOfMemory.");
        Object obj = this.b.get();
        if (obj != null) {
            A a = A.a;
            int iHashCode = obj.hashCode();
            SparseArray sparseArray = A.b;
            sparseArray.remove(iHashCode);
            wh.p.f("A", "TAG");
            sparseArray.size();
        }
    }

    public E1(Object obj) {
        this.b = new WeakReference(obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a();
        b();
    }
}
