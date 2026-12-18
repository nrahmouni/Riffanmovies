package com.facebook.video.heroplayer.exocustom;

import android.view.View;
import com.facebook.ads.redexgen.X.pa;
import com.facebook.ads.redexgen.X.pb;
import com.facebook.ads.redexgen.X.pp;
import com.facebook.ads.redexgen.X.pq;
import com.facebook.ads.redexgen.X.ps;
import com.facebook.ads.redexgen.X.pu;
import com.facebook.ads.redexgen.X.px;
import com.facebook.ads.redexgen.X.pz;
import com.facebook.ads.redexgen.X.q0;
import com.facebook.ads.redexgen.X.q2;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class A8 implements pz {
    public static boolean A07;
    public static byte[] A08;
    public static String[] A09 = {"BoSaZzMMCoBoab6kFzr2tWGVTni5", "Vk9jbaVPkS6rtGXBWv67wEIKcLe3GnXQ", "GJsVZyBqNYZRU43kGmqANe", "Uv9MZIJr", "GbPwVrzkFOEMxWNTB1P9oG5CUgrItJXy", "gWutc4DO", "1FOrRj10jdO8", "rnakDij4LZYpzXru71B"};
    public q2 A00;
    public pp A01;
    public pb A02;
    public final pq A04;
    public final ViewpointQeConfig A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final pp A03 = new A9(this);

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-28};
    }

    static {
        A04();
        A07 = false;
    }

    public A8(ViewpointQeConfig viewpointQeConfig, q2 q2Var, pq pqVar) {
        this.A05 = viewpointQeConfig;
        this.A00 = q2Var;
        this.A04 = pqVar;
    }

    public static A8 A01() {
        return new A8(new ViewpointQeConfig(), new AC(), null);
    }

    private void A05(ps psVar, px pxVar, A6 a6) {
        this.A02 = pb.A00(this.A05, psVar, pxVar, a6);
        if (0 != 0) {
            this.A02.A01(null);
        }
        this.A02.A02(this.A03);
        String[] strArr = A09;
        if (strArr[4].charAt(11) == strArr[1].charAt(11)) {
            throw new RuntimeException();
        }
        A09[7] = "2MhPhimmgHBptxasGUILH2";
    }

    private void A06(pa paVar, q0 q0Var) {
        pb pbVar = this.A02;
        if (pbVar != null && paVar != null) {
            if (this.A05.A00 && q0Var != null) {
                pbVar.A04(paVar, q0Var);
            } else {
                pbVar.A03(paVar);
            }
        }
    }

    private void A07(pa paVar, q0 q0Var, pu puVar) {
        pb pbVar = this.A02;
        if (pbVar != null && paVar != null && puVar != null) {
            if (this.A05.A00 && q0Var != null) {
                puVar.A02 = paVar.hashCode() + A02(0, 1, 27) + puVar.A08 + q0Var;
                pbVar.A05(paVar, q0Var, puVar);
            } else {
                pbVar.A06(paVar, puVar);
            }
        }
    }

    public final void A08(View view) {
        A06(view != null ? ViewpointViewNode.A00(view) : null, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public final void A09(View view, pu<?, ?> puVar) {
        A07(view != null ? ViewpointViewNode.A00(view) : null, null, puVar);
    }

    public final void A0A(ps psVar, View view) {
        if (psVar != null && view != null) {
            A05(psVar, new AA(view, this.A00), new C1H(null));
        }
    }
}
