package com.facebook.video.heroplayer.exocustom;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.redexgen.X.KZ;
import com.facebook.ads.redexgen.X.aL;
import com.facebook.ads.redexgen.X.dL;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0345Ea extends aL {
    public final ImageView A00;
    public final dL A01;

    public C0345Ea(dL dLVar) {
        super(dLVar);
        this.A01 = dLVar;
        this.A00 = new ImageView(dLVar);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final void A00(String str) {
        KZ downloadImageTask = new KZ(this.A00, this.A01);
        downloadImageTask.A04();
        downloadImageTask.A07(str);
    }
}
