package com.facebook.video.heroplayer.exocustom;

import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.KE;
import com.facebook.ads.redexgen.X.QC;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.dH;
import com.facebook.ads.redexgen.X.dL;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0346Eb extends QC<EZ> {
    public final int A00;
    public final dL A01;
    public final KE A02;
    public final List<String> A03;

    public C0346Eb(dL dLVar, List<String> screenshotUrls, int i, KE ke) {
        this.A03 = screenshotUrls;
        this.A00 = i;
        this.A01 = dLVar;
        this.A02 = ke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A01, reason: from bridge method before code generation */
    public final EZ A0F(ViewGroup viewGroup, int i) {
        C0345Ea c0345Ea = new C0345Ea(this.A01);
        if (U7.A1C(this.A01)) {
            c0345Ea.setOnClickListener(new dH(this));
        }
        return new EZ(c0345Ea);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A02, reason: from bridge method before code generation */
    public final void A0K(EZ ez, int i) {
        String str = this.A03.get(i);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int startSpacing = this.A00 * 4;
        if (i != 0) {
            startSpacing = this.A00;
        }
        marginLayoutParams.setMargins(startSpacing, 0, i >= A0B() + (-1) ? this.A00 * 4 : this.A00, 0);
        ez.A0p().setLayoutParams(marginLayoutParams);
        ez.A0p().A00(str);
    }

    public final int A0B() {
        return this.A03.size();
    }
}
