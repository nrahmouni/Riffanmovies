package com.ironsource.mediationsdk.sdk;

import com.ironsource.mediationsdk.demandOnly.g;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface DemandOnlyIsManagerListener {
    void onInterstitialAdClicked(g gVar);

    void onInterstitialAdClosed(g gVar);

    void onInterstitialAdLoadFailed(IronSourceError ironSourceError, g gVar, long j);

    void onInterstitialAdOpened(g gVar);

    void onInterstitialAdReady(g gVar, long j);

    void onInterstitialAdShowFailed(IronSourceError ironSourceError, g gVar);

    void onInterstitialAdVisible(g gVar);
}
