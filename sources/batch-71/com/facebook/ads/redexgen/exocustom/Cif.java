package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.redexgen.X.MW;
import com.facebook.ads.redexgen.X.N2;
import com.facebook.ads.redexgen.X.Su;
import com.facebook.ads.redexgen.X.Sv;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.Vt;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.if, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class Cif extends Vt {
    public static byte[] A02;
    public final /* synthetic */ MW A00;
    public final /* synthetic */ String A01;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{-77, -65, -78, -66, -62, -78, -69, -80, -58, -84, -80, -82, -67, -67, -74, -69, -76};
    }

    public Cif(MW mw, String str) {
        this.A00 = mw;
        this.A01 = str;
    }

    public final void A07() {
        try {
            MW.A06(this.A00).await();
            synchronized (MW.A00(this.A00)) {
                try {
                    Iterator<String> itKeys = MW.A00(this.A00).A05().keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (MW.A0I(this.A00, this.A01)) {
                            MW.A0D(this.A00, (N2) MW.A00(this.A00).A05().get(next), next, next.equals(this.A01));
                        }
                    }
                    MW.A00(this.A00).A06();
                    MW.A0C(this.A00);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e) {
            Su suA08 = MW.A02(this.A00).A08();
            String encryptedId = A00(0, 17, 22);
            suA08.AAy(encryptedId, Sv.A1B, new Sw(e));
        } catch (JSONException e2) {
            this.A00.A0M();
            Su suA09 = MW.A02(this.A00).A08();
            String encryptedId2 = A00(0, 17, 22);
            suA09.AAy(encryptedId2, Sv.A1A, new Sw(e2));
        }
    }
}
