package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.Mp;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.hm;
import com.facebook.ads.redexgen.X.hy;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.74, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class AnonymousClass74 extends hy {
    public static byte[] A00 = null;
    public static final long serialVersionUID = 5751287062553772012L;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 49);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{52, 59, 46, 51, 44, 63};
    }

    public AnonymousClass74(List<Mp> list) {
        super(list);
    }

    public static AnonymousClass74 A00(JSONObject jSONObject, dL dLVar) {
        AnonymousClass74 anonymousClass74 = new AnonymousClass74(hy.A08(jSONObject, dLVar, new hm()));
        anonymousClass74.A29(jSONObject);
        anonymousClass74.A1I(A01(0, 6, 107));
        return anonymousClass74;
    }

    public final int A0l() {
        return 0;
    }

    public final int A0m() {
        return 0;
    }
}
