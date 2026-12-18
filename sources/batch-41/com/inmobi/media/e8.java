package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class e8 extends Ic {
    public final WeakReference d;

    public final void a(Object obj) {
        short sShortValue = ((Number) obj).shortValue();
        Q0 q0 = (C7) this.d.get();
        if (q0 == null) {
            return;
        }
        if (sShortValue != 0) {
            q0.a(new WeakReference(q0.r()), sShortValue, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            return;
        }
        if (2 == q0.Q()) {
            q0.d((byte) 4);
            x xVarK = q0.k();
            Ya yaX = q0.x();
            E0 e0R = q0.r();
            if (!(xVarK instanceof t7)) {
                if (e0R != null) {
                    wh.p.f("C7", "TAG");
                    e0R.a(q0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    return;
                }
                return;
            }
            t7 t7Var = (t7) xVarK;
            t7Var.H = yaX;
            t7Var.K = q0.T();
            S0 s0S = q0.s();
            s0S.getClass();
            s0S.i = SystemClock.elapsedRealtime();
            q0.u0();
            q0.z0();
            if (e0R != null) {
                wh.p.f("C7", "TAG");
                q0.f(e0R);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e8(C7 c7) {
        super(c7, (byte) 6);
        wh.p.g(c7, "adUnit");
        this.d = new WeakReference(c7);
    }

    public final void c() {
        E0 e0R;
        super.c();
        Q0 q0 = (C7) this.d.get();
        if (q0 != null && (e0R = q0.r()) != null) {
            e0R.a(q0, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    public final void a() {
        C7 c7 = (C7) this.d.get();
        if (c7 == null) {
            b((short) 13);
            return;
        }
        E0 e0R = c7.r();
        if (e0R != null) {
            b(Short.valueOf(c7.c(e0R)));
        }
    }
}
