package com.inmobi.media;

import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class P3 extends Md {
    public final /* synthetic */ RelativeLayout.LayoutParams a;

    public P3(RelativeLayout.LayoutParams layoutParams) {
        this.a = layoutParams;
    }

    @Override // com.inmobi.media.Md
    public final void a(I9 i9, Od od) {
        wh.p.g(i9, "orientation");
        wh.p.g(od, "finalInsets");
        y2.a(od, this.a, i9);
    }
}
