package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.Ad;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAdListener;
import com.facebook.ads.redexgen.X.SN;
import com.facebook.ads.redexgen.X.TL;
import com.facebook.ads.redexgen.X.U7;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public final class C0233gm implements SN {
    public int A00 = -1;
    public long A01 = -1L;
    public AdExperienceType A02;
    public RewardData A03;
    public RewardedVideoAdListener A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public Ad A09;
    public WeakReference<Ad> A0A;
    public final dL A0B;
    public final TL A0C;
    public final String A0D;

    public C0233gm(dL dLVar, String str, Ad ad, TL tl) {
        this.A0B = dLVar;
        this.A0D = str;
        this.A09 = ad;
        this.A0A = new WeakReference<>(ad);
        this.A0C = tl;
        dLVar.A0N(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A00, reason: from bridge method before code generation */
    public final RewardedVideoAdListener A6g() {
        return this.A04;
    }

    public final dL A01() {
        return this.A0B;
    }

    public final void A02(Ad ad) {
        if (ad == null && !U7.A0u(this.A0B)) {
            return;
        }
        this.A09 = ad;
    }

    public final Ad A6c() {
        return this.A09 != null ? this.A09 : this.A0A.get();
    }
}
