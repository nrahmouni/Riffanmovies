package com.vungle.ads.internal.load;

import com.vungle.ads.MraidJsError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.downloader.AssetDownloadListener;
import com.vungle.ads.internal.downloader.DownloadRequest;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.model.AdAsset;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.FileUtility;
import com.vungle.ads.internal.util.Logger;
import com.vungle.ads.internal.util.PathProvider;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import jc.f;
import jc.g;
import jc.h;
import wh.p;

/* JADX INFO: compiled from: MraidJsLoader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class MraidJsLoader {
    public static final int MRAID_AVAILABLE = 13;
    public static final int MRAID_DOWNLOADED = 10;
    public static final int MRAID_DOWNLOAD_FAILED = 12;
    public static final int MRAID_INVALID_ENDPOINT = 11;
    private static final String TAG = "MraidJsLoader";
    public static final MraidJsLoader INSTANCE = new MraidJsLoader();
    private static final AtomicBoolean isDownloading = new AtomicBoolean(false);
    private static final CopyOnWriteArrayList<DownloadResultListener> listeners = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: MraidJsLoader.kt */
    public interface DownloadResultListener {
        void onDownloadResult(int i);
    }

    private MraidJsLoader() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: downloadJs$lambda-1, reason: not valid java name */
    public static final void m23downloadJs$lambda1(DownloadResultListener downloadResultListener, final AdPayload adPayload, PathProvider pathProvider, Downloader downloader, final VungleThreadPoolExecutor vungleThreadPoolExecutor) {
        p.g(pathProvider, "$pathProvider");
        p.g(downloader, "$downloader");
        p.g(vungleThreadPoolExecutor, "$executor");
        try {
            if (downloadResultListener != null) {
                listeners.add(downloadResultListener);
            }
            boolean z = true;
            if (isDownloading.getAndSet(true)) {
                Logger.Companion.w(TAG, "mraid js is downloading, waiting for the previous request.");
                return;
            }
            ConfigManager configManager = ConfigManager.INSTANCE;
            String mraidEndpoint = configManager.getMraidEndpoint();
            if (mraidEndpoint != null && mraidEndpoint.length() != 0) {
                z = false;
            }
            if (z) {
                new MraidJsError(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, "Mraid endpoint is empty").setLogEntry$vungle_ads_release(adPayload != null ? adPayload.getLogEntry$vungle_ads_release() : null).logErrorNoReturnValue$vungle_ads_release();
                INSTANCE.notifyListeners(11);
                return;
            }
            final File file = new File(pathProvider.getJsAssetDir(configManager.getMraidJsVersion()), "mraid.min.js");
            if (file.exists()) {
                Logger.Companion.w(TAG, "mraid js already downloaded");
                INSTANCE.notifyListeners(13);
                return;
            }
            final File jsDir = pathProvider.getJsDir();
            FileUtility.deleteContents(jsDir);
            String str = mraidEndpoint + "/mraid.min.js";
            String absolutePath = file.getAbsolutePath();
            p.f(absolutePath, "mraidJsFile.absolutePath");
            downloader.download(new DownloadRequest(DownloadRequest.Priority.HIGH, new AdAsset("mraid.min.js", str, absolutePath, AdAsset.FileType.ASSET, true), adPayload != null ? adPayload.getLogEntry$vungle_ads_release() : null), new AssetDownloadListener() { // from class: com.vungle.ads.internal.load.MraidJsLoader$downloadJs$1$2
                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: onError$lambda-0, reason: not valid java name */
                public static final void m24onError$lambda0(AssetDownloadListener.DownloadError downloadError, DownloadRequest downloadRequest, AdPayload adPayload2, File file2) {
                    Throwable cause;
                    p.g(downloadRequest, "$downloadRequest");
                    p.g(file2, "$jsPath");
                    try {
                        try {
                            StringBuilder sb = new StringBuilder();
                            sb.append("download mraid js error: ");
                            sb.append(downloadError != null ? Integer.valueOf(downloadError.getServerCode()) : null);
                            sb.append(". Failed to load ");
                            sb.append(downloadRequest.getAsset().getServerPath());
                            sb.append(", reason: ");
                            sb.append((downloadError == null || (cause = downloadError.getCause()) == null) ? null : cause.getMessage());
                            String string = sb.toString();
                            Logger.Companion.d("MraidJsLoader", string);
                            new MraidJsError(Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR, string).setLogEntry$vungle_ads_release(adPayload2 != null ? adPayload2.getLogEntry$vungle_ads_release() : null).logErrorNoReturnValue$vungle_ads_release();
                            FileUtility.deleteContents(file2);
                        } catch (Exception e) {
                            Logger.Companion.e("MraidJsLoader", "Failed to delete js assets", e);
                        }
                    } finally {
                        MraidJsLoader.INSTANCE.notifyListeners(12);
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: onSuccess$lambda-1, reason: not valid java name */
                public static final void m25onSuccess$lambda1(File file2, File file3, AdPayload adPayload2, File file4) {
                    p.g(file2, "$file");
                    p.g(file3, "$mraidJsFile");
                    p.g(file4, "$jsPath");
                    try {
                        if (file2.exists() && file2.length() > 0) {
                            MraidJsLoader.INSTANCE.notifyListeners(10);
                            return;
                        }
                        new MraidJsError(Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED, "Mraid js downloaded but write failure: " + file3.getAbsolutePath()).setLogEntry$vungle_ads_release(adPayload2 != null ? adPayload2.getLogEntry$vungle_ads_release() : null).logErrorNoReturnValue$vungle_ads_release();
                        FileUtility.deleteContents(file4);
                        MraidJsLoader.INSTANCE.notifyListeners(12);
                    } catch (Exception e) {
                        Logger.Companion.e("MraidJsLoader", "Failed to delete js assets", e);
                        MraidJsLoader.INSTANCE.notifyListeners(12);
                    }
                }

                public void onError(AssetDownloadListener.DownloadError downloadError, DownloadRequest downloadRequest) {
                    p.g(downloadRequest, "downloadRequest");
                    vungleThreadPoolExecutor.execute(new g(downloadError, downloadRequest, adPayload, jsDir));
                }

                public void onSuccess(File file2, DownloadRequest downloadRequest) {
                    p.g(file2, "file");
                    p.g(downloadRequest, "downloadRequest");
                    vungleThreadPoolExecutor.execute(new h(file2, file, adPayload, jsDir));
                }
            });
        } catch (Exception e) {
            Logger.Companion.e(TAG, "Failed to download mraid js", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyListeners(int i) {
        Iterator<T> it = listeners.iterator();
        while (it.hasNext()) {
            ((DownloadResultListener) it.next()).onDownloadResult(i);
        }
        listeners.clear();
        isDownloading.set(false);
    }

    public final void downloadJs(PathProvider pathProvider, Downloader downloader, VungleThreadPoolExecutor vungleThreadPoolExecutor, DownloadResultListener downloadResultListener, AdPayload adPayload) {
        p.g(pathProvider, "pathProvider");
        p.g(downloader, "downloader");
        p.g(vungleThreadPoolExecutor, "executor");
        vungleThreadPoolExecutor.execute(new f(downloadResultListener, adPayload, pathProvider, downloader, vungleThreadPoolExecutor));
    }
}
