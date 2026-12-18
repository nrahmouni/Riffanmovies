package com.inmobi.media;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class h7 {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ExecutorService b = Executors.newSingleThreadExecutor(new p5("MultiEventBus"));

    public static final void a(b2 b2Var, h7 h7Var) {
        wh.p.g(b2Var, "$event");
        wh.p.g(h7Var, "this$0");
        int i = b2Var.a;
        h7Var.a(b2Var);
    }

    public final void b(b2 b2Var) {
        wh.p.g(b2Var, "event");
        try {
            this.b.execute(new z6.i5(b2Var, this));
        } catch (InternalError unused) {
            a(b2Var);
        }
    }

    public final void a(int[] iArr, vh.l lVar) {
        wh.p.g(iArr, "eventIds");
        wh.p.g(lVar, "subscriber");
        this.a.put(new g7(iArr), new WeakReference(lVar));
    }

    public final void a(vh.l lVar) {
        wh.p.g(lVar, "subscriber");
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            if (wh.p.b(((WeakReference) ((Map.Entry) it.next()).getValue()).get(), lVar)) {
                it.remove();
            }
        }
    }

    public final void a(b2 b2Var) {
        vh.l lVar;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        wh.p.f(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            if (((WeakReference) entry.getValue()).get() == null) {
                this.a.remove(entry.getKey());
            }
        }
        Set<Map.Entry> setEntrySet2 = this.a.entrySet();
        wh.p.f(setEntrySet2, "<get-entries>(...)");
        for (Map.Entry entry2 : setEntrySet2) {
            wh.p.d(entry2);
            vh.l lVar2 = (vh.l) entry2.getKey();
            WeakReference weakReference = (WeakReference) entry2.getValue();
            try {
                if (((Boolean) lVar2.invoke(b2Var)).booleanValue() && (lVar = (vh.l) weakReference.get()) != null) {
                    lVar.invoke(b2Var);
                }
            } catch (Exception e) {
                w5 w5Var = w5.a;
                w5.d.a(c5.a(e, "event"));
            }
        }
    }
}
