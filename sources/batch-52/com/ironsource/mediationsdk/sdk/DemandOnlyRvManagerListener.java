package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.demandOnly.l;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public interface DemandOnlyRvManagerListener {
    void onRewardedVideoAdClicked(l lVar);

    void onRewardedVideoAdClosed(l lVar);

    void onRewardedVideoAdLoadFailed(IronSourceError ironSourceError, l lVar, long j);

    void onRewardedVideoAdOpened(l lVar);

    void onRewardedVideoAdRewarded(l lVar);

    void onRewardedVideoAdShowFailed(IronSourceError ironSourceError, l lVar);

    void onRewardedVideoAdVisible(l lVar);

    void onRewardedVideoLoadSuccess(l lVar, long j);
}
