package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class Oa extends Lambda implements vh.l {
    public final /* synthetic */ Ya a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Oa(Ya ya) {
        super(1);
        this.a = ya;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Ya ya = this.a;
        f5 f5Var = ya.i;
        if (f5Var != null) {
            String str = Ya.P0;
            wh.p.f(str, "TAG");
            ((g5) f5Var).c(str, "onRenderProcessGone");
        }
        ya.getListener().a(ya, zBooleanValue);
        return ih.s.a;
    }
}
