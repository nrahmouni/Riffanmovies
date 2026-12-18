package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class J1 extends Lambda implements vh.l {
    public final /* synthetic */ K1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J1(K1 k1) {
        super(1);
        this.a = k1;
    }

    public final Object invoke(Object obj) {
        c4 c4Var = (c4) obj;
        wh.p.g(c4Var, "it");
        K1 k1 = this.a;
        f5 f5Var = k1.j;
        if (f5Var != null) {
            String str = k1.M;
            wh.p.f(str, "access$getTAG$p(...)");
            ((g5) f5Var).b(str, "loadWithRetry error - " + c4Var);
        }
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, tc.a(c4Var));
        return ih.s.a;
    }
}
