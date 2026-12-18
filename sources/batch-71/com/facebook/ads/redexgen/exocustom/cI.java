package com.facebook.ads.redexgen.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.4K;
import com.facebook.ads.redexgen.X.Vl;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class cI implements View.OnClickListener {
    public static byte[] A01;
    public final /* synthetic */ 4K A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-84, -81, -81, -80, -65, -84, -76, -73, -66};
    }

    public cI(4K r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (Vl.A02(this)) {
            return;
        }
        try {
            if (!4K.A0v(this.A00)) {
                4K.A0g(this.A00, A00(0, 9, 10));
                4K.A0F(this.A00).ABr();
            }
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
