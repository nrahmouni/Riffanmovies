package com.facebook.video.heroplayer.exocustom;

import com.facebook.ads.redexgen.X.lj;
import com.facebook.ads.redexgen.X.oH;
import com.facebook.ads.redexgen.X.or;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.94, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class AnonymousClass94 implements lj {
    public int A00;

    @MetaExoPlayerCustomization(type = {"MERGED"}, value = "https://github.com/androidx/media/pull/1742")
    public boolean A01;
    public final int A02;
    public final long[] A03;
    public final or[] A04;
    public final int A05;
    public final oH A06;
    public final int[] A07;

    public AnonymousClass94(oH oHVar, int[] iArr, int i) {
        C3M.A08(iArr.length > 0);
        this.A02 = i;
        this.A06 = (oH) C3M.A01(oHVar);
        this.A05 = iArr.length;
        this.A04 = new or[this.A05];
        for (int i2 = 0; i2 < i; i2++) {
            or[] orVarArr = this.A04;
            int i3 = iArr[i2];
            orVarArr[i2] = oHVar.A08(i3);
        }
        Arrays.sort(this.A04, new Comparator() { // from class: com.facebook.ads.redexgen.X.Dt
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AnonymousClass94.A07((or) obj, (or) obj2);
            }
        });
        this.A07 = new int[this.A05];
        for (int i4 = 0; i4 < i; i4++) {
            int[] iArr2 = this.A07;
            int i5 = oHVar.A07(this.A04[i4]);
            iArr2[i4] = i5;
        }
        int i6 = this.A05;
        this.A03 = new long[i6];
        this.A01 = false;
    }

    public static /* synthetic */ int A07(or orVar, or orVar2) {
        return orVar2.A05 - orVar.A05;
    }

    public void A5p() {
    }

    public void A6C() {
    }

    @Override // com.facebook.video.heroplayer.exocustom.EE
    public final or A83(int i) {
        return this.A04[i];
    }

    @Override // com.facebook.video.heroplayer.exocustom.EE
    public final int A89(int i) {
        return this.A07[i];
    }

    public final or A8u() {
        return this.A04[A8v()];
    }

    @Override // com.facebook.video.heroplayer.exocustom.EE
    public final oH A9D() {
        return this.A06;
    }

    @Override // com.facebook.video.heroplayer.exocustom.EE
    public final int A9y(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.A07[i2];
            if (i3 == i) {
                return i2;
            }
        }
        return -1;
    }

    public void AEc(float f) {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AnonymousClass94 anonymousClass94 = (AnonymousClass94) obj;
        return this.A06 == anonymousClass94.A06 && Arrays.equals(this.A07, anonymousClass94.A07);
    }

    public final int hashCode() {
        if (this.A00 == 0) {
            this.A00 = (System.identityHashCode(this.A06) * 31) + Arrays.hashCode(this.A07);
        }
        return this.A00;
    }

    @Override // com.facebook.video.heroplayer.exocustom.EE
    public final int length() {
        return this.A07.length;
    }
}
