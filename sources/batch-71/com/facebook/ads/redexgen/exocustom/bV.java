package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.Is;
import com.facebook.ads.redexgen.X.Vl;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class bV implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ Is A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{23, 19, 31, 25, 27};
    }

    public bV(Is is) {
        this.A00 = is;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            Is.A0e(this.A00, A00(0, 5, 62));
            if (Is.A0H(this.A00).A0E() != null) {
                Is.A0H(this.A00).A0E().ABr();
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
