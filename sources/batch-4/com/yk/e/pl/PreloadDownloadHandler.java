package com.yk.e.pl;

import android.content.Context;
import com.yk.e.util.AdLog;
import com.yk.e.util.CoreUtils;
import com.yk.e.util.StringUtil;
import j7.m;
import j7.r;
import java.io.File;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class PreloadDownloadHandler {

    public interface IGetMD5Callback {
        void onFailed(int i, String str);

        void onSuccess(String str);
    }

    public static class OktFileDownloadListener extends m {
        public void fileExists() {
        }
    }

    private j7.a createDownloadTask(Context context, String str, String str2, m mVar) {
        return addDownloadTask(context, str, str2, mVar);
    }

    private void printErrMsg(String str) {
        AdLog.e(PreloadManager.tag, str);
    }

    private j7.a createDownloadTask(Context context, String str, m mVar) {
        return addDownloadTask(context, str, getImgPreloadFilePath(context, str), mVar);
    }

    private void getMD5Checksum(Context context, String str, IGetMD5Callback iGetMD5Callback) {
        new Thread(new a(this, str, iGetMD5Callback)).start();
    }

    private void printErrMsg(String str, Throwable th) {
        AdLog.e(PreloadManager.tag, str, th);
    }

    private void printMsg(String str) {
        AdLog.i(PreloadManager.tag, str);
    }

    public void downloadFile(Context context, String str, String str2, m mVar) {
        printMsg("downloadFile, url = " + str);
        createDownloadTask(context, str, mVar).start();
    }

    public void start(Context context, String str, String str2, OktFileDownloadListener oktFileDownloadListener) {
        try {
            if (new File(getImgPreloadFilePath(context, str)).exists()) {
                printMsg("缓存文件已存在：" + CoreUtils.getUrlFileName(str));
                if (oktFileDownloadListener != null) {
                    oktFileDownloadListener.fileExists();
                }
            } else {
                downloadFile(context, str, str2, oktFileDownloadListener);
            }
        } catch (Exception e) {
            printErrMsg(e.getMessage(), e);
        }
    }

    private j7.a addDownloadTask(Context context, String str, String str2, m mVar) {
        return r.c().b(str).D(str2).m(Integer.MAX_VALUE).c(1000).A(mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getMD5Checksum$0(String str, IGetMD5Callback iGetMD5Callback) {
        try {
            iGetMD5Callback.onSuccess(CoreUtils.getMD5Checksum(str));
        } catch (Exception e) {
            printErrMsg("获取文件MD5值失败，" + e.getMessage(), e);
            iGetMD5Callback.onFailed(-1, e.getMessage());
        }
    }

    public String getImgPreloadFilePath(Context context, String str) {
        File filesDir = context.getFilesDir();
        if (!filesDir.exists()) {
            filesDir.mkdirs();
        }
        return filesDir.getAbsolutePath() + File.separator + StringUtil.encryptToMD5(str);
    }
}
