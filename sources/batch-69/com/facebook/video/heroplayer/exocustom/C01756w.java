package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.MP;
import com.facebook.ads.redexgen.X.MQ;
import com.facebook.ads.redexgen.X.NT;
import com.facebook.ads.redexgen.X.NU;
import com.facebook.ads.redexgen.X.Qc;
import com.facebook.ads.redexgen.X.TC;
import com.facebook.ads.redexgen.X.TE;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.ex;
import com.facebook.ads.redexgen.X.hM;
import com.facebook.ads.redexgen.X.hN;
import com.facebook.ads.redexgen.X.hQ;
import com.facebook.ads.redexgen.X.iN;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01756w extends hQ {
    public static byte[] A00;
    public static String[] A01 = {"5V5lzA70kRKZvNcqBnXwT00Z041t6ONl", "kRuh8LYE7MIIox", "vbi5lrus1TtIcXopJBSqGum5Kl452Sg0", "JcNQ6WafPgnmx1aBDePIhrwzaceROyrU", "60x4BO5hhvvMWgz", "65jgyaanPJJ2TdYJaJc79ygQBnrUrWFq", "zOX7nuTxFizV3LeqTcyyEc2wd", "PvIxiwPRiyIOar7lINjn4bFuW"};

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 124);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A00 = new byte[]{42, 47, 107, 34, 56, 107, 37, 36, 63, 107, 57, 46, 42, 47, 50, 107, 36, 57, 107, 42, 39, 57, 46, 42, 47, 50, 107, 47, 34, 56, 59, 39, 42, 50, 46, 47, 20, 21, 28, 17, 9};
    }

    static {
        A03();
    }

    public C01756w(dL dLVar, NT nt) {
        super(dLVar, nt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> A01(long j) {
        HashMap map = new HashMap();
        map.put(A00(36, 5, 12), String.valueOf(System.currentTimeMillis() - j));
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05(List<String> trackingUrls, Map<String, String> extraData) {
        if (trackingUrls != null) {
            boolean zIsEmpty = trackingUrls.isEmpty();
            if (A01[3].charAt(25) != 'c') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[6] = "86KHDrV9NKgfIZAVdUdv4tP2w";
            strArr[7] = "hnWt117Y9rLxZfnYOmFuZ36IL";
            if (zIsEmpty) {
                return;
            }
            Iterator<String> it = trackingUrls.iterator();
            while (it.hasNext()) {
                new ex(((hQ) this).A0B, extraData).execute(it.next());
            }
        }
    }

    public final void A0P() {
        iN iNVar = (iN) ((hQ) this).A01;
        if (iNVar.A0R()) {
            MQ mq = ((hQ) this).A07;
            if (A01[3].charAt(25) != 'c') {
                throw new RuntimeException();
            }
            A01[4] = "SmlVqZ";
            if (mq != null) {
                ((hQ) this).A07.A0B(iNVar);
                return;
            }
            return;
        }
        throw new IllegalStateException(A00(0, 36, 55));
    }

    public final void A0R(MP mp, TE te, TC tc, NU nu) {
        iN iNVar = (iN) mp;
        long jCurrentTimeMillis = System.currentTimeMillis();
        hN hNVar = new hN(this, nu, iNVar, jCurrentTimeMillis, tc);
        A0H().postDelayed(hNVar, te.A05().A05());
        iNVar.A0L(((hQ) this).A0B, new hM(this, hNVar, jCurrentTimeMillis, tc), ((hQ) this).A09, nu, Qc.A0K());
    }
}
