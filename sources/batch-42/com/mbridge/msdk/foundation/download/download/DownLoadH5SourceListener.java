package com.mbridge.msdk.foundation.download.download;

import android.text.TextUtils;
import com.ironsource.mediationsdk.config.VersionInfo;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.o0;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class DownLoadH5SourceListener implements H5DownLoadManager.IOnDownLoadH5Source {
    private static String TAG = "DownLoadH5SourceListener";
    private CopyOnWriteArrayList<H5DownLoadManager.ZipDownloadListener> listeners;
    private ConcurrentMap<String, DownLoadH5SourceListener> mResDownloadingMap;
    private String mUrl;
    private ResourceManager resourceManager;

    public void onStart() {
    }

    public void onFailed(String str) {
        try {
            ConcurrentMap<String, DownLoadH5SourceListener> concurrentMap = this.mResDownloadingMap;
            if (concurrentMap == null) {
                for (H5DownLoadManager.ZipDownloadListener zipDownloadListener : this.listeners) {
                    if (zipDownloadListener != null) {
                        zipDownloadListener.onFailed(this.mUrl, "mResDownloadingMap  is null");
                        this.listeners.remove(zipDownloadListener);
                    }
                }
                return;
            }
            if (concurrentMap.containsKey(this.mUrl)) {
                this.mResDownloadingMap.remove(this.mUrl);
            }
            for (H5DownLoadManager.ZipDownloadListener zipDownloadListener2 : this.listeners) {
                if (zipDownloadListener2 != null) {
                    zipDownloadListener2.onFailed(this.mUrl, str);
                    this.listeners.remove(zipDownloadListener2);
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            try {
                str = e.getMessage();
            } catch (Throwable th) {
                o0.b(TAG, th.getMessage(), th);
            }
        }
    }

    public void onSuccess(String str, byte[] bArr, String str2) {
        String message = VersionInfo.MAVEN_GROUP;
        try {
            ConcurrentMap<String, DownLoadH5SourceListener> concurrentMap = this.mResDownloadingMap;
            if (concurrentMap == null) {
                for (H5DownLoadManager.ZipDownloadListener zipDownloadListener : this.listeners) {
                    if (zipDownloadListener != null) {
                        zipDownloadListener.onFailed(str2, "mResDownloadingMap  is null");
                        this.listeners.remove(zipDownloadListener);
                    }
                }
                return;
            }
            if (concurrentMap.containsKey(str2)) {
                this.mResDownloadingMap.remove(str2);
            }
            if (bArr == null || bArr.length <= 0) {
                message = "response data is error";
            } else {
                String strSaveResFile = this.resourceManager.saveResFile(str2, bArr);
                if (TextUtils.isEmpty(strSaveResFile)) {
                    for (H5DownLoadManager.ZipDownloadListener zipDownloadListener2 : this.listeners) {
                        if (zipDownloadListener2 != null) {
                            zipDownloadListener2.onSuccess(str2, VersionInfo.MAVEN_GROUP, false);
                            this.listeners.remove(zipDownloadListener2);
                        }
                    }
                    return;
                }
                message = "data save failed:" + strSaveResFile;
            }
            for (H5DownLoadManager.ZipDownloadListener zipDownloadListener3 : this.listeners) {
                if (zipDownloadListener3 != null) {
                    zipDownloadListener3.onFailed(str2, message);
                }
            }
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                e.printStackTrace();
            }
            try {
                message = e.getMessage();
            } catch (Throwable th) {
                o0.b(TAG, th.getMessage(), th);
            }
        }
    }

    public void setZipDownloadListener(H5DownLoadManager.ZipDownloadListener zipDownloadListener) {
        this.listeners.add(zipDownloadListener);
    }

    public DownLoadH5SourceListener(ConcurrentMap<String, DownLoadH5SourceListener> concurrentMap, ResourceManager resourceManager, H5DownLoadManager.ZipDownloadListener zipDownloadListener, String str) {
        CopyOnWriteArrayList<H5DownLoadManager.ZipDownloadListener> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.listeners = copyOnWriteArrayList;
        this.mResDownloadingMap = concurrentMap;
        this.resourceManager = resourceManager;
        copyOnWriteArrayList.add(zipDownloadListener);
        this.mUrl = str;
    }
}
