package com.facebook.video.heroplayer.exocustom;

import android.os.Bundle;
import com.facebook.ads.redexgen.X.Tf;
import com.facebook.ads.redexgen.X.U7;
import com.facebook.ads.redexgen.X.US;
import com.facebook.ads.redexgen.X.XJ;
import com.facebook.ads.redexgen.X.dL;
import com.facebook.ads.redexgen.X.dO;
import com.facebook.ads.redexgen.X.dS;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C00833i extends C0321Dc {
    public static String[] A0F = {"r3hDWnB1R9y4pEiKAURNp99h2b", "kj3t6dP2tWSOfb61zMSBvgjhGLqlygll", "", "sX8uIgx32JWe8q5WuLHBMtkPG7d", "ZlH8xHdCAMZsgB23qoj", "6lejLSjHGD", "XsRzuVWfX96s5Dei3zwO9zjz9s6FXTfu", "pCK0u"};
    public int A00;
    public dO A01;
    public boolean A02;
    public final Tf<C00783d> A03;
    public final Tf<C3Y> A04;
    public final Tf<DQ> A05;
    public final Tf<C3Q> A06;
    public final Tf<DL> A07;
    public final Tf<DJ> A08;
    public final Tf<DI> A09;
    public final Tf<DD> A0A;
    public final Tf<DC> A0B;
    public final E1 A0C;
    public final DN A0D;
    public final DE A0E;

    public C00833i(dL dLVar, US us, E1 e1, String str) {
        this(dLVar, us, e1, str, 0, 0, false, null, null);
    }

    public C00833i(dL dLVar, US us, E1 e1, String str, int i, int i2, boolean z, Bundle bundle, Map<String, String> map) {
        super(dLVar, us, e1, str, !e1.A0p(), i, i2, z, bundle, map, new C0320Db(dLVar, e1));
        this.A0E = new DE() { // from class: com.facebook.ads.redexgen.X.3j
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(DF df) {
                this.A00.A0f();
            }
        };
        this.A08 = new C0331Dm(this);
        this.A04 = new C0330Dl(this);
        this.A05 = new C0329Dk(this);
        this.A06 = new C0328Dj(this);
        this.A03 = new C0327Di(this);
        this.A07 = new C0326Dh(this);
        this.A0A = new C0325Dg(this);
        this.A0B = new C0324Df(this);
        this.A09 = new C0336Dr(this);
        this.A0D = new DN() { // from class: com.facebook.ads.redexgen.X.3k
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
            public final void A03(DO r3) {
                this.A00.A00 = this.A00.A0C.getDuration();
            }
        };
        this.A02 = false;
        this.A0C = e1;
        this.A0C.getEventBus().A03(new Tf[]{this.A0E, this.A06, this.A08, this.A05, this.A04, this.A03, this.A07, this.A0A, this.A0B, this.A0D, this.A09});
        if (U7.A2m(dLVar)) {
            this.A01 = new dO(e1, str, z, null);
        }
    }

    public C00833i(dL dLVar, US us, E1 e1, String str, Bundle bundle, Map<String, String> extraParams) {
        this(dLVar, us, e1, str, 0, 0, false, bundle, extraParams);
    }

    @Override // com.facebook.video.heroplayer.exocustom.C0321Dc
    public final void A0n(dS dSVar, Map<String, String> map) {
        super.A0n(dSVar, map);
        if (this.A01 != null && dSVar == dS.A09) {
            Map params = this.A01.A06();
            String[] strArr = A0F;
            if (strArr[0].length() == strArr[3].length()) {
                throw new RuntimeException();
            }
            A0F[2] = "tc9";
            map.putAll(params);
        }
    }

    public final void A0p() {
        C0333Do c0333Do = new C0333Do(this);
        if (this.A0C.A0t()) {
            XJ.A00(c0333Do);
            return;
        }
        E1 e1 = this.A0C;
        String[] strArr = A0F;
        if (strArr[4].length() == strArr[6].length()) {
            throw new RuntimeException();
        }
        A0F[1] = "nFCp2DExxe9bklz52WjNRol8ULAuMoj6";
        e1.getStateHandler().post(c0333Do);
    }
}
