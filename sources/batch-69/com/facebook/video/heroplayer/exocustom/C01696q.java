package com.facebook.video.heroplayer.exocustom;

import android.os.Bundle;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.RewardData;
import com.facebook.ads.redexgen.X.NZ;
import com.facebook.ads.redexgen.X.Nf;
import com.facebook.ads.redexgen.X.Nu;
import com.facebook.ads.redexgen.X.UA;
import com.facebook.ads.redexgen.X.XG;
import com.facebook.ads.redexgen.X.gt;
import com.facebook.ads.redexgen.X.gv;
import com.facebook.ads.redexgen.X.gz;
import com.facebook.ads.redexgen.X.hD;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C01696q extends hD {
    public static final Nf A02 = new gt();
    public gz A00;
    public final gv A01;

    public C01696q(gv gvVar, String str) {
        super(gvVar.A05(), str, A02.A5L(gvVar));
        this.A01 = gvVar;
    }

    public final void A08() {
        if (this.A00 != null) {
            this.A00.destroy();
        }
        ((hD) this).A00.AIc(NZ.A03);
    }

    public final void A09() {
        this.A00 = new gz(this.A01, this, A04());
        this.A00.A0G(this.A01.A0B(), this.A01.A07());
    }

    public final void A0D(boolean z) {
        ((hD) this).A05.AJ3(z);
    }

    public final void A0E(InterstitialAd interstitialAd, EnumSet<CacheFlag> cacheFlags, String str) {
        if (((hD) this).A00.A6M()) {
            return;
        }
        this.A01.A0D(interstitialAd);
        if (this.A00 != null) {
            this.A00.A0G(cacheFlags, str);
            return;
        }
        this.A01.A0K(cacheFlags);
        this.A01.A0H(str);
        if (UA.A09(((hD) this).A02) && UA.A0A(((hD) this).A02)) {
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

    public final void A0F(RewardData rewardData) {
        this.A01.A0F(rewardData);
        if (((hD) this).A01.A01) {
            ((hD) this).A01.A0F(1013, Nu.A00(new Bundle(), rewardData));
        }
    }

    public final boolean A0G() {
        if (this.A00 != null) {
            return this.A00.A0H();
        }
        return this.A01.A00() > 0 && XG.A00() > this.A01.A00();
    }

    public final boolean A0H() {
        if (this.A00 != null) {
            return this.A00.A0I();
        }
        return ((hD) this).A00.A6h() == NZ.A05;
    }

    public final boolean A0I(InterstitialAd interstitialAd, InterstitialAd.InterstitialShowAdConfig interstitialShowAdConfig) {
        if (((hD) this).A00.A6N()) {
            return false;
        }
        this.A01.A0D(interstitialAd);
        if (((hD) this).A01.A01) {
            A0A(-1);
            return true;
        }
        if (this.A00 != null) {
            return this.A00.A0J();
        }
        this.A00 = new gz(this.A01, this, A04());
        this.A00.A0J();
        return false;
    }
}
