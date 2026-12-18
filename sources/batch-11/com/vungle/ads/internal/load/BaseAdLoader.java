package com.vungle.ads.internal.load;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdPayloadError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.AssetDownloadError;
import com.vungle.ads.AssetRequestError;
import com.vungle.ads.AssetResponseDataError;
import com.vungle.ads.IndexHtmlError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.InvalidEventIdError;
import com.vungle.ads.InvalidTemplateURLError;
import com.vungle.ads.MraidJsError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.OmSdkJsError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.SingleValueMetric;
import com.vungle.ads.TemplateUnzipError;
import com.vungle.ads.TimeIntervalMetric;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.network.TpatRequest;
import com.vungle.ads.internal.network.TpatSender;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.OMInjector;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.JobRunner;
import com.vungle.ads.internal.task.ResendTpatJob;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.LogEntry;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.UnzipUtility;
import com.vungle.ads.internal.util.Utils;
import fi.y;
import ih.h;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import jc.b;
import jc.c;
import kotlin.LazyThreadSafetyMode;
import vh.a;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: BaseAdLoader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class BaseAdLoader {
    public static final Companion Companion = new Companion(null);
    private static final String DOWNLOADED_FILE_NOT_FOUND = "Downloaded file not found!";
    private static final String TAG = "BaseAdLoader";
    private final List<AdAsset> adAssets;
    private AdLoaderCallback adLoaderCallback;
    private TimeIntervalMetric adOptionalDownloadDurationMetric;
    private final AdRequest adRequest;
    private TimeIntervalMetric adRequiredDownloadDurationMetric;
    private AdPayload advertisement;
    private TimeIntervalMetric assetDownloadDurationMetric;
    private final Context context;
    private final AtomicLong downloadCount;
    private final AtomicLong downloadRequiredCount;
    private final Downloader downloader;
    private AtomicBoolean fullyDownloaded;
    private LogEntry logEntry;
    private SingleValueMetric mainVideoSizeMetric;
    private AtomicBoolean notifyFailed;
    private AtomicBoolean notifySuccess;
    private final OMInjector omInjector;
    private final PathProvider pathProvider;
    private AtomicBoolean requiredAssetDownloaded;
    private final Executors sdkExecutors;
    private SingleValueMetric templateHtmlSizeMetric;
    private SingleValueMetric templateSizeMetric;
    private final VungleApiClient vungleApiClient;

    /* JADX INFO: compiled from: BaseAdLoader.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    private final boolean injectMraidJS(File file) {
        try {
            File file2 = new File(file.getPath(), "mraid.js");
            File file3 = new File(this.pathProvider.getJsAssetDir(ConfigManager.INSTANCE.getMraidJsVersion()), "mraid.min.js");
            if (file3.exists()) {
                th.i.s(file3, file2, true, 0, 4, null);
                return true;
            }
            new MraidJsError(Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST, "mraid js source file not exist.").setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        } catch (Exception e2) {
            Logger.Companion.e(TAG, "Failed to inject mraid.js: " + e2.getMessage());
            new MraidJsError(Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED, "Failed to copy mraid js to ad folder: " + e2.getMessage()).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean processVmTemplate(AdAsset adAsset, AdPayload adPayload) {
        if (adPayload == null || adAsset.getStatus() != AdAsset.Status.DOWNLOAD_SUCCESS) {
            return false;
        }
        if (adAsset.getLocalPath().length() == 0) {
            return false;
        }
        File file = new File(adAsset.getLocalPath());
        if (!fileIsValid(file, adAsset)) {
            return false;
        }
        File destinationDir = getDestinationDir(adPayload);
        if (destinationDir == null || !destinationDir.isDirectory()) {
            Logger.Companion.e(TAG, "Unable to access Destination Directory");
            return false;
        }
        if (adAsset.getFileType() == AdAsset.FileType.ZIP && !unzipFile(file, destinationDir)) {
            return false;
        }
        if (adPayload.omEnabled()) {
            try {
                this.omInjector.init();
                this.omInjector.injectJsFiles$vungle_ads_release(destinationDir);
            } catch (Exception e2) {
                Logger.Companion.e(TAG, "Failed to inject OMSDK: " + e2.getMessage());
                new OmSdkJsError(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED, "Failed to inject OMSDK: " + e2.getMessage()).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            }
        }
        boolean zInjectMraidJS = injectMraidJS(destinationDir);
        FileUtility.printDirectoryTree(destinationDir);
        return zInjectMraidJS;
    }

    public abstract void onAdLoadReady();

    public abstract void requestAd();

    public BaseAdLoader(Context context, VungleApiClient vungleApiClient, Executors executors, OMInjector oMInjector, Downloader downloader, PathProvider pathProvider, AdRequest adRequest) {
        p.g(context, "context");
        p.g(vungleApiClient, "vungleApiClient");
        p.g(executors, "sdkExecutors");
        p.g(oMInjector, "omInjector");
        p.g(downloader, "downloader");
        p.g(pathProvider, "pathProvider");
        p.g(adRequest, "adRequest");
        this.context = context;
        this.vungleApiClient = vungleApiClient;
        this.sdkExecutors = executors;
        this.omInjector = oMInjector;
        this.downloader = downloader;
        this.pathProvider = pathProvider;
        this.adRequest = adRequest;
        this.downloadCount = new AtomicLong(0L);
        this.downloadRequiredCount = new AtomicLong(0L);
        this.notifySuccess = new AtomicBoolean(false);
        this.notifyFailed = new AtomicBoolean(false);
        this.adAssets = new ArrayList();
        this.fullyDownloaded = new AtomicBoolean(true);
        this.requiredAssetDownloaded = new AtomicBoolean(true);
        this.mainVideoSizeMetric = new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
        this.templateSizeMetric = new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.TEMPLATE_ZIP_SIZE);
        this.templateHtmlSizeMetric = new SingleValueMetric(Sdk.SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
        this.assetDownloadDurationMetric = new TimeIntervalMetric(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
        this.adRequiredDownloadDurationMetric = new TimeIntervalMetric(Sdk.SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS);
        this.adOptionalDownloadDurationMetric = new TimeIntervalMetric(Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void downloadAssets() {
        this.assetDownloadDurationMetric.markStart();
        this.adRequiredDownloadDurationMetric.markStart();
        this.adOptionalDownloadDurationMetric.markStart();
        this.downloadCount.set(this.adAssets.size());
        AtomicLong atomicLong = this.downloadRequiredCount;
        List<AdAsset> list = this.adAssets;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((AdAsset) obj).isRequired()) {
                arrayList.add(obj);
            }
        }
        atomicLong.set(arrayList.size());
        for (AdAsset adAsset : this.adAssets) {
            DownloadRequest downloadRequest = new DownloadRequest(getAssetPriority(adAsset), adAsset, this.logEntry);
            if (downloadRequest.isTemplate()) {
                downloadRequest.startRecord();
            }
            this.downloader.download(downloadRequest, getAssetDownloadListener());
        }
    }

    private final AssetDownloadListener getAssetDownloadListener() {
        return new AssetDownloadListener() { // from class: com.vungle.ads.internal.load.BaseAdLoader$assetDownloadListener$1
            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: onError$lambda-0, reason: not valid java name */
            public static final void m30onError$lambda0(BaseAdLoader baseAdLoader, DownloadRequest downloadRequest, AssetDownloadListener.DownloadError downloadError) {
                p.g(baseAdLoader, "this$0");
                p.g(downloadRequest, "$downloadRequest");
                baseAdLoader.fullyDownloaded.set(false);
                if (downloadRequest.getAsset().isRequired()) {
                    baseAdLoader.requiredAssetDownloaded.set(false);
                }
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to download assets. required=");
                sb.append(downloadRequest.getAsset().isRequired());
                sb.append(" reason=");
                sb.append(downloadError != null ? Integer.valueOf(downloadError.getReason()) : null);
                sb.append(" cause=");
                sb.append(downloadError != null ? downloadError.getCause() : null);
                String string = sb.toString();
                if (downloadRequest.getAsset().isRequired() && baseAdLoader.downloadRequiredCount.decrementAndGet() <= 0) {
                    baseAdLoader.onAdLoadFailed(new AssetDownloadError(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, string).setLogEntry$vungle_ads_release(baseAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                    baseAdLoader.cancel();
                } else if (baseAdLoader.downloadCount.decrementAndGet() <= 0) {
                    baseAdLoader.onAdLoadFailed(new AssetDownloadError(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, string).setLogEntry$vungle_ads_release(baseAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: onSuccess$lambda-1, reason: not valid java name */
            public static final void m31onSuccess$lambda1(File file, BaseAdLoader$assetDownloadListener$1 baseAdLoader$assetDownloadListener$1, DownloadRequest downloadRequest, BaseAdLoader baseAdLoader) {
                p.g(file, "$file");
                p.g(baseAdLoader$assetDownloadListener$1, "this$0");
                p.g(downloadRequest, "$downloadRequest");
                p.g(baseAdLoader, "this$1");
                if (!file.exists()) {
                    baseAdLoader$assetDownloadListener$1.onError(new AssetDownloadListener.DownloadError(-1, new IOException("Downloaded file not found!"), AssetDownloadListener.DownloadError.ErrorReason.Companion.getFILE_NOT_FOUND_ERROR()), downloadRequest);
                    return;
                }
                AdAsset asset = downloadRequest.getAsset();
                asset.setFileSize(file.length());
                asset.setStatus(AdAsset.Status.DOWNLOAD_SUCCESS);
                if (downloadRequest.isTemplate()) {
                    downloadRequest.stopRecord();
                    SingleValueMetric singleValueMetric = downloadRequest.isHtmlTemplate() ? baseAdLoader.templateHtmlSizeMetric : baseAdLoader.templateSizeMetric;
                    singleValueMetric.setValue(Long.valueOf(file.length()));
                    AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(singleValueMetric, baseAdLoader.getLogEntry$vungle_ads_release(), asset.getServerPath());
                } else if (downloadRequest.isMainVideo()) {
                    baseAdLoader.mainVideoSizeMetric.setValue(Long.valueOf(file.length()));
                    AnalyticsClient.INSTANCE.logMetric$vungle_ads_release(baseAdLoader.mainVideoSizeMetric, baseAdLoader.getLogEntry$vungle_ads_release(), asset.getServerPath());
                }
                AdPayload advertisement$vungle_ads_release = baseAdLoader.getAdvertisement$vungle_ads_release();
                if (advertisement$vungle_ads_release != null) {
                    advertisement$vungle_ads_release.updateAdAssetPath(asset);
                }
                if (downloadRequest.isTemplate() && !baseAdLoader.processVmTemplate(asset, baseAdLoader.getAdvertisement$vungle_ads_release())) {
                    baseAdLoader.fullyDownloaded.set(false);
                    if (asset.isRequired()) {
                        baseAdLoader.requiredAssetDownloaded.set(false);
                    }
                }
                if (asset.isRequired() && baseAdLoader.downloadRequiredCount.decrementAndGet() <= 0) {
                    if (!baseAdLoader.requiredAssetDownloaded.get()) {
                        baseAdLoader.onAdLoadFailed(new AssetDownloadError(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, "Failed to download required assets.").setLogEntry$vungle_ads_release(baseAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                        baseAdLoader.cancel();
                        return;
                    }
                    baseAdLoader.onRequiredDownloadCompleted();
                }
                if (baseAdLoader.downloadCount.decrementAndGet() <= 0) {
                    if (baseAdLoader.fullyDownloaded.get()) {
                        baseAdLoader.onDownloadCompleted(baseAdLoader.getAdRequest());
                    } else {
                        baseAdLoader.onAdLoadFailed(new AssetDownloadError(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR, "Failed to download assets.").setLogEntry$vungle_ads_release(baseAdLoader.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                    }
                }
            }

            public void onError(AssetDownloadListener.DownloadError downloadError, DownloadRequest downloadRequest) {
                p.g(downloadRequest, "downloadRequest");
                Logger.Companion companion = Logger.Companion;
                StringBuilder sb = new StringBuilder();
                sb.append("onError called: reason ");
                sb.append(downloadError != null ? Integer.valueOf(downloadError.getReason()) : null);
                sb.append("; cause ");
                sb.append(downloadError != null ? downloadError.getCause() : null);
                companion.e("BaseAdLoader", sb.toString());
                this.this$0.getSdkExecutors().getBackgroundExecutor().execute(new b(this.this$0, downloadRequest, downloadError));
            }

            public void onSuccess(File file, DownloadRequest downloadRequest) {
                p.g(file, "file");
                p.g(downloadRequest, "downloadRequest");
                this.this$0.getSdkExecutors().getBackgroundExecutor().execute(new c(file, this, downloadRequest, this.this$0));
            }
        };
    }

    private final File getDestinationDir(AdPayload adPayload) {
        return this.pathProvider.getDownloadsDirForAd(adPayload.eventId());
    }

    public static /* synthetic */ void handleAdMetaData$vungle_ads_release$default(BaseAdLoader baseAdLoader, AdPayload adPayload, SingleValueMetric singleValueMetric, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAdMetaData");
        }
        if ((i & 2) != 0) {
            singleValueMetric = null;
        }
        baseAdLoader.handleAdMetaData$vungle_ads_release(adPayload, singleValueMetric);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: loadAd$lambda-0, reason: not valid java name */
    public static final void m28loadAd$lambda0(BaseAdLoader baseAdLoader) {
        p.g(baseAdLoader, "this$0");
        baseAdLoader.requestAd();
    }

    private final void onAdReady() {
        AdPayload adPayload = this.advertisement;
        if (adPayload == null || this.notifyFailed.get() || !this.notifySuccess.compareAndSet(false, true)) {
            return;
        }
        onAdLoadReady();
        AdLoaderCallback adLoaderCallback = this.adLoaderCallback;
        if (adLoaderCallback != null) {
            adLoaderCallback.onSuccess(adPayload);
        }
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        final Context context = this.context;
        m29onAdReady$lambda3$lambda2(kotlin.b.a(LazyThreadSafetyMode.SYNCHRONIZED, new a<JobRunner>() { // from class: com.vungle.ads.internal.load.BaseAdLoader$onAdReady$lambda-3$$inlined$inject$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.task.JobRunner, java.lang.Object] */
            public final JobRunner invoke() {
                return ServiceLocator.Companion.getInstance(context).getService(JobRunner.class);
            }
        })).execute(ResendTpatJob.Companion.makeJobInfo());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void onDownloadCompleted(AdRequest adRequest) {
        Logger.Companion.d(TAG, "All download completed " + adRequest);
        AdPayload adPayload = this.advertisement;
        if (adPayload != null) {
            adPayload.setAssetFullyDownloaded();
        }
        onAdReady();
        this.assetDownloadDurationMetric.markEnd();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, this.assetDownloadDurationMetric, this.logEntry, null, 4, null);
        this.adOptionalDownloadDurationMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(analyticsClient, this.adOptionalDownloadDurationMetric, this.logEntry, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRequiredDownloadCompleted() {
        this.adRequiredDownloadDurationMetric.markEnd();
        AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, this.adRequiredDownloadDurationMetric, this.logEntry, null, 4, null);
        onAdReady();
    }

    private final boolean unzipFile(File file, File file2) {
        final ArrayList arrayList = new ArrayList();
        for (AdAsset adAsset : this.adAssets) {
            if (adAsset.getFileType() == AdAsset.FileType.ASSET) {
                arrayList.add(adAsset.getLocalPath());
            }
        }
        try {
            UnzipUtility unzipUtility = UnzipUtility.INSTANCE;
            String path = file.getPath();
            String path2 = file2.getPath();
            p.f(path2, "destinationDir.path");
            unzipUtility.unzip(path, path2, new UnzipUtility.Filter() { // from class: com.vungle.ads.internal.load.BaseAdLoader.unzipFile.1
                public boolean matches(String str) {
                    if (str == null || str.length() == 0) {
                        return true;
                    }
                    File file3 = new File(str);
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        File file4 = new File(it.next());
                        if (p.b(file4, file3)) {
                            return false;
                        }
                        String path3 = file3.getPath();
                        p.f(path3, "toExtract.path");
                        if (y.O(path3, file4.getPath() + File.separator, false, 2, null)) {
                            return false;
                        }
                    }
                    return true;
                }
            });
            if (new File(file2.getPath(), "index.html").exists()) {
                FileUtility.delete(file);
                return true;
            }
            new IndexHtmlError(Sdk.SDKError.Reason.INVALID_INDEX_URL, "Failed to retrieve indexFileUrl from the Ad").setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        } catch (Exception e2) {
            new TemplateUnzipError("Unzip failed: " + e2.getMessage()).setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
            return false;
        }
    }

    public final void cancel() {
        this.downloader.cancelAll();
    }

    public final AdRequest getAdRequest() {
        return this.adRequest;
    }

    public final AdPayload getAdvertisement$vungle_ads_release() {
        return this.advertisement;
    }

    public final Context getContext() {
        return this.context;
    }

    public final LogEntry getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    public final PathProvider getPathProvider() {
        return this.pathProvider;
    }

    public final Executors getSdkExecutors() {
        return this.sdkExecutors;
    }

    public final VungleApiClient getVungleApiClient() {
        return this.vungleApiClient;
    }

    public final void handleAdMetaData$vungle_ads_release(AdPayload adPayload, SingleValueMetric singleValueMetric) {
        List loadAdUrls;
        p.g(adPayload, "advertisement");
        this.advertisement = adPayload;
        adPayload.setLogEntry$vungle_ads_release(this.logEntry);
        LogEntry logEntry = this.logEntry;
        if (logEntry != null) {
            logEntry.setEventId$vungle_ads_release(adPayload.eventId());
        }
        LogEntry logEntry2 = this.logEntry;
        if (logEntry2 != null) {
            logEntry2.setCreativeId$vungle_ads_release(adPayload.getCreativeId());
        }
        LogEntry logEntry3 = this.logEntry;
        if (logEntry3 != null) {
            logEntry3.setAdSource$vungle_ads_release(adPayload.getAdSource());
        }
        LogEntry logEntry4 = this.logEntry;
        if (logEntry4 != null) {
            logEntry4.setMediationName$vungle_ads_release(adPayload.getMediationName());
        }
        LogEntry logEntry5 = this.logEntry;
        if (logEntry5 != null) {
            logEntry5.setVmVersion$vungle_ads_release(adPayload.getViewMasterVersion());
        }
        ConfigPayload configPayloadConfig = adPayload.config();
        if (configPayloadConfig != null) {
            ConfigManager.INSTANCE.initWithConfig$vungle_ads_release(this.context, configPayloadConfig, false, singleValueMetric);
        }
        VungleError vungleErrorValidateAdMetadata = validateAdMetadata(adPayload);
        if (vungleErrorValidateAdMetadata != null) {
            onAdLoadFailed(vungleErrorValidateAdMetadata.setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        File destinationDir = getDestinationDir(adPayload);
        if (destinationDir == null || !destinationDir.isDirectory() || !destinationDir.exists()) {
            onAdLoadFailed(new AssetDownloadError(Sdk.SDKError.Reason.ASSET_WRITE_ERROR, "Invalid directory. " + destinationDir).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        ServiceLocator.Companion companion = ServiceLocator.Companion;
        final Context context = this.context;
        h hVarA = kotlin.b.a(LazyThreadSafetyMode.SYNCHRONIZED, new a<TpatSender>() { // from class: com.vungle.ads.internal.load.BaseAdLoader$handleAdMetaData$$inlined$inject$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.vungle.ads.internal.network.TpatSender, java.lang.Object] */
            public final TpatSender invoke() {
                return ServiceLocator.Companion.getInstance(context).getService(TpatSender.class);
            }
        });
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        if (adUnit != null && (loadAdUrls = adUnit.getLoadAdUrls()) != null) {
            Iterator it = loadAdUrls.iterator();
            while (it.hasNext()) {
                TpatSender.sendTpat$default(m27handleAdMetaData$lambda6(hVarA), new TpatRequest.Builder((String) it.next()).tpatKey("load_ad").withLogEntry(this.logEntry).build(), false, 2, null);
            }
        }
        if (!this.adAssets.isEmpty()) {
            this.adAssets.clear();
        }
        this.adAssets.addAll(adPayload.getDownloadableAssets(destinationDir));
        if (this.adAssets.isEmpty()) {
            onAdLoadFailed(new AssetDownloadError(Sdk.SDKError.Reason.INVALID_ASSET_URL, "No assets to download.").setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
        } else {
            MraidJsLoader.INSTANCE.downloadJs(this.pathProvider, this.downloader, this.sdkExecutors.getBackgroundExecutor(), new MraidJsLoader.DownloadResultListener() { // from class: com.vungle.ads.internal.load.BaseAdLoader$handleAdMetaData$3
                public void onDownloadResult(int i) {
                    if (i == 10 || i == 13) {
                        if (i == 10) {
                            AnalyticsClient.logMetric$vungle_ads_release$default(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.MRAID_DOWNLOAD_JS_RETRY_SUCCESS, 0L, this.this$0.getLogEntry$vungle_ads_release(), null, 10, null);
                        }
                        this.this$0.downloadAssets();
                    } else {
                        AdLoaderCallback adLoaderCallback = this.this$0.adLoaderCallback;
                        if (adLoaderCallback != null) {
                            adLoaderCallback.onFailure(new MraidJsError(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "Failed to download mraid.js."));
                        }
                    }
                }
            }, adPayload);
        }
    }

    public final void loadAd(AdLoaderCallback adLoaderCallback) {
        p.g(adLoaderCallback, "adLoaderCallback");
        this.adLoaderCallback = adLoaderCallback;
        this.sdkExecutors.getBackgroundExecutor().execute(new jc.a(this));
    }

    public final void onAdLoadFailed(VungleError vungleError) {
        AdLoaderCallback adLoaderCallback;
        p.g(vungleError, "error");
        if (this.notifySuccess.get() || !this.notifyFailed.compareAndSet(false, true) || (adLoaderCallback = this.adLoaderCallback) == null) {
            return;
        }
        adLoaderCallback.onFailure(vungleError);
    }

    public final void setAdvertisement$vungle_ads_release(AdPayload adPayload) {
        this.advertisement = adPayload;
    }

    public final void setLogEntry$vungle_ads_release(LogEntry logEntry) {
        this.logEntry = logEntry;
    }

    private final boolean fileIsValid(File file, AdAsset adAsset) {
        if (file.exists() && file.length() == adAsset.getFileSize()) {
            return true;
        }
        return false;
    }

    private final DownloadRequest.Priority getAssetPriority(AdAsset adAsset) {
        if (adAsset.isRequired()) {
            return DownloadRequest.Priority.CRITICAL;
        }
        return DownloadRequest.Priority.HIGHEST;
    }

    private final VungleError getErrorInfo(AdPayload adPayload) {
        Integer errorCode;
        Integer sleep;
        boolean z;
        boolean z2;
        boolean z3;
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        String info = null;
        if (adUnit != null) {
            errorCode = adUnit.getErrorCode();
        } else {
            errorCode = null;
        }
        AdPayload.AdUnit adUnit2 = adPayload.adUnit();
        if (adUnit2 != null) {
            sleep = adUnit2.getSleep();
        } else {
            sleep = null;
        }
        AdPayload.AdUnit adUnit3 = adPayload.adUnit();
        if (adUnit3 != null) {
            info = adUnit3.getInfo();
        }
        String str = "Response error: " + sleep + ", Request failed with error: " + errorCode + ", " + info;
        boolean z4 = false;
        if ((errorCode != null && errorCode.intValue() == 10001) || (errorCode != null && errorCode.intValue() == 10002)) {
            z = true;
        } else {
            z = false;
        }
        if (z || (errorCode != null && errorCode.intValue() == 20001)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || (errorCode != null && errorCode.intValue() == 30001)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 || (errorCode != null && errorCode.intValue() == 30002)) {
            z4 = true;
        }
        if (z4) {
            Sdk.SDKError.Reason reasonForNumber = Sdk.SDKError.Reason.forNumber(errorCode.intValue());
            p.f(reasonForNumber, "forNumber(errorCode)");
            return new AdPayloadError(reasonForNumber, str);
        }
        return new AdPayloadError(Sdk.SDKError.Reason.PLACEMENT_SLEEP, str);
    }

    private final VungleError getTemplateError(AdPayload adPayload) {
        AdPayload.TemplateSettings templateSettings;
        String templateURL;
        String vmURL;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String url;
        String url2;
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        if (adUnit != null) {
            templateSettings = adUnit.getTemplateSettings();
        } else {
            templateSettings = null;
        }
        if (templateSettings == null) {
            return new AssetResponseDataError("Missing template settings");
        }
        Map cacheableReplacements = templateSettings.getCacheableReplacements();
        if (adPayload.isNativeTemplateType()) {
            if (cacheableReplacements != null) {
                AdPayload.CacheableReplacement cacheableReplacement = (AdPayload.CacheableReplacement) cacheableReplacements.get("MAIN_IMAGE");
                if (cacheableReplacement != null) {
                    url = cacheableReplacement.getUrl();
                } else {
                    url = null;
                }
                if (url == null) {
                    return new NativeAssetError("Unable to load null main image.");
                }
                AdPayload.CacheableReplacement cacheableReplacement2 = (AdPayload.CacheableReplacement) cacheableReplacements.get("VUNGLE_PRIVACY_ICON_URL");
                if (cacheableReplacement2 != null) {
                    url2 = cacheableReplacement2.getUrl();
                } else {
                    url2 = null;
                }
                if (url2 == null) {
                    return new NativeAssetError("Unable to load null privacy image.");
                }
            }
        } else {
            AdPayload.AdUnit adUnit2 = adPayload.adUnit();
            if (adUnit2 != null) {
                templateURL = adUnit2.getTemplateURL();
            } else {
                templateURL = null;
            }
            AdPayload.AdUnit adUnit3 = adPayload.adUnit();
            if (adUnit3 != null) {
                vmURL = adUnit3.getVmURL();
            } else {
                vmURL = null;
            }
            if (templateURL != null && templateURL.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (vmURL != null && vmURL.length() != 0) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z4) {
                    return new InvalidTemplateURLError("Failed to prepare null vmURL or templateURL for downloading.");
                }
            }
            if (templateURL != null && templateURL.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && !Utils.INSTANCE.isUrlValid(templateURL)) {
                return new AssetRequestError("Failed to load template: " + templateURL);
            }
            if (vmURL != null && vmURL.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!z3 && !Utils.INSTANCE.isUrlValid(vmURL)) {
                return new AssetRequestError("Failed to load vm url: " + vmURL);
            }
        }
        if (cacheableReplacements != null) {
            Iterator it = cacheableReplacements.entrySet().iterator();
            while (it.hasNext()) {
                String url3 = ((AdPayload.CacheableReplacement) ((Map.Entry) it.next()).getValue()).getUrl();
                if (url3 != null && url3.length() != 0) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    return new InvalidAssetUrlError("Invalid asset URL " + url3);
                }
                if (!Utils.INSTANCE.isUrlValid(url3)) {
                    return new AssetRequestError("Invalid asset URL " + url3);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: handleAdMetaData$lambda-6, reason: not valid java name */
    private static final TpatSender m27handleAdMetaData$lambda6(h<TpatSender> hVar) {
        return (TpatSender) hVar.getValue();
    }

    /* JADX INFO: renamed from: onAdReady$lambda-3$lambda-2, reason: not valid java name */
    private static final JobRunner m29onAdReady$lambda3$lambda2(h<? extends JobRunner> hVar) {
        return (JobRunner) hVar.getValue();
    }

    private final VungleError validateAdMetadata(AdPayload adPayload) {
        String strPlacementId;
        boolean z;
        Integer sleep;
        AdPayload.AdUnit adUnit = adPayload.adUnit();
        if (adUnit != null && (sleep = adUnit.getSleep()) != null) {
            sleep.intValue();
            return getErrorInfo(adPayload);
        }
        String referenceId = this.adRequest.getPlacement().getReferenceId();
        AdPayload adPayload2 = this.advertisement;
        String strPlacementId2 = null;
        if (adPayload2 != null) {
            strPlacementId = adPayload2.placementId();
        } else {
            strPlacementId = null;
        }
        if (!p.b(referenceId, strPlacementId)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Requests and responses don't match ");
            AdPayload adPayload3 = this.advertisement;
            if (adPayload3 != null) {
                strPlacementId2 = adPayload3.placementId();
            }
            sb.append(strPlacementId2);
            sb.append('.');
            return new AdResponseEmptyError(sb.toString());
        }
        VungleError templateError = getTemplateError(adPayload);
        if (templateError != null) {
            return templateError;
        }
        if (adPayload.hasExpired()) {
            return new AdExpiredError("The ad markup has expired for playback.");
        }
        String strEventId = adPayload.eventId();
        if (strEventId != null && strEventId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return null;
        }
        return new InvalidEventIdError("Event id is invalid.");
    }
}
