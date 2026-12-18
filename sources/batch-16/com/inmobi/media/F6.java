package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class F6 extends Lambda implements vh.l {
    public final /* synthetic */ G6 a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F6(G6 g6, Context context) {
        super(1);
        this.a = g6;
        this.b = context;
    }

    public final Object invoke(Object obj) {
        z6 z6Var = (z6) obj;
        wh.p.g(z6Var, "it");
        G6 g6 = this.a;
        g6.a(this.b, g6.a, z6Var);
        return ih.s.a;
    }
}
