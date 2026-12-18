package com.ironsource;

import com.ironsource.mediationsdk.config.VersionInfo;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class tb {
    public static final tb a = new tb();

    private tb() {
    }

    public static /* synthetic */ IronSourceError a(tb tbVar, tg tgVar, IronSourceError ironSourceError, int i, Object obj) {
        if ((i & 2) != 0) {
            ironSourceError = null;
        }
        return tbVar.a(tgVar, ironSourceError);
    }

    public static /* synthetic */ IronSourceError a(tb tbVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = VersionInfo.MAVEN_GROUP;
        }
        return tbVar.a(str);
    }

    private final IronSourceError a(tg tgVar, IronSourceError ironSourceError) {
        String strC;
        if (ironSourceError != null) {
            strC = tgVar.c() + " Underlying network error: '" + ironSourceError.getErrorCode() + ':' + ironSourceError.getErrorMessage() + '\'';
        } else {
            strC = tgVar.c();
        }
        return new IronSourceError(tgVar.b(), strC);
    }

    private final IronSourceError a(tg tgVar, String str) {
        if (str == null || str.length() == 0) {
            str = tgVar.c();
        }
        return new IronSourceError(tgVar.b(), str);
    }

    public static /* synthetic */ IronSourceError b(tb tbVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = VersionInfo.MAVEN_GROUP;
        }
        return tbVar.b(str);
    }

    public static /* synthetic */ IronSourceError c(tb tbVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = VersionInfo.MAVEN_GROUP;
        }
        return tbVar.d(str);
    }

    public final IronSourceError a() {
        return a(this, tg.ISErrorInitDecryptionFailure, null, 2, null);
    }

    public final IronSourceError a(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "networkError");
        return a(tg.ISErrorInitNetworkFailed, ironSourceError);
    }

    public final IronSourceError a(String str) {
        return a(tg.ISErrorBannerLoadNoConfig, str);
    }

    public final IronSourceError b() {
        return a(this, tg.ISErrorInitHttpRequestFailed, null, 2, null);
    }

    public final IronSourceError b(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "error");
        return a(tg.ISErrorLoadNetworkFailed, ironSourceError);
    }

    public final IronSourceError b(String str) {
        return a(tg.ISErrorInterstitialLoadNoConfig, str);
    }

    public final IronSourceError c() {
        return a(this, tg.ISErrorInitInvalidResponse, null, 2, null);
    }

    public final IronSourceError c(IronSourceError ironSourceError) {
        wh.p.g(ironSourceError, "networkError");
        return a(tg.ISErrorShowNetworkFailed, ironSourceError);
    }

    public final IronSourceError c(String str) {
        wh.p.g(str, "description");
        return a(tg.ISErrorLoadNetworkFailed, str);
    }

    public final IronSourceError d() {
        return a(this, tg.ISErrorLoadADMDecryptionFailure, null, 2, null);
    }

    public final IronSourceError d(String str) {
        return a(tg.ISErrorRewardedLoadNoConfig, str);
    }

    public final IronSourceError e() {
        return a(this, tg.ISErrorLoadADMEmptyServerData, null, 2, null);
    }

    public final IronSourceError f() {
        return a(this, tg.ISErrorLoadADMEmptyWaterfall, null, 2, null);
    }

    public final IronSourceError g() {
        return a(this, tg.ISErrorLoadADMInvalidConfigurationForRequestedNetwork, null, 2, null);
    }

    public final IronSourceError h() {
        return a(this, tg.ISErrorLoadADMInvalidJSON, null, 2, null);
    }

    public final IronSourceError i() {
        return a(this, tg.ISErrorLoadADMNoAuctionID, null, 2, null);
    }

    public final IronSourceError j() {
        return a(this, tg.ISErrorLoadADMNoConfigurationForRequestedNetwork, null, 2, null);
    }

    public final IronSourceError k() {
        return a(this, tg.ISErrorLoadBannerNetworkViewIsNull, null, 2, null);
    }

    public final IronSourceError l() {
        return a(this, tg.ISErrorLoadBannerNotSupportedSize, null, 2, null);
    }

    public final IronSourceError m() {
        return a(this, tg.ISErrorLoadBannerSizeIsNull, null, 2, null);
    }

    public final IronSourceError n() {
        return a(this, tg.ISErrorLoadBiddingInNonBidding, null, 2, null);
    }

    public final IronSourceError o() {
        return a(this, tg.ISErrorLoadInstanceNotInInitResponse, null, 2, null);
    }

    public final IronSourceError p() {
        return a(this, tg.ISErrorLoadNoAdFormatConfigurations, null, 2, null);
    }

    public final IronSourceError q() {
        return a(this, tg.ISErrorLoadNullADM, null, 2, null);
    }

    public final IronSourceError r() {
        return a(this, tg.ISErrorLoadSDKNotInitialized, null, 2, null);
    }

    public final IronSourceError s() {
        return a(this, tg.ISErrorLoadTimedOut, null, 2, null);
    }

    public final IronSourceError t() {
        return a(this, tg.ISErrorShowNotReadyToShowAd, null, 2, null);
    }
}
