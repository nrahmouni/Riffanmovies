package com.inmobi.media;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class y8 implements rd {
    public final /* synthetic */ A8 a;

    public y8(A8 a8) {
        this.a = a8;
    }

    @Override // com.inmobi.media.rd
    public final void a(View view, boolean z) {
        Z0 z0;
        wh.p.g(view, "view");
        A8 a8 = this.a;
        if (z) {
            a8.p();
        } else {
            d8 d8VarH = a8.h();
            if (d8VarH != null && (z0 = d8VarH.l) != null) {
                z0.a();
            }
        }
        this.a.a(view, z);
    }
}
