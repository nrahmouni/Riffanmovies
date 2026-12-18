package com.inmobi.media;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class N5 extends Lambda implements vh.a {
    public final /* synthetic */ Q5 a;
    public final /* synthetic */ short b;

    public final Object invoke() {
        I6.a((byte) 2, "InMobiInterstitial", "RenderProcess of the WebView has crashed. Please create another adUnit");
        f5 f5Var = ((Q0) this.a).j;
        if (f5Var != null) {
            String strE = Q5.e();
            wh.p.f(strE, "access$getTAG$cp(...)");
            ((g5) f5Var).b(strE, "RenderProcess of the WebView has crashed. Please create another adUnit");
        }
        this.a.a(true, this.b);
        Q5.a(this.a, null);
        return ih.s.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N5(Q5 q5, short s) {
        super(0);
        this.a = q5;
        this.b = s;
    }
}
