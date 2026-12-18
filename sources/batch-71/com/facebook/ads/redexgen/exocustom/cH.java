package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.4Z;
import com.facebook.ads.redexgen.X.7P;
import com.facebook.ads.redexgen.X.Hr;
import com.facebook.ads.redexgen.X.Vl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class cH implements View.OnClickListener {
    public static String[] A01 = {"iIV4C6PCamFbOwLs9osqMP65CW35qHVZ", "vu8ePLRZods6FhLp1sOjcscbCnKQtV0u", "aj5bYqq1P6NsPozz4AKHPhJxq4tExiSQ", "sREORf6VoPUSDy", "tYmkAFK6aojaVt6XrGIUitMYwL", "t5b15Ic4Fw72vyTqFljisKwND31PO9vi", "k2wG1EEpilyBuA", "DdpD6jZ5PRtvRqlim5b1myDycB"};
    public final /* synthetic */ 4Z A00;

    public cH(4Z r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (4Z.A0A(this.A00) instanceof 7P) {
                boolean zA0n = 4Z.A0n(this.A00);
                if (A01[5].charAt(19) != 'i') {
                    throw new RuntimeException();
                }
                A01[5] = "JfKhMnDlcffILoVNGoui3HCKoOWuag6G";
                if (!zA0n) {
                    4Z.A0y(this.A00, true);
                    4Z.A0I(this.A00).ABr();
                    4Z.A0c(this.A00, ((7P) 4Z.A0A(this.A00)).A0M().toString());
                    if (((Hr) this.A00).A06.A0n() >= 0) {
                        4Z.A08(this.A00).postDelayed(4Z.A0K(this.A00), ((Hr) this.A00).A06.A0n());
                    }
                }
                4Z.A0e(this.A00, 4Z.A0n(this.A00) ? false : true);
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
