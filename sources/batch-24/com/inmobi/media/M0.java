package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class M0 extends Lambda implements vh.l {
    public final /* synthetic */ Q0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M0(Q0 q0) {
        super(1);
        this.a = q0;
    }

    public final Object invoke(Object obj) {
        c4 c4Var = (c4) obj;
        wh.p.g(c4Var, "it");
        f5 f5Var = this.a.j;
        if (f5Var != null) {
            String strE = Q0.e();
            wh.p.f(strE, "<get-TAG>(...)");
            ((g5) f5Var).b(strE, "load with retry failed - max retry reached - No network");
        }
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, tc.a(c4Var));
        return ih.s.a;
    }
}
