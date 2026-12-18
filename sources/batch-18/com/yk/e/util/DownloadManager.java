package com.yk.e.util;

import android.app.Activity;
import com.yk.e.inf.IDownloadManager;
import com.yk.e.object.MainParams;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class DownloadManager implements IDownloadManager {
    public void page(Activity activity, MainParams mainParams, String str) {
        CurUtil.adClick(activity, !mainParams.isUserWebUrl, mainParams.realClickUlr);
    }

    public void get(Activity activity, MainParams mainParams, String str, String str2) {
        CoreUtils.openBrowser(activity, str2);
    }

    public void start(Activity activity, String str) {
        CoreUtils.openBrowser(activity, str);
    }
}
