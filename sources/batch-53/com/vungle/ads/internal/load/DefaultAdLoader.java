package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.APIFailedStatusCodeError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AdRetryActiveError;
import com.vungle.ads.AdRetryError;
import com.vungle.ads.NetworkTimeoutError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.SingleValueMetric;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.Call;
import com.vungle.ads.internal.network.Callback;
import com.vungle.ads.internal.network.Response;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.OMInjector;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import java.net.SocketTimeoutException;
import jc.d;
import jc.e;
import wh.p;

/* JADX INFO: compiled from: DefaultAdLoader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class DefaultAdLoader extends BaseAdLoader {
    public void onAdLoadReady() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultAdLoader(Context context, VungleApiClient vungleApiClient, Executors executors, OMInjector oMInjector, Downloader downloader, PathProvider pathProvider, AdRequest adRequest) {
        super(context, vungleApiClient, executors, oMInjector, downloader, pathProvider, adRequest);
        p.g(context, "context");
        p.g(vungleApiClient, "vungleApiClient");
        p.g(executors, "sdkExecutors");
        p.g(oMInjector, "omInjector");
        p.g(downloader, "downloader");
        p.g(pathProvider, "pathProvider");
        p.g(adRequest, "adRequest");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VungleError retrofitToVungleError(Throwable th) {
        if (th instanceof SocketTimeoutException) {
            return new NetworkTimeoutError();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("ads request fail: ");
        sb.append(th != null ? th.getMessage() : null);
        return new NetworkUnreachable(sb.toString());
    }

    private final void fetchAdMetadata(VungleAdSize vungleAdSize, final Placement placement) {
        if (getVungleApiClient().checkIsRetryAfterActive(placement.getReferenceId())) {
            onAdLoadFailed(new AdRetryActiveError().setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            return;
        }
        Call callRequestAd = getVungleApiClient().requestAd(placement.getReferenceId(), vungleAdSize);
        if (callRequestAd == null) {
            onAdLoadFailed(new NetworkUnreachable("adsCall is null").setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        } else {
            callRequestAd.enqueue(new Callback<AdPayload>() { // from class: com.vungle.ads.internal.load.DefaultAdLoader.fetchAdMetadata.1
                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: onFailure$lambda-1, reason: not valid java name */
                public static final void m11onFailure$lambda1(DefaultAdLoader defaultAdLoader, Throwable th) {
                    p.g(defaultAdLoader, "this$0");
                    defaultAdLoader.onAdLoadFailed(defaultAdLoader.retrofitToVungleError(th).setLogEntry$vungle_ads_release(defaultAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: onResponse$lambda-0, reason: not valid java name */
                public static final void m12onResponse$lambda0(DefaultAdLoader defaultAdLoader, Placement placement2, Response response) {
                    p.g(defaultAdLoader, "this$0");
                    p.g(placement2, "$placement");
                    if (defaultAdLoader.getVungleApiClient().getRetryAfterHeaderValue(placement2.getReferenceId()) > 0) {
                        defaultAdLoader.onAdLoadFailed(new AdRetryError().setLogEntry$vungle_ads_release(defaultAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                        return;
                    }
                    boolean z = false;
                    if (response != null && !response.isSuccessful()) {
                        z = true;
                    }
                    if (z) {
                        defaultAdLoader.onAdLoadFailed(new APIFailedStatusCodeError("ads API: " + response.code()).setLogEntry$vungle_ads_release(defaultAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                        return;
                    }
                    AdPayload adPayload = response != null ? (AdPayload) response.body() : null;
                    if ((adPayload != null ? adPayload.adUnit() : null) == null) {
                        defaultAdLoader.onAdLoadFailed(new AdResponseEmptyError("Ad response is empty").setLogEntry$vungle_ads_release(defaultAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                    } else {
                        defaultAdLoader.handleAdMetaData$vungle_ads_release(adPayload, new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_AD_LOAD));
                    }
                }

                public void onFailure(Call<AdPayload> call, Throwable th) {
                    DefaultAdLoader.this.getSdkExecutors().getBackgroundExecutor().execute(new e(DefaultAdLoader.this, th));
                }

                public void onResponse(Call<AdPayload> call, Response<AdPayload> response) {
                    DefaultAdLoader.this.getSdkExecutors().getBackgroundExecutor().execute(new d(DefaultAdLoader.this, placement, response));
                }
            });
        }
    }

    public void requestAd() {
        fetchAdMetadata(getAdRequest().getRequestAdSize(), getAdRequest().getPlacement());
    }
}
