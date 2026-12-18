package com.facebook.ads.redexgen.exocustom;

import android.content.Context;
import android.view.WindowManager;
import com.facebook.ads.redexgen.X.FS;
import com.facebook.ads.redexgen.X.FT;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class lX implements FT {
    public static byte[] A01;
    public final WindowManager A00;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 115);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-7, -21, -16, -26, -15, -7};
    }

    public lX(WindowManager windowManager) {
        this.A00 = windowManager;
    }

    public static lX A00(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(A01(0, 6, 15));
        if (windowManager != null) {
            return new lX(windowManager);
        }
        return null;
    }

    public final void AGn(FS fs) {
        fs.ACz(this.A00.getDefaultDisplay());
    }

    public final void AJl() {
    }
}
