package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.Q8;
import com.facebook.ads.redexgen.X.QO;
import com.facebook.ads.redexgen.X.QP;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class gB extends Q8 {
    public gB(QO qo) {
        super(qo, null);
    }

    public final int A06() {
        return ((Q8) this).A02.A0Z();
    }

    public final int A07() {
        return ((Q8) this).A02.A0Z() - ((Q8) this).A02.A0f();
    }

    public final int A08() {
        return ((Q8) this).A02.A0f();
    }

    public final int A09() {
        return ((Q8) this).A02.A0a();
    }

    public final int A0A() {
        return ((Q8) this).A02.A0i();
    }

    public final int A0B() {
        return (((Q8) this).A02.A0Z() - ((Q8) this).A02.A0i()) - ((Q8) this).A02.A0f();
    }

    public final int A0C(View view) {
        return ((Q8) this).A02.A0l(view) + ((QP) view.getLayoutParams()).bottomMargin;
    }

    public final int A0D(View view) {
        QP qp = (QP) view.getLayoutParams();
        return ((Q8) this).A02.A0n(view) + qp.topMargin + qp.bottomMargin;
    }

    public final int A0E(View view) {
        QP qp = (QP) view.getLayoutParams();
        return ((Q8) this).A02.A0o(view) + qp.leftMargin + qp.rightMargin;
    }

    public final int A0F(View view) {
        return ((Q8) this).A02.A0q(view) - ((QP) view.getLayoutParams()).topMargin;
    }

    public final int A0G(View view) {
        ((Q8) this).A02.A1G(view, true, ((Q8) this).A01);
        return ((Q8) this).A01.bottom;
    }

    public final int A0H(View view) {
        ((Q8) this).A02.A1G(view, true, ((Q8) this).A01);
        return ((Q8) this).A01.top;
    }

    public final void A0J(int i) {
        ((Q8) this).A02.A12(i);
    }
}
