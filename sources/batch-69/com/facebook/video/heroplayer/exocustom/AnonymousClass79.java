package com.facebook.video.heroplayer.exocustom;

import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.OB;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.Xz;
import com.facebook.ads.redexgen.X.YM;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.i6;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.79, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass79 extends i6 {
    public final dL A00;

    public AnonymousClass79(C0L c0l, List<Qc> list, dL dLVar) {
        super(c0l, list, dLVar);
        this.A00 = dLVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final OB A0F(ViewGroup viewGroup, int i) {
        return new OB(new Xz(this.A00));
    }

    /* JADX INFO: renamed from: A0Q, reason: from bridge method before code generation */
    public final void A0K(OB ob, int i) {
        super.A0Q(ob, i);
        Xz xz = (Xz) ob.A0p();
        YM imageView = (YM) xz.getImageCardView();
        imageView.setImageDrawable(null);
        A0O(imageView, i);
        Qc childAd = (Qc) ((i6) this).A01.get(i);
        childAd.A12().A0L(this.A00);
        childAd.A1O(xz, xz);
    }
}
