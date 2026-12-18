package com.facebook.ads.redexgen.exocustom;

import android.animation.ObjectAnimator;
import com.facebook.ads.redexgen.X.5q;
import com.facebook.ads.redexgen.X.KL;
import com.facebook.ads.redexgen.X.Vl;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class a2 implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ 5q A00;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 45);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{12, 1, 29, 5, 12};
    }

    public a2(5q r1) {
        this.A00 = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA00 = A00(0, 5, 64);
        if (Vl.A02(this)) {
            return;
        }
        try {
            ((KL) this.A00).A0T.A0F().AJx();
            ObjectAnimator.ofFloat(((KL) this.A00).A0Q, strA00, 1.0f, 0.0f).setDuration(100L).start();
            ObjectAnimator.ofFloat(((KL) this.A00).A0P, strA00, 1.0f, 0.0f).setDuration(100L).start();
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.A00.A09, strA00, 1.0f, 0.0f).setDuration(100L);
            duration.addListener(new a1(this));
            duration.start();
        } catch (Throwable th) {
            Vl.A00(th, this);
        }
    }
}
