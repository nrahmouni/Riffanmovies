package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class g7 extends Lambda implements vh.l {
    public final /* synthetic */ int[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7(int[] iArr) {
        super(1);
        this.a = iArr;
    }

    public final Object invoke(Object obj) {
        b2 b2Var = (b2) obj;
        wh.p.g(b2Var, "event");
        return Boolean.valueOf(jh.n.t(this.a, b2Var.a));
    }
}
