package com.facebook.ads.redexgen.X;

import android.graphics.Rect;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class VN {
    public static String[] A02 = {"P6MYZTOvDAaFen8GvswQ7TN6uAA4LWVv", "hYZBnkN7eg3Goj1fCi2fLRcc1xaBLP0T", "hgTfm2gsKyXruwHhjUk", "Xl5p6SNgJSz0NngEgDitAc249tQNQ8ta", "gXDmJbn0MXLGD1TV1woO3x4WUye", "irvXIfdrm7YhWQVUx8qen3XIyPBMomv3", "r42H5ZZ7hG", "IBnhtff"};
    public final Rect A00 = new Rect();
    public final Rect A01 = new Rect();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public static boolean A00(pu<UE, UJ> puVar) {
        if (((UE) puVar.A06).A05()) {
            return ((UJ) puVar.A07).A07();
        }
        if (!((UE) puVar.A06).A06()) {
            return true;
        }
        return ((UJ) puVar.A07).A06();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0070 */
    /* JADX WARN: Code duplicated, block: B:24:0x0084 */
    /* JADX WARN: Code duplicated, block: B:30:0x009d */
    /* JADX WARN: Code duplicated, block: B:32:0x00a7 */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    private boolean A01(pu<UE, UJ> puVar, pk pkVar) {
        boolean z;
        int i;
        int i2;
        float fA9P = -1.0f;
        try {
            fA9P = pkVar.A9P(puVar);
        } catch (IllegalStateException unused) {
        }
        if (A02[6].length() == 7) {
            throw new RuntimeException();
        }
        A02[5] = "l0GJDJ6h98NWCV6pJLy8cxtVoo076bMe";
        if (fA9P > 0.0f && A00(puVar)) {
            return true;
        }
        if (((UE) puVar.A06).A00().getGlobalVisibleRect(this.A01) && this.A01.bottom - this.A01.top > 0 && A00(puVar)) {
            return true;
        }
        pkVar.A9O(this.A00);
        if (A02[2].length() != 2) {
            A02[2] = "WH3ZGQ";
            pkVar.A85(puVar, this.A01);
            if (this.A00.bottom - this.A00.top > 0) {
                i = this.A01.bottom;
                i2 = this.A00.top;
                if (A02[7].length() != 7) {
                    throw new RuntimeException();
                }
                A02[1] = "8dStYXDidh9UFB7oEkGa7ohf6JNszk5F";
                z = i - i2 > 0;
            }
            return !z && A00(puVar);
        }
        pkVar.A85(puVar, this.A01);
        if (this.A00.bottom - this.A00.top > 0) {
            i = this.A01.bottom;
            i2 = this.A00.top;
            if (A02[7].length() != 7) {
                throw new RuntimeException();
            }
            A02[1] = "8dStYXDidh9UFB7oEkGa7ohf6JNszk5F";
            if (i - i2 > 0) {
            }
        }
        if (z) {
        }
        if (z) {
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public final void A02(pu<UE, UJ> puVar, pk pkVar) {
        if (((UJ) puVar.A07).A04() && A01(puVar, pkVar)) {
            ((UJ) puVar.A07).A01();
            ((UE) puVar.A06).A02().ABP(((UE) puVar.A06).A03(), ((UE) puVar.A06).A04());
        }
        if (((UJ) puVar.A07).A05() && U7.A1g(((UE) puVar.A06).A01())) {
            ((UJ) puVar.A07).A02();
            ((UE) puVar.A06).A02().AB7(((UE) puVar.A06).A03(), ((UE) puVar.A06).A04());
        }
    }
}
