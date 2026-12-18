package com.yk.e.pl;

import an.b;
import android.content.Context;
import android.text.TextUtils;
import com.yk.e.object.PreCacheParams;
import com.yk.e.util.AdLog;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.UsLocalSaveHelper;
import d0.f;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class PreloadManager {
    public static final int PRELOAD_LENGTH = 838860;
    private static PreloadManager sPreloadManager = null;
    public static String tag = "MainPreload";
    private final f mHttpProxyCacheServer;
    private final ExecutorService mExecutorService = Executors.newSingleThreadExecutor();
    private final ExecutorService mExecutorService4Play = Executors.newSingleThreadExecutor();
    private final ExecutorService mExecutorService4PauseInsert = Executors.newSingleThreadExecutor();
    private final ExecutorService mExecutorService4Splash = Executors.newSingleThreadExecutor();
    private final LinkedHashMap<String, PreloadTask> mPreloadTasks = new LinkedHashMap<>();
    private boolean mIsStartPreload = true;

    public class ImgPreloadTaskListener extends PreloadDownloadHandler.OktFileDownloadListener {
        private String adsID;
        private Context context;
        private String imgUrl;

        private void completed() {
            PreloadManager.this.printMsg("preload img onSuccess, url = " + CoreUtils.getUrlFileName(this.imgUrl));
        }

        public ImgPreloadTaskListener(Context context, String str, String str2) {
            this.context = context;
            this.imgUrl = str;
            this.adsID = str2;
        }

        public void completed(j7.a aVar) {
            super.completed(aVar);
            completed();
            CoreUtils.addCacheImgAdsID(this.context, this.adsID);
        }

        public void error(j7.a aVar, Throwable th) {
            super.error(aVar, th);
            PreloadManager.this.printMsg("preload img error, url = " + this.imgUrl + ", msg = " + th.getMessage());
        }

        public void fileExists() {
            super.fileExists();
            completed();
        }

        public void progress(j7.a aVar, int i, int i2) {
            super.progress(aVar, i, i2);
        }
    }

    public class VideoPreloadCallback implements PreloadTask.IPreloadCallback {
        private String adsID;
        private Context context;
        private String url;

        public void onCancel(int i) {
        }

        public void onFailed(int i, String str) {
        }

        public VideoPreloadCallback(Context context, String str, String str2) {
            this.context = context;
            this.url = str;
            this.adsID = str2;
        }

        public void onSuccess(int i) {
            CoreUtils.addCacheVideoAdsID(this.context, this.adsID);
        }
    }

    private boolean isPreloaded(String str) {
        try {
            File fileG = this.mHttpProxyCacheServer.g(str);
            if (!fileG.exists()) {
                File fileM = this.mHttpProxyCacheServer.m(str);
                return fileM.exists() && fileM.length() >= 838860;
            }
            if (fileG.length() >= 1024) {
                return true;
            }
            fileG.delete();
            return false;
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
        }
        return false;
    }

    public void addPreloadTask(String str, int i, PreloadTask.IPreloadCallback iPreloadCallback) {
        addPreloadTask(str, i, false, iPreloadCallback);
    }

    public void removePreloadCacheIDList(Context context) {
    }

    public static PreloadManager getInstance(Context context) {
        if (sPreloadManager == null) {
            synchronized (PreloadManager.class) {
                if (sPreloadManager == null) {
                    sPreloadManager = new PreloadManager(context.getApplicationContext());
                }
            }
        }
        return sPreloadManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void printMsg(String str) {
        AdLog.i(tag, str);
    }

    public void addPauseInsertLoadTask(String str, int i, boolean z, PreloadTask.IPreloadCallback iPreloadCallback) {
        AdLog.d("addPauseInsertLoadTask ");
        addPreloadTask(str, i, z, this.mExecutorService4PauseInsert, iPreloadCallback);
    }

    public void addPlayLoadTask(String str, int i, boolean z, PreloadTask.IPreloadCallback iPreloadCallback) {
        AdLog.d("addPlayLoadTask ");
        addPreloadTask(str, i, z, this.mExecutorService4Play, iPreloadCallback);
    }

    public void addPreloadTask(String str, int i, boolean z, PreloadTask.IPreloadCallback iPreloadCallback) {
        addPreloadTask(str, i, z, this.mExecutorService, iPreloadCallback);
    }

    public void addSplashLoadTask(String str, int i, boolean z, PreloadTask.IPreloadCallback iPreloadCallback) {
        AdLog.d("addSplashLoadTask ");
        addPreloadTask(str, i, z, this.mExecutorService4Splash, iPreloadCallback);
    }

    public String getPlayUrl(String str) {
        AdLog.subAd("getPlayUrl " + str);
        PreloadTask preloadTask = this.mPreloadTasks.get(str);
        if (preloadTask != null) {
            preloadTask.cancel();
        }
        if (!isPreloaded(str)) {
            printMsg("加载RawUrl：" + str);
            return str;
        }
        String strK = this.mHttpProxyCacheServer.k(str);
        printMsg("加载本地缓存视频：" + strK);
        return strK;
    }

    public void pausePreload(int i, boolean z) {
        b.a("pausePreload：" + i + " isReverseScroll: " + z);
        this.mIsStartPreload = false;
        Iterator<Map.Entry<String, PreloadTask>> it = this.mPreloadTasks.entrySet().iterator();
        while (it.hasNext()) {
            PreloadTask value = it.next().getValue();
            if (z) {
                if (value.mPosition >= i) {
                    value.cancel();
                }
            } else if (value.mPosition <= i) {
                value.cancel();
            }
        }
    }

    public void preloadCacheList4Init(Context context) {
        printMsg("preloadCacheList4Init");
        preloadCacheList(context, UsLocalSaveHelper.getInstance().getPreCache4InitList());
    }

    public void preloadCacheList4Timer(Context context) {
        printMsg("preloadCacheList4Time");
        preloadCacheList(context, UsLocalSaveHelper.getInstance().getTimerCacheList());
    }

    public void removeAllPreloadTask() {
        Iterator<Map.Entry<String, PreloadTask>> it = this.mPreloadTasks.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().cancel();
            it.remove();
        }
    }

    public void removePreloadTask(String str) {
        PreloadTask preloadTask = this.mPreloadTasks.get(str);
        if (preloadTask != null) {
            preloadTask.cancel();
            this.mPreloadTasks.remove(str);
        }
    }

    public void resumePreload(int i, boolean z) {
        b.a("resumePreload：" + i + " isReverseScroll: " + z);
        this.mIsStartPreload = true;
        Iterator<Map.Entry<String, PreloadTask>> it = this.mPreloadTasks.entrySet().iterator();
        while (it.hasNext()) {
            PreloadTask value = it.next().getValue();
            if (z) {
                if (value.mPosition < i && !isPreloaded(value.mRawUrl)) {
                    value.executeOn(this.mExecutorService);
                }
            } else if (value.mPosition > i && !isPreloaded(value.mRawUrl)) {
                value.executeOn(this.mExecutorService);
            }
        }
    }

    private PreloadManager(Context context) {
        this.mHttpProxyCacheServer = ProxyVideoCacheManager.getProxy(context);
    }

    private void addPreloadTask(String str, int i, boolean z, ExecutorService executorService, PreloadTask.IPreloadCallback iPreloadCallback) {
        try {
            if (isPreloaded(str)) {
                printMsg("缓存文件已存在：" + CoreUtils.getUrlFileName(str));
                if (iPreloadCallback != null) {
                    iPreloadCallback.onSuccess(i);
                    return;
                }
                return;
            }
            PreloadTask preloadTask = new PreloadTask();
            preloadTask.setCallback(iPreloadCallback);
            preloadTask.mRawUrl = str;
            preloadTask.mPosition = i;
            preloadTask.mIsAll = z;
            preloadTask.mCacheServer = this.mHttpProxyCacheServer;
            this.mPreloadTasks.put(str, preloadTask);
            if (this.mIsStartPreload) {
                preloadTask.executeOn(executorService);
            }
        } catch (Exception e2) {
            AdLog.e(e2.getMessage(), e2);
            if (iPreloadCallback != null) {
                iPreloadCallback.onFailed(i, e2.getMessage());
            }
        }
    }

    public void preloadCacheList(Context context, List<PreCacheParams> list) {
        if (list.size() == 0) {
            printMsg("资源加载列表为空");
            return;
        }
        for (PreCacheParams preCacheParams : list) {
            String videoUrl = preCacheParams.getVideoUrl();
            String imgUrl = preCacheParams.getImgUrl();
            String fileAlias = preCacheParams.getFileAlias();
            String adsID = preCacheParams.getAdsID();
            if (!TextUtils.isEmpty(videoUrl)) {
                addPreloadTask(videoUrl, (int) System.currentTimeMillis(), false, new VideoPreloadCallback(context, videoUrl, adsID));
            }
            if (!TextUtils.isEmpty(imgUrl)) {
                new PreloadDownloadHandler().start(context, imgUrl, fileAlias, new ImgPreloadTaskListener(context, imgUrl, adsID));
            }
        }
    }
}
