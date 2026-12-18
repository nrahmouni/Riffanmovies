package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Looper;
import com.facebook.ads.redexgen.X.A4;
import com.facebook.ads.redexgen.X.A6;
import com.facebook.ads.redexgen.X.A7;
import com.facebook.ads.redexgen.X.Bg;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0023pb {
    public static C0023pb A03 = null;
    public final A7 A00;
    public final ViewpointRegistry A01;
    public final C0031pm A02;

    public C0023pb(A7 a7, ps psVar, C0031pm c0031pm, ViewpointRegistry viewpointRegistry) {
        this.A00 = a7;
        this.A01 = viewpointRegistry;
        this.A02 = c0031pm;
        psVar.A03(new A4(c0031pm, null));
    }

    public static C0023pb A00(A7 a7, ps psVar, px pxVar, A6 a6) {
        C0023pb localsTestInstance = A03;
        if (localsTestInstance != null) {
            return localsTestInstance;
        }
        ViewpointRegistry viewpointRegistry = new ViewpointRegistry(a7);
        return new C0023pb(a7, psVar, new C0031pm(a7, pxVar, Bg.A00, a6, viewpointRegistry, new Handler(Looper.getMainLooper())), viewpointRegistry);
    }

    public final void A01(pr prVar) {
        this.A02.A0E(prVar);
    }

    public final void A02(pp ppVar) {
        this.A02.A0F(ppVar);
    }

    public final void A03(DspViewableNode dspViewableNode) {
        A04(dspViewableNode, null);
    }

    public final void A04(DspViewableNode dspViewableNode, q0 q0Var) {
        if (this.A00.A00 && q0Var != null) {
            this.A01.A06(dspViewableNode, q0Var);
        } else {
            this.A01.A05(dspViewableNode);
        }
    }

    public final void A05(DspViewableNode dspViewableNode, q0 q0Var, pu puVar) {
        if (this.A00.A00 && q0Var != null) {
            this.A01.A07(dspViewableNode, q0Var, puVar);
        } else {
            this.A01.A08(dspViewableNode, puVar);
        }
    }

    public final void A06(DspViewableNode dspViewableNode, pu puVar) {
        A05(dspViewableNode, null, puVar);
    }
}
