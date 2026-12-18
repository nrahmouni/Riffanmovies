package com.inmobi.media;

import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class F extends Lambda implements vh.a {
    public final /* synthetic */ I a;

    public final void a() {
        I i = this.a;
        i.getClass();
        E3 e3 = E3.a;
        if (e3.A()) {
            Ya ya = i.a;
            H h = i.l;
            f5 f5Var = i.d;
            wh.p.g(ya, "view");
            wh.p.g(h, "windowInsetListener");
            Pd pd = new Pd(null, h, f5Var);
            if (e3.F()) {
                pd.c = ya;
                if (f5Var != null) {
                    ((g5) f5Var).a("WindowInsetsHandler", "startListeningToInsets");
                }
                WeakHashMap weakHashMap = Pd.g;
                Object ld = weakHashMap.get(ya);
                if (ld == null) {
                    ld = new Ld(ya);
                    weakHashMap.put(ya, ld);
                }
                wh.p.g(pd, "listener");
                ((Ld) ld).a.add(pd);
                if (f5Var != null) {
                    ((g5) f5Var).a("WindowInsetsHandler_INSTANCE", pd + " created - " + weakHashMap.size());
                }
            } else if (f5Var != null) {
                ((g5) f5Var).a("WindowInsetsHandler", "WindowInsetsHandler is not supported for this version");
            }
            i.k = pd;
        } else {
            f5 f5Var2 = i.d;
            if (f5Var2 != null) {
                ((g5) f5Var2).c("AdExposureTracker", "Cannot calculate curved areas for this Android OS");
            }
        }
        I i2 = this.a;
        i2.j = i2.h.scheduleWithFixedDelay(new z6.v(i2), 0L, this.a.b, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(I i) {
        super(0);
        this.a = i;
    }

    public final /* bridge */ /* synthetic */ Object invoke() {
        a();
        return ih.s.a;
    }

    public static final void a(I i) {
        f5 f5Var;
        wh.p.g(i, "this$0");
        Throwable th = Result.exceptionOrNull-impl(z2.a(new E(i)));
        if (th == null || (f5Var = i.d) == null) {
            return;
        }
        ((g5) f5Var).b("AdExposureTracker", "Error calculating exposure metrics - " + th.getMessage());
    }
}
