package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class nw {
    public static final a c = new a(null);
    private final m1 a;
    private final bp b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final nw a(u2 u2Var, u1 u1Var, bp bpVar, iw iwVar, f0 f0Var) {
            wh.p.g(u2Var, "adTools");
            wh.p.g(u1Var, "adUnitData");
            wh.p.g(bpVar, "outcomeReporter");
            wh.p.g(iwVar, "waterfallInstances");
            wh.p.g(f0Var, "adInstanceLoadStrategy");
            return u1Var.q() ? new tt(u2Var, bpVar, iwVar, f0Var) : new ka(u2Var, bpVar, iwVar);
        }
    }

    public nw(m1 m1Var, bp bpVar) {
        wh.p.g(m1Var, "adTools");
        wh.p.g(bpVar, "outcomeReporter");
        this.a = m1Var;
        this.b = bpVar;
    }

    private final void b(z zVar, List<? extends z> list) {
        for (z zVar2 : list) {
            if (zVar2 == zVar) {
                zVar.a(true);
                return;
            }
            zVar2.a(false);
            IronLog.INTERNAL.verbose(m1.a(this.a, zVar2.p() + " - not ready to show", null, 2, null));
        }
    }

    public abstract void a();

    public abstract void a(z zVar);

    public final void a(z zVar, String str, tk tkVar) {
        wh.p.g(zVar, l5.p);
        wh.p.g(tkVar, "publisherDataHolder");
        this.b.a(zVar, str, tkVar);
    }

    public final void a(z zVar, List<? extends z> list) {
        wh.p.g(zVar, "instanceToShow");
        wh.p.g(list, "orderedInstances");
        b(zVar, list);
        c(zVar);
    }

    public abstract void b(z zVar);

    public abstract void c(z zVar);
}
