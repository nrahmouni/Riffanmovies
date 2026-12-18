package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class j5 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final i5 c = new i5();

    public static void a(G6 g6) {
        wh.p.g(g6, "finishListener");
        if (!b.getAndSet(true)) {
            b();
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = a;
        copyOnWriteArrayList.add(new WeakReference(g6));
        try {
            for (WeakReference weakReference : copyOnWriteArrayList) {
                if (weakReference.get() == null) {
                    a.remove(weakReference);
                }
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
    }

    public static void b() {
        z6.n5 n5Var = new z6.n5();
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        wh.p.g(n5Var, "runnable");
        Xc.a.execute(n5Var);
    }

    public static final void c() {
        A6 a6D = Db.d();
        i5 i5Var = c;
        a6D.getClass();
        wh.p.g(i5Var, "listener");
        a6D.b = i5Var;
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
        ArrayList arrayList2 = new ArrayList();
        try {
            Iterator it = K6.a.iterator();
            while (it.hasNext()) {
                Ca ca = (Ca) ((WeakReference) it.next()).get();
                if (ca != null) {
                    arrayList2.add(ca);
                }
            }
        } catch (Exception e) {
            w5 w5Var = w5.a;
            w5.d.a(c5.a(e, "event"));
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = K6.a;
        arrayList2.toString();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList.add(new vb((Ca) it2.next()));
        }
        return arrayList;
    }
}
