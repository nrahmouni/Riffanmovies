package com.facebook.video.heroplayer.exocustom;

import android.os.Bundle;
import com.facebook.ads.Ad;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.redexgen.X.NZ;
import com.facebook.ads.redexgen.X.Nu;
import com.facebook.ads.redexgen.X.Rb;
import com.facebook.ads.redexgen.X.UA;
import com.facebook.ads.redexgen.X.XG;
import com.facebook.ads.redexgen.X.gl;
import com.facebook.ads.redexgen.X.gm;
import com.facebook.ads.redexgen.X.gw;
import com.facebook.ads.redexgen.X.hD;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6p, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01686p extends hD {
    public static String[] A02 = {"eAQfPHHoyWilLfBxOFaJj1G06pGOxPq", "94FVrmFRVghPmyms9ar5cFWRdDurlkVe", "0NqQX4CUu3LD8PHaDMvmRAbh4clEtoM7", "DpSRaNejvtQ52XA7I6oeLqqk6ldlwRKU", "AVeirdKHq7BiC91JmOFjEM59wAwHTkmS", "1THCMBeh6DIPctxeAaB65wntvUu4aFha", "yEsJBiLTEnojRHdtAiiv5fZXbmAhiMSc", "YuG6RWvr5fcVmyx3SnaQUPOafyGz2fG"};
    public gw A00;
    public final gm A01;

    public C01686p(gm gmVar, String str) {
        super(gmVar.A0B, str, A00(gmVar));
        this.A01 = gmVar;
    }

    public static gl A00(gm gmVar) {
        return new gl(gmVar);
    }

    public final void A08() {
        if (((hD) this).A01.A01) {
            ((hD) this).A05.A5n();
        }
        if (this.A00 != null) {
            this.A00.destroy();
        }
        ((hD) this).A00.AIc(NZ.A03);
    }

    public final void A09() {
        this.A00 = new gw(this.A01, this, A04());
        this.A00.A0J(this.A01.A05, this.A01.A02, this.A01.A08);
    }

    public final void A0D(boolean z) {
        ((hD) this).A05.AJ3(z);
    }

    public final gm A0E() {
        return this.A01;
    }

    public final void A0F(Ad ad, String str, AdExperienceType adExperienceType, boolean z) {
        if (((hD) this).A00.A6M()) {
            return;
        }
        this.A01.A02(ad);
        if (this.A00 != null) {
            this.A00.A0J(str, adExperienceType, z);
            return;
        }
        this.A01.A05 = str;
        this.A01.A02 = adExperienceType;
        this.A01.A08 = z;
        if (UA.A09(((hD) this).A02) && UA.A0B(((hD) this).A02)) {
            if (UA.A0M(str)) {
                A05();
                return;
            } else {
                A09();
                return;
            }
        }
        A09();
    }

    public final void A0G(RewardData rewardData) {
        this.A01.A03 = rewardData;
        if (((hD) this).A01.A01) {
            ((hD) this).A01.A0F(2003, Nu.A00(new Bundle(), rewardData));
        } else if (this.A00 != null) {
            this.A00.A0I(rewardData);
        }
    }

    public final boolean A0H() {
        if (this.A00 != null) {
            return this.A00.A0K();
        }
        return this.A01.A01 > 0 && XG.A00() > this.A01.A01;
    }

    public final boolean A0I() {
        if (this.A00 != null) {
            return this.A00.A0L();
        }
        return ((hD) this).A00.A6h() == NZ.A05;
    }

    public final boolean A0J(Ad ad, RewardedVideoAd.RewardedVideoShowAdConfig rewardedVideoShowAdConfig) {
        int iA00 = ((Rb) rewardedVideoShowAdConfig).A00();
        long jA01 = ((Rb) rewardedVideoShowAdConfig).A01();
        if (((hD) this).A00.A6N()) {
            return false;
        }
        this.A01.A02(ad);
        String[] strArr = A02;
        String str = strArr[7];
        String str2 = strArr[0];
        int length = str.length();
        int appOrientation = str2.length();
        if (length == appOrientation) {
            String[] strArr2 = A02;
            strArr2[5] = "m9KaRECdYgffkM0tCirP5ynC5R03VfN7";
            strArr2[6] = "WVyWW47u948M29zNqYDy5rdzHxlGG88k";
            if (((hD) this).A01.A01) {
                A0A(iA00);
                return true;
            }
            gw gwVar = this.A00;
            String[] strArr3 = A02;
            String str3 = strArr3[2];
            String str4 = strArr3[1];
            int iCharAt = str3.charAt(27);
            int appOrientation2 = str4.charAt(27);
            if (iCharAt != appOrientation2) {
                String[] strArr4 = A02;
                strArr4[7] = "SVQKcBS7FHKRAHC3EplGepZBNeGcwFJ";
                strArr4[0] = "IfCkczTPSOxE6DmqSLPQVuiWAstWVdL";
                if (gwVar != null) {
                    return this.A00.A0M(iA00, jA01);
                }
                this.A00 = new gw(this.A01, this, A04());
                this.A00.A0M(iA00, jA01);
                return false;
            }
        }
        throw new RuntimeException();
    }
}
