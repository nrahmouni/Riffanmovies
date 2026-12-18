package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class u4 extends Ic {
    public final long d;
    public final f5 e;
    public final WeakReference f;
    public K g;

    public final void a(Object obj) {
        byte[] bArr = (byte[]) obj;
        Q0 q0 = (Q0) this.f.get();
        if (q0 == null) {
            return;
        }
        if (this.g != null) {
            f5 f5Var = this.e;
            if (f5Var != null) {
                ((g5) f5Var).d("GetSignalsWorker", "AdUnit " + q0 + " state - FAILED");
            }
            q0.d((byte) 3);
        }
        E0 e0R = q0.r();
        if (e0R == null) {
            return;
        }
        K k = this.g;
        if (k != null) {
            f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                ((g5) f5Var2).a("GetSignalsWorker", "get signals failed", k);
            }
            q0.a(k.b, this.d);
            e0R.b(new InMobiAdRequestStatus(k.a.getStatusCode()));
            return;
        }
        if (bArr != null) {
            q0.b(this.d);
            e0R.a(bArr);
            f5 f5Var3 = this.e;
            if (f5Var3 != null) {
                ((g5) f5Var3).a("GetSignalsWorker", "callback - onRequestCreated");
                return;
            }
            return;
        }
        q0.d((byte) 3);
        f5 f5Var4 = this.e;
        if (f5Var4 != null) {
            ((g5) f5Var4).d("GetSignalsWorker", "AdUnit " + this + " state - FAILED");
        }
        f5 f5Var5 = this.e;
        if (f5Var5 != null) {
            ((g5) f5Var5).b("GetSignalsWorker", "no request created - fail");
        }
        q0.a(13, this.d);
        e0R.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(Q0 q0, long j, f5 f5Var) {
        super(q0, (byte) 2);
        wh.p.g(q0, "adUnit");
        this.d = j;
        this.e = f5Var;
        this.f = new WeakReference(q0);
    }

    public final void c() {
        super.c();
        Q0 q0 = (Q0) this.f.get();
        if (q0 == null) {
            return;
        }
        E0 e0R = q0.r();
        f5 f5Var = this.e;
        if (f5Var != null) {
            ((g5) f5Var).a("GetSignalsWorker", "onOOM");
        }
        if (e0R != null) {
            e0R.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
        }
    }

    public final void a() {
        Q0 q0 = (Q0) this.f.get();
        if ((q0 != null ? q0.H() : null) == null) {
            f5 f5Var = this.e;
            if (f5Var != null) {
                ((g5) f5Var).b("GetSignalsWorker", "OAManager is null");
            }
            b(null);
            return;
        }
        if (q0.r() == null) {
            f5 f5Var2 = this.e;
            if (f5Var2 != null) {
                ((g5) f5Var2).b("GetSignalsWorker", "listener is null");
            }
            b(null);
            return;
        }
        try {
            w9 w9VarH = q0.H();
            b(w9VarH != null ? new x9(w9VarH.a).a() : null);
        } catch (K e) {
            this.g = e;
            b(null);
        }
    }
}
