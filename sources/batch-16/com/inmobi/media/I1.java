package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class I1 extends Lambda implements vh.a {
    public final /* synthetic */ K1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I1(K1 k1) {
        super(0);
        this.a = k1;
    }

    public final Object invoke() {
        K1 k1 = this.a;
        f5 f5Var = ((Q0) k1).j;
        if (f5Var != null) {
            String strA = K1.a(k1);
            wh.p.f(strA, "access$getTAG$p(...)");
            ((g5) f5Var).a(strA, "loadWithRetry success");
        }
        K1.b(this.a);
        return ih.s.a;
    }
}
