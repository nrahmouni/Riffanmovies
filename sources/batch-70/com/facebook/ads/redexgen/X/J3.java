package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class J3 implements Zo {
    public final /* synthetic */ C0018Is A00;

    public J3(C0018Is c0018Is) {
        this.A00 = c0018Is;
    }

    public final void ADT(Zn zn) {
        if (this.A00.A02 != null && zn.A00() != null) {
            this.A00.A02.setImageBitmap(zn.A00());
            this.A00.A02.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.A00.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }
}
