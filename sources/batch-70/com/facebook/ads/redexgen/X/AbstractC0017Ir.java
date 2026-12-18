package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AbstractC0017Ir extends ae {
    public static byte[] A00;

    static {
        A0B();
    }

    public static String A0A(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 22);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0B() {
        A00 = new byte[]{106, 111, 111, 110, 127, 106, 98, 103, 120};
    }

    public abstract void A1P();

    public abstract void A1Q();

    public abstract void A1R();

    public abstract boolean A1S();

    public abstract boolean A1T();

    public AbstractC0017Ir(ai aiVar, boolean z) {
        super(aiVar, z);
        if (U7.A17(aiVar.A06())) {
            if (aiVar.A0C() != null) {
                aiVar.A0C().setCTAClickListener(getCtaButton());
            }
            getTitleDescContainer().setCTAClickListener(getCtaButton());
        }
    }

    public final void A1O() {
        if (U7.A17(((ae) this).A06.A06()) && ((ae) this).A06.A0C() != null) {
            ((ae) this).A06.A0C().setCTAClickListener(getCtaButton());
        }
    }

    public KE getCtaButton() {
        return super.getCtaButton();
    }

    public void setAdDetailsClickListener(Zv zv) {
        if (U7.A17(((ae) this).A06.A06()) && zv != null) {
            zv.setOnClickListener(aV.A03(getCtaButton(), A0A(0, 9, 29)));
        }
    }

    public void setupNativeCtaExtension(cn cnVar) {
    }
}
