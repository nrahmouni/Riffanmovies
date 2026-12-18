package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.AdError;
import com.facebook.ads.redexgen.X.NG;
import com.facebook.ads.redexgen.X.NH;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public class C0252hk implements NG {
    public static String[] A07 = {"LaTcnwnUfzgLTffZJQ1IPucRbglpEgMo", "12hOZJfgSqwHBnuTqXHxpHxEQ0NbZO7A", "Dr9pHE3G5odEHWCsCqxBSNpdFpwa86Mh", "MDWd5GjifHIGoqp8wS2KmhLcZ8", "Ozio236b3SA3ZtX", "C3UkekSSOdUqAnfYGByVev7l4a4YpLBv", "Q070rE4WAmrDPncHn0R1JG2tySYrh7TO", ""};
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC0263hy A01;
    public final /* synthetic */ C0261hw A02;
    public final /* synthetic */ NG A03;
    public final /* synthetic */ NH A04;
    public final /* synthetic */ dL A05;
    public final /* synthetic */ EnumSet A06;

    public C0252hk(NH nh, dL dLVar, AbstractC0263hy abstractC0263hy, C0261hw c0261hw, int i, NG ng, EnumSet enumSet) {
        this.A04 = nh;
        this.A05 = dLVar;
        this.A01 = abstractC0263hy;
        this.A02 = c0261hw;
        this.A00 = i;
        this.A03 = ng;
        this.A06 = enumSet;
    }

    private final void A00() {
        if (this.A00 + 1 >= this.A02.A1u()) {
            return;
        }
        NH.A07(this.A04, this.A05, this.A06, this.A02, this.A02.A1x(this.A00 + 1), this.A00 + 1, this.A03);
    }

    public final void ACF(AdError adError) {
        if (this.A00 == 0) {
            this.A03.ACF(adError);
        }
    }

    public final void ACG() {
        this.A05.A01().AIU(this.A01.A25(), this.A02.A1y());
        if (this.A00 == 0) {
            NG ng = this.A03;
            String[] strArr = A07;
            if (strArr[5].charAt(13) != strArr[6].charAt(13)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A07;
            strArr2[3] = "Mfrds6r17BKRZSfVfcuH4MZ0YR";
            strArr2[4] = "cdrsota1fCopt7F";
            ng.ACG();
        }
        A00();
    }

    public final void AGo() {
        if (this.A00 == 0) {
            this.A03.AGo();
        }
    }

    public final void AJm() {
        if (this.A00 == 0) {
            this.A03.AJm();
        }
    }
}
