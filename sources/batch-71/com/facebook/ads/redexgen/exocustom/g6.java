package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.QO;
import com.facebook.ads.redexgen.X.QP;
import com.facebook.ads.redexgen.X.Qj;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class g6 implements Qj {
    public final /* synthetic */ QO A00;

    public g6(QO qo) {
        this.A00 = qo;
    }

    public final View A79(int i) {
        return this.A00.A0v(i);
    }

    public final int A7B(View view) {
        return this.A00.A0p(view) + ((QP) view.getLayoutParams()).rightMargin;
    }

    public final int A7C(View view) {
        return this.A00.A0m(view) - ((QP) view.getLayoutParams()).leftMargin;
    }

    public final int A8Y() {
        return this.A00.A0j() - this.A00.A0h();
    }

    public final int A8Z() {
        return this.A00.A0g();
    }
}
