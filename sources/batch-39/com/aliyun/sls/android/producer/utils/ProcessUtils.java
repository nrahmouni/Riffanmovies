package com.aliyun.sls.android.producer.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.work.impl.utils.b;
import com.qihoo.SdkProtected.OSETSDK.a;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@a
public final class ProcessUtils {
    private static String sProcessName;

    public static String getCurrentProcessName(Context context) throws Throwable {
        if (!TextUtils.isEmpty(sProcessName)) {
            return sProcessName;
        }
        String processNameByApplication = getProcessNameByApplication();
        if (!TextUtils.isEmpty(processNameByApplication)) {
            sProcessName = processNameByApplication;
            return processNameByApplication;
        }
        String processNameViaLinuxFile = getProcessNameViaLinuxFile();
        if (!TextUtils.isEmpty(processNameViaLinuxFile)) {
            sProcessName = processNameViaLinuxFile;
            return processNameViaLinuxFile;
        }
        String processNameViaActivityManager = getProcessNameViaActivityManager(context);
        if (TextUtils.isEmpty(processNameViaActivityManager)) {
            return sProcessName;
        }
        sProcessName = processNameViaActivityManager;
        return processNameViaActivityManager;
    }

    private static String getProcessNameByApplication() {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.a();
        }
        return null;
    }

    private static String getProcessNameViaActivityManager(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (context == null) {
            return null;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }

    private static String getProcessNameViaLinuxFile() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        IOException e;
        int i;
        byte[] bArr = new byte[1024];
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("/proc/" + Process.myPid() + "/cmdline");
            try {
                i = fileInputStream.read(bArr);
                try {
                    fileInputStream.close();
                } catch (IOException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (Exception unused) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e3) {
                        e = e3;
                        i = 0;
                        e.printStackTrace();
                    }
                }
                i = 0;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
        if (i > 0) {
            return new String(bArr, 0, i).trim();
        }
        return null;
    }

    public static boolean isInProcess(Context context, String str) {
        return str != null && str.equalsIgnoreCase(getCurrentProcessName(context));
    }

    public static boolean isMainProcess(Context context) {
        return isInProcess(context, context.getPackageName());
    }
}
