package com.facebook.ads.redexgen.exocustom;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.RQ;
import com.facebook.ads.redexgen.X.RS;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class fZ implements RQ {
    public final /* synthetic */ ImageView A00;
    public final /* synthetic */ RS A01;
    public final /* synthetic */ Qc A02;

    public fZ(RS rs, ImageView imageView, Qc qc) {
        this.A01 = rs;
        this.A00 = imageView;
        this.A02 = qc;
    }

    public final void ADU(Drawable drawable) {
        Qc.A0f(drawable, this.A00);
        this.A02.A1K(drawable);
    }
}
