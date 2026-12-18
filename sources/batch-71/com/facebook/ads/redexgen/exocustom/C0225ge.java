package com.facebook.ads.redexgen.exocustom;

import android.graphics.drawable.Drawable;
import com.facebook.ads.redexgen.X.OE;
import com.facebook.ads.redexgen.X.OF;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ge, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0225ge implements OF {
    public Drawable A00;
    public final /* synthetic */ OE A01;

    public C0225ge(OE oe) {
        this.A01 = oe;
    }

    public final Drawable A76() {
        return this.A00;
    }

    public final OE A77() {
        return this.A01;
    }

    public final boolean A8i() {
        return this.A01.getPreventCornerOverlap();
    }

    public final boolean A9J() {
        return this.A01.getUseCompatPadding();
    }

    public final void AIa(Drawable drawable) {
        this.A00 = drawable;
        this.A01.setBackgroundDrawable(drawable);
    }

    public final void AJ1(int i, int i2, int i3, int i4) {
        this.A01.A05.set(i, i2, i3, i4);
        OE.A04(this.A01, this.A01.A04.left + i, this.A01.A04.top + i2, this.A01.A04.right + i3, this.A01.A04.bottom + i4);
    }
}
