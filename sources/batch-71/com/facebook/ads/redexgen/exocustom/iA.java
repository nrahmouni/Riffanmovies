package com.facebook.ads.redexgen.exocustom;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.facebook.ads.redexgen.X.MP;
import com.facebook.ads.redexgen.X.Mo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/embedded-9.dex */
public abstract class iA implements MP {
    public int A00;
    public long A01;
    public RewardData A02;

    public abstract int A0H();

    public abstract Mo A0I();

    public abstract boolean A0J();

    public final void A00(int i) {
        this.A00 = i;
    }

    public final void A01(long j) {
        this.A01 = j;
    }

    public final void A02(RewardData rewardData) {
        this.A02 = rewardData;
    }

    public final AdPlacementType A8c() {
        return AdPlacementType.REWARDED_VIDEO;
    }
}
