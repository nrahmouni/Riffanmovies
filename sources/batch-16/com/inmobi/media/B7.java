package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class B7 extends Lambda implements vh.l {
    public final /* synthetic */ C7 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B7(C7 c7) {
        super(1);
        this.a = c7;
    }

    public final Object invoke(Object obj) {
        c4 c4Var = (c4) obj;
        wh.p.g(c4Var, "it");
        this.a.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE), true, tc.a(c4Var));
        return ih.s.a;
    }
}
