package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class N {
    public final WeakReference a;
    public final String b;
    public final boolean c;
    public final AtomicBoolean d;
    public final String e;
    public f5 f;

    public N(WeakReference weakReference, String str, boolean z) {
        wh.p.g(weakReference, "adUnitEventListener");
        wh.p.g(str, "adtype");
        this.a = weakReference;
        this.b = str;
        this.c = z;
        this.d = new AtomicBoolean(false);
        this.e = String.valueOf(wh.s.b(N.class).f());
    }

    public final void a(rc rcVar) {
        sc scVar;
        AtomicBoolean atomicBoolean;
        if (this.d.getAndSet(true)) {
            f5 f5Var = this.f;
            if (f5Var != null) {
                ((g5) f5Var).c(this.e, "skipping as Impression is already Called");
            }
            if (rcVar != null) {
                S0 s0 = rcVar.a;
                if (s0 == null || (scVar = s0.b) == null || (atomicBoolean = scVar.a) == null || !atomicBoolean.getAndSet(true)) {
                    rcVar.a().put("networkType", E3.q());
                    rcVar.a().put(IronSourceConstants.EVENTS_ERROR_CODE, (short) 2179);
                    LinkedHashMap linkedHashMapA = rcVar.a();
                    ic icVar = ic.a;
                    ic.b("AdImpressionSuccessful", linkedHashMapA, mc.a);
                    return;
                }
                return;
            }
            return;
        }
        Pb pb = Pb.a;
        String str = this.b;
        Boolean boolValueOf = Boolean.valueOf(this.c);
        pb.getClass();
        Pb.a(str, boolValueOf);
        E0 e0 = (E0) this.a.get();
        if (e0 != null) {
            e0.a(rcVar);
        } else if (rcVar != null) {
            rcVar.c();
        }
        f5 f5Var2 = this.f;
        if (f5Var2 != null) {
            ((g5) f5Var2).a(this.e, "==== CHECKPOINT REACHED - IMPRESSION FIRED ====");
        }
        f5 f5Var3 = this.f;
        if (f5Var3 != null) {
            ((g5) f5Var3).b();
        }
    }
}
