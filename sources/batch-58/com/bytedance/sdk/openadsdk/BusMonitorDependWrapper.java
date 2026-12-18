package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.openadsdk.cl.MY;
import com.bytedance.sdk.openadsdk.p000cl.MY.IlO;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class BusMonitorDependWrapper implements MY {
    private MY IlO;
    private Handler MY;

    public static Context getReflectContext() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, new Object[0]);
            return (Application) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public Context getContext() {
        MY my = this.IlO;
        return (my == null || my.getContext() == null) ? getReflectContext() : this.IlO.getContext();
    }

    public Handler getHandler() {
        MY my = this.IlO;
        if (my != null && my.getHandler() != null) {
            return this.IlO.getHandler();
        }
        if (this.MY == null) {
            this.MY = new Handler(getSafeHandlerThread("pag_monitor", 0).getLooper());
        }
        return this.MY;
    }

    public int getOnceLogCount() {
        MY my = this.IlO;
        if (my != null) {
            return my.getOnceLogCount();
        }
        return 20;
    }

    public int getOnceLogInterval() {
        MY my = this.IlO;
        if (my != null) {
            return my.getOnceLogInterval();
        }
        return 1000;
    }

    public HandlerThread getSafeHandlerThread(String str, int i) {
        HandlerThread safeHandlerThread;
        MY my = this.IlO;
        if (my != null && (safeHandlerThread = my.getSafeHandlerThread(str, i)) != null) {
            return safeHandlerThread;
        }
        HandlerThread handlerThread = new HandlerThread("pag_monitor");
        handlerThread.start();
        return handlerThread;
    }

    public int getUploadIntervalTime() {
        int uploadIntervalTime;
        MY my = this.IlO;
        if (my == null || (uploadIntervalTime = my.getUploadIntervalTime()) < 1800000) {
            return 1800000;
        }
        return uploadIntervalTime;
    }

    public boolean isMonitorOpen() {
        MY my = this.IlO;
        if (my != null) {
            return my.isMonitorOpen();
        }
        return false;
    }

    public void onMonitorUpload(List<IlO> list) {
        MY my = this.IlO;
        if (my != null) {
            my.onMonitorUpload(list);
        }
    }

    public BusMonitorDependWrapper(MY my) {
        this.IlO = my;
    }
}
