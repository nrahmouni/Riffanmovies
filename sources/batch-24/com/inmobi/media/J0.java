package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.InMobiAdRequestStatus;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class J0 extends ab {
    public final /* synthetic */ Q0 a;

    public static final void a(Q0 q0) {
        wh.p.g(q0, "this$0");
        q0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, (short) 43);
    }

    public J0(Q0 q0) {
        this.a = q0;
    }

    public static final void b(Q0 q0) {
        wh.p.g(q0, "this$0");
        q0.q = true;
        q0.f();
    }

    public final void f(Ya ya) {
        wh.p.g(ya, "renderView");
        if (2 == this.a.Q()) {
            this.a.q0();
        }
    }

    public final void g(Ya ya) {
        wh.p.g(ya, "renderView");
        new Handler(Looper.getMainLooper()).post(new z6.i0(this.a));
    }

    public final void h(Ya ya) {
        wh.p.g(ya, "renderView");
        if (2 == this.a.Q()) {
            new Handler(Looper.getMainLooper()).post(new z6.h0(this.a));
        }
    }

    public final void a(rc rcVar) {
        wh.p.g(rcVar, "telemetryOnAdImpression");
        this.a.a(rcVar);
    }
}
