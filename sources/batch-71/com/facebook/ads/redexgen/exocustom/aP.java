package com.facebook.ads.redexgen.exocustom;

import android.text.TextUtils;
import com.facebook.ads.redexgen.X.SQ;
import com.facebook.ads.redexgen.X.Sn;
import com.facebook.ads.redexgen.X.So;
import com.facebook.ads.redexgen.X.Sp;
import com.facebook.ads.redexgen.X.Sw;
import com.facebook.ads.redexgen.X.U9;
import com.facebook.ads.redexgen.X.UV;
import com.facebook.ads.redexgen.X.Ud;
import com.facebook.ads.redexgen.X.Vt;
import com.facebook.ads.redexgen.X.X7;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class aP extends Vt {
    public static byte[] A05;
    public final /* synthetic */ int A00;
    public final /* synthetic */ SQ A01;
    public final /* synthetic */ So A02;
    public final /* synthetic */ Sw A03;
    public final /* synthetic */ String A04;

    static {
        A01();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 7);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{115, -97, -64, -67, -48, -62, 123, -66, -51, -68, -50, -61, 123, -67, -64, -66, -68, -48, -50, -64, 123, -50, -96, -55, -47, -60, -51, -54, -55, -56, -64, -55, -49, -97, -68, -49, -68, -85, -51, -54, -47, -60, -65, -64, -51, 123, -55, -54, -49, 123, -60, -55, -59, -64, -66, -49, -64, -65, 113, -121, -116, -119, 62, -121, -111, 62, -116, -109, -118, -118, 63, -109, -106, -106, -101, -90, -101, -95, -96, -109, -98, -111, -101, -96, -104, -95, 116, -119, 116, 124, 127, 116, 117, 127, 120, 114, 119, 124, -122, 126, 114, -122, -125, 116, 118, 120, -26, -28, -26, -21, -24, -106, -119, -121, -109, -106, -120, -125, -120, -123, -104, -123, -122, -123, -105, -119, -59, -72, -60, -56, -72, -58, -57, -78, -68, -73, -115, -113, 124, -114, -109, -118, 127, -104, -102, -121, -103, -98, -107, -118, -124, -120, -108, -119, -118};
    }

    public aP(SQ sq, String str, int i, Sw sw, So so) {
        this.A01 = sq;
        this.A04 = str;
        this.A00 = i;
        this.A03 = sw;
        this.A02 = so;
    }

    public final void A07() {
        String strA03;
        Map mapA5S;
        String strA8D;
        try {
            if (Sp.A0K(this.A01, this.A04, this.A00, this.A03)) {
                return;
            }
            Ud.A08(this.A01, UV.A0A.toString() + A00(0, 1, 50) + this.A04);
            Throwable cause = this.A03.getCause();
            if (cause != null) {
                strA03 = X7.A03(this.A01, cause);
            } else if (U9.A0R(this.A01)) {
                SQ sq = this.A01;
                Throwable deLogExceptionCause = this.A03;
                strA03 = X7.A03(sq, deLogExceptionCause);
            } else {
                strA03 = A00(0, 0, 81) + this.A03.getMessage();
            }
            if (U9.A0V(this.A01)) {
                mapA5S = this.A01.A04().A5S();
            } else if (this.A02 != null) {
                mapA5S = this.A02.A7r();
            } else if (Sp.A02) {
                Sp.A0G(new RuntimeException(A00(1, 57, 84), this.A03));
                mapA5S = new HashMap();
            } else {
                mapA5S = this.A01.A04().A5S();
            }
            mapA5S.put(A00(136, 7, 19), this.A04);
            mapA5S.put(A00(143, 12, 30), String.valueOf(this.A00));
            JSONObject jSONObjectA03 = this.A03.A03();
            if (jSONObjectA03 != null) {
                mapA5S.put(A00(71, 15, 43), jSONObjectA03.toString());
            }
            if ((A00(106, 5, 124).equals(this.A04) || A00(111, 15, 29).equals(this.A04)) && (strA8D = this.A01.A04().A8D()) != null) {
                mapA5S.put(A00(86, 20, 12), strA8D);
            }
            String strA0C = this.A01.A0C();
            if (strA0C != null && !TextUtils.isEmpty(strA0C)) {
                mapA5S.put(A00(126, 10, 76), strA0C);
            }
            Sn sn = (Sn) Sp.A03().get();
            if (sn != null) {
                sn.AKK(strA03, mapA5S, this.A01);
            } else {
                Sp.A0G(new RuntimeException(A00(58, 13, 23)));
            }
        } catch (Throwable t) {
            Sp.A0G(t);
        }
    }
}
