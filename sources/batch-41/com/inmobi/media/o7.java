package com.inmobi.media;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class o7 implements rd {
    public final /* synthetic */ t7 a;

    public o7(t7 t7Var) {
        this.a = t7Var;
    }

    @Override // com.inmobi.media.rd
    public final void a(View view, boolean z) {
        Z0 z0;
        wh.p.g(view, "view");
        t7 t7Var = this.a;
        if (z) {
            t7Var.p();
            return;
        }
        d8 d8VarH = t7Var.h();
        if (d8VarH == null || (z0 = d8VarH.l) == null) {
            return;
        }
        z0.a();
    }
}
