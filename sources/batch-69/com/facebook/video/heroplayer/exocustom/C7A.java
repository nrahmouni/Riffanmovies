package com.facebook.video.heroplayer.exocustom;

import android.view.ViewGroup;
import com.facebook.ads.redexgen.X.OB;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.Ur;
import com.facebook.ads.redexgen.X.Xt;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.i6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7A, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C7A extends i6 {
    public final dL A00;
    public final Ur A01;

    public C7A(dL dLVar, C0L c0l, List<Qc> list, Ur ur) {
        super(c0l, list, dLVar);
        this.A00 = dLVar;
        this.A01 = ur == null ? new Ur() : ur;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final OB A0F(ViewGroup viewGroup, int i) {
        return new OB(new Xt(this.A00, this.A01));
    }

    /* JADX INFO: renamed from: A0Q, reason: from bridge method before code generation */
    public final void A0K(OB ob, int i) {
        super.A0Q(ob, i);
        Xt xt = (Xt) ob.A0p();
        A0O(xt.getImageCardView(), i);
        if (((Qc) ((i6) this).A01.get(i)) != null) {
            xt.setTitle(((Qc) ((i6) this).A01.get(i)).getAdHeadline());
            xt.setSubtitle(((Qc) ((i6) this).A01.get(i)).getAdLinkDescription());
            xt.setButtonText(((Qc) ((i6) this).A01.get(i)).getAdCallToAction());
        }
        Qc qc = (Qc) ((i6) this).A01.get(i);
        ArrayList arrayList = new ArrayList();
        arrayList.add(xt);
        qc.A1P(xt, xt, arrayList);
    }
}
