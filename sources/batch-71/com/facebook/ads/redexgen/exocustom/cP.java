package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.4K;
import com.facebook.ads.redexgen.X.7P;
import com.facebook.ads.redexgen.X.Hr;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class cP implements View.OnClickListener {
    public static String[] A01 = {"oF0UQSO2UkB0Fs6pC959r9dzDMlb", "cSj6PPi", "9MOBOvfZoPMufYmvf8w", "3DUooxDMnkOJWQGgSnbPARGlSWVzZXnv", "xtRq8IID5uSiAOfe9JKkWOxw4I", "dgOA0KJAxphsFM42TDGlvfhDF1ut8VW0", "Hk9WFArlgjOkwb9sMy", "wD"};
    public final /* synthetic */ 4K A00;

    public cP(4K r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (4K.A06(this.A00) instanceof 7P) {
                if (!4K.A0v(this.A00)) {
                    4K.A0F(this.A00).ABr();
                    4K.A0z(this.A00, true);
                    4K.A0f(this.A00, ((7P) 4K.A06(this.A00)).A0M().toString());
                    long jA0n = ((Hr) this.A00).A06.A0n();
                    if (A01[1].length() != 7) {
                        throw new RuntimeException();
                    }
                    String[] strArr = A01;
                    strArr[5] = "6Dfgyk2EWniD4mtjwsck8hBHMm74mFyH";
                    strArr[3] = "XIgrh0tmG1tVXTW5TWFgdcEwNBgdKHOC";
                    if (jA0n >= 0) {
                        4K.A04(this.A00).postDelayed(4K.A0H(this.A00), ((Hr) this.A00).A06.A0n());
                    }
                }
                4K.A0i(this.A00, 4K.A0v(this.A00) ? false : true);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
