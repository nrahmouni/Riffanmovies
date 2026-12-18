package com.inmobi.media;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class v1 implements zh.c {
    public final Lambda a;
    public final boolean b;
    public volatile Object c;
    public final AtomicBoolean d;
    public boolean e;

    public /* synthetic */ v1(Integer num, vh.a aVar, boolean z, int i) {
        this((Object) num, aVar, (i & 4) != 0 ? false : z, false);
    }

    public final void a() {
        if (this.d.compareAndSet(false, true)) {
            this.e = true;
            ((ScheduledThreadPoolExecutor) m4.b.getValue()).submit(new z6.s6(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v1(Object obj, vh.a aVar, boolean z, boolean z2) {
        wh.p.g(aVar, "refreshLogic");
        this.a = (Lambda) aVar;
        this.b = z;
        this.c = obj;
        this.d = new AtomicBoolean(false);
        if (z2) {
            a();
        }
    }

    public final Object getValue(Object obj, di.k kVar) {
        wh.p.g(kVar, "property");
        if (this.b || !this.e) {
            a();
        }
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.Lambda, vh.a] */
    public static final void a(v1 v1Var) {
        wh.p.g(v1Var, "this$0");
        try {
            v1Var.c = v1Var.a.invoke();
        } catch (Exception unused) {
        } finally {
            v1Var.d.set(false);
        }
    }
}
