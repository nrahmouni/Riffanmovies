package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.ads.redexgen.X.oL;
import com.facebook.ads.redexgen.X.oN;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9m, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C02309m extends Timeline {
    public static String[] A04 = {"nDkuZZEFG4iGMwbsGEvKBo4ueCI7wxif", "OM6NJOBBZMKrUazjZz4CdR8Ljfz9nzwy", "h9AdYD37MAF4FmuzDOyGIvEw", "VkmtOVI9Gbc78hEhNGIz4LiMtzYnUrU2", "bkWqGplua99PBwc9ED6yZtwvDtuw6KwN", "305DBImSoaz5MlD7g6qLfpiwFg5d3Fl", "QtOjLPNYFNek9UnmHWOFtbeX9w", "y2avdvKeY0dhYPEmFhuJXZmeyR2ks2D4"};
    public final AbstractC0256Am<oN> A00;
    public final AbstractC0256Am<oL> A01;
    public final int[] A02;
    public final int[] A03;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Period> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Am != com.google.common.collect.ImmutableList<com.facebook.ads.androidx.media3.common.Timeline$Window> */
    public C02309m(AbstractC0256Am<oL> abstractC0256Am, AbstractC0256Am<oN> abstractC0256Am2, int[] iArr) {
        C3M.A07(abstractC0256Am.size() == iArr.length);
        this.A01 = abstractC0256Am;
        this.A00 = abstractC0256Am2;
        this.A02 = iArr;
        this.A03 = new int[iArr.length];
        for (int i = 0; i < i; i++) {
            int[] iArr2 = this.A03;
            int i2 = iArr[i];
            iArr2[i2] = i;
        }
    }

    public final int A06() {
        return this.A00.size();
    }

    public final int A07() {
        return this.A01.size();
    }

    public final int A08(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == A0C(z)) {
            if (i2 == 2) {
                return A0B(z);
            }
            return -1;
        }
        if (z) {
            return this.A02[this.A03[i] + 1];
        }
        return i + 1;
    }

    public final int A0A(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final int A0B(boolean z) {
        if (A0N()) {
            return -1;
        }
        if (!z) {
            return 0;
        }
        int[] iArr = this.A02;
        if (A04[1].charAt(22) == 'H') {
            throw new RuntimeException();
        }
        A04[7] = "6ncpOYdEr0xsUZdZBYFnYejLEosAstPL";
        return iArr[0];
    }

    public final int A0C(boolean z) {
        if (A0N()) {
            return -1;
        }
        if (z) {
            return this.A02[A07() - 1];
        }
        return A07() - 1;
    }

    public final oN A0I(int i, oN p, boolean z) {
        oN p2 = this.A00.get(i);
        p.A0G(p2.A03, p2.A04, p2.A00, p2.A01, p2.A02, oN.A00(p2), p2.A05);
        return p;
    }

    public final oL A0L(int i, oL oLVar, long j) {
        oL oLVar2 = this.A01.get(i);
        oLVar.A07(oLVar2.A0C, oLVar2.A09, oLVar2.A0A, oLVar2.A06, oLVar2.A07, oLVar2.A04, oLVar2.A0G, oLVar2.A0D, oLVar2.A08, oLVar2.A02, oLVar2.A03, oLVar2.A00, oLVar2.A01, oLVar2.A05);
        oLVar.A0F = oLVar2.A0F;
        return oLVar;
    }

    public final Object A0M(int i) {
        throw new UnsupportedOperationException();
    }
}
