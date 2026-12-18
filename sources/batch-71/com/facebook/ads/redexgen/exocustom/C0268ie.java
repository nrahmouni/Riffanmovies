package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.MW;
import com.facebook.ads.redexgen.X.N2;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.Vt;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ie, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0268ie extends Vt {
    public static byte[] A02;
    public final /* synthetic */ MW A00;
    public final /* synthetic */ String A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 19);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{36, 48, 39, 51, 55, 39, 44, 33, 59, 29, 33, 35, 50, 50, 43, 44, 37};
    }

    public C0268ie(MW mw, String str) {
        this.A00 = mw;
        this.A01 = str;
    }

    public final void A07() {
        String strA00 = A00(0, 17, 81);
        try {
            MW.A06(this.A00).await();
            if (MW.A0I(this.A00, this.A01)) {
                ((N2) MW.A00(this.A00).A05().get(this.A01)).A04((int) (System.currentTimeMillis() / 1000));
                MW.A00(this.A00).A07(this.A01);
                MW.A00(this.A00).A06();
                MW.A0C(this.A00);
            }
        } catch (InterruptedException e) {
            MW.A02(this.A00).A08().AAy(strA00, Sv.A1B, new Sw(e));
        } catch (JSONException e2) {
            this.A00.A0M();
            MW.A02(this.A00).A08().AAy(strA00, Sv.A1A, new Sw(e2));
        }
    }
}
