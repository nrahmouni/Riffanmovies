package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.commons.core.configs.RootConfig;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class L extends Ic {
    public final f5 d;
    public final WeakReference e;
    public K f;

    public final void a(Object obj) {
        x0 x0Var = (x0) obj;
        Q0 q0 = (Q0) this.e.get();
        if (q0 == null) {
            return;
        }
        q0.b((byte) 0);
        if (this.f == null) {
            if (x0Var == null) {
                q0.a(q0.I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 0);
                return;
            } else if (x0Var.m()) {
                q0.c(x0Var);
                return;
            } else {
                q0.d(x0Var);
                return;
            }
        }
        Y yI = q0.I();
        K k = this.f;
        wh.p.d(k);
        InMobiAdRequestStatus inMobiAdRequestStatus = k.a;
        K k2 = this.f;
        wh.p.d(k2);
        q0.a(yI, inMobiAdRequestStatus, k2.b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Q0 q0, f5 f5Var) {
        super(q0, (byte) 0);
        wh.p.g(q0, "adUnit");
        this.d = f5Var;
        this.e = new WeakReference(q0);
    }

    public final void c() {
        super.c();
        Q0 q0 = (Q0) this.e.get();
        if (q0 == null) {
            return;
        }
        q0.b((byte) 0);
        q0.a(q0.I(), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), (short) 2117);
    }

    public final void a() {
        f5 f5Var = this.d;
        if (f5Var != null) {
            ((g5) f5Var).c("AdFetcherTask", "executeTask " + this);
        }
        Q0 q0 = (Q0) this.e.get();
        if (q0 == null) {
            f5 f5Var2 = this.d;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("AdFetcherTask", "adUnit is null. fail");
            }
            this.f = new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), (short) 2111);
            b(null);
            return;
        }
        LinkedHashMap linkedHashMap = K2.a;
        if (!((RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", null)).isMonetizationDisabled()) {
            S0 s0S = q0.s();
            s0S.getClass();
            s0S.f = SystemClock.elapsedRealtime();
            try {
                f5 f5Var3 = this.d;
                if (f5Var3 != null) {
                    ((g5) f5Var3).a("AdFetcherTask", "getting ad from store");
                }
                b(q0.p().a(q0.h0(), q0.F()));
                return;
            } catch (K e) {
                wh.p.f(Q0.e(), "<get-TAG>(...)");
                this.f = e;
                b(null);
                return;
            }
        }
        f5 f5Var4 = this.d;
        if (f5Var4 != null) {
            ((g5) f5Var4).b("AdFetcherTask", "SDK will not perform this load operation as monetization has been disabled. Please contact InMobi for further info.");
        }
        this.f = new K(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MONETIZATION_DISABLED), (short) 2012);
        b(null);
    }
}
