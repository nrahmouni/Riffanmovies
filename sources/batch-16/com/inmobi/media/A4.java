package com.inmobi.media;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class A4 implements J4 {
    public final /* synthetic */ C4 a;

    public A4(C4 c4) {
        this.a = c4;
    }

    public final void a(View view, Object obj) {
        if (view instanceof Ya) {
            f5 f5Var = this.a.f;
            if (f5Var != null) {
                ((g5) f5Var).a("HtmlAdTracker", "fireImpression");
            }
            ((Ya) view).j();
        }
    }
}
