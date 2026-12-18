package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.redexgen.X.MR;
import com.facebook.ads.redexgen.X.MS;
import com.facebook.ads.redexgen.X.Nw;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.V4;
import com.facebook.ads.redexgen.X.W2;
import com.facebook.ads.redexgen.X.X0;
import com.facebook.ads.redexgen.X.XJ;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class iE extends MR {
    public static byte[] A06;
    public static final String A07;
    public iG A00;
    public V4 A01;
    public boolean A02;
    public final dL A03;
    public final US A04;
    public final AbstractC0045Ze A05;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 53);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A06 = new byte[]{-55, -56, -43, -43, -52, -39};
    }

    static {
        A05();
        A07 = iE.class.getSimpleName();
    }

    public iE(dL dLVar, US us, AbstractC0045Ze abstractC0045Ze, eX eXVar, MS ms, V4 v4) {
        super(dLVar, ms, eXVar);
        this.A04 = us;
        this.A05 = abstractC0045Ze;
        this.A03 = dLVar;
        this.A01 = v4;
    }

    public final void A08(Map<String, String> map) {
        String string;
        if (this.A00 != null && !TextUtils.isEmpty(this.A00.A7G())) {
            this.A03.A0F().A3D();
            Nw.A02(this.A00.A05(), X0.A00(A04(0, 6, 50)));
            this.A04.AB5(this.A00.A7G(), map);
            if (U7.A19(this.A03)) {
                if (this.A01 == V4.A09) {
                    string = AdPlacementType.MEDIUM_RECTANGLE.toString();
                } else {
                    string = AdPlacementType.BANNER.toString();
                }
                W2 w2A00 = W2.A00(this.A03);
                String placementType = this.A00.A7G();
                w2A00.A0E(string, placementType);
            }
        }
    }

    public final synchronized void A09() {
        if (!this.A02 && this.A00 != null) {
            this.A02 = true;
            if (!TextUtils.isEmpty(this.A00.A03())) {
                XJ.A00(new iF(this));
            }
        }
    }

    public final void A0A(iG iGVar) {
        this.A00 = iGVar;
    }
}
