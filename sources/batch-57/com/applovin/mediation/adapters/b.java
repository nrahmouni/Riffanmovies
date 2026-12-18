package com.applovin.mediation.adapters;

import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final /* synthetic */ class b implements OnUserEarnedRewardListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GoogleAdManagerMediationAdapter f208a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(GoogleAdManagerMediationAdapter googleAdManagerMediationAdapter, String str) {
        this.f208a = googleAdManagerMediationAdapter;
        this.b = str;
    }

    public final void onUserEarnedReward(RewardItem rewardItem) {
        GoogleAdManagerMediationAdapter.a(this.f208a, this.b, rewardItem);
    }
}
