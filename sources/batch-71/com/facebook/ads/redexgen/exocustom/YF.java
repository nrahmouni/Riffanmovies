package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import android.view.View;
import com.facebook.ads.redexgen.X.N9;
import com.facebook.ads.redexgen.X.UZ;
import com.facebook.ads.redexgen.X.Ua;
import com.facebook.ads.redexgen.X.Vl;
import com.facebook.ads.redexgen.X.WN;
import com.facebook.ads.redexgen.X.WQ;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class YF implements View.OnClickListener {
    public final /* synthetic */ N9 A00;
    public final /* synthetic */ Ua A01;
    public final /* synthetic */ InterfaceC0002Xn A02;
    public final /* synthetic */ YG A03;
    public final /* synthetic */ String A04;

    public YF(YG yg, Ua ua, InterfaceC0002Xn interfaceC0002Xn, String str, N9 n9) {
        this.A03 = yg;
        this.A01 = ua;
        this.A02 = interfaceC0002Xn;
        this.A04 = str;
        this.A00 = n9;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            this.A01.A04(UZ.A0A, null);
            if (this.A03.A01.A0O(this.A03.A02.A02(), true)) {
                this.A02.AAf(this.A04, this.A00);
            } else if (!TextUtils.isEmpty(this.A00.A00())) {
                WN.A0O(new WN(), this.A03.A02, WQ.A00(this.A00.A00()), this.A04);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
