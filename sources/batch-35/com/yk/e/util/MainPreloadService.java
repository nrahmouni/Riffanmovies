package com.yk.e.util;

import aj.j;
import aj.x;
import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.mbridge.msdk.playercommon.VideoNativePlayer;
import com.yk.e.I1I;
import com.yk.e.pl.PreloadManager;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class MainPreloadService extends Service {
    public static boolean I1I = false;
    public static Timer IL1Iii = null;
    public static int ILil = 600;

    public class IL1Iii extends TimerTask {
        public final /* synthetic */ Context IL1Iii;

        public IL1Iii(Context context) {
            this.IL1Iii = context;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            MainPreloadService.ILil("preloadTimer reqTimer");
            MainPreloadService.IL1Iii(MainPreloadService.this, this.IL1Iii);
        }
    }

    public static void IL1Iii(MainPreloadService mainPreloadService, Context context) {
        mainPreloadService.getClass();
        j.d().r(context, Constant.ReqTimer, CoreUtils.getCacheFileAdsidJSArray(context), new x(mainPreloadService, context));
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    public static void ILil(String str) {
        AdLog.d(PreloadManager.tag, "preloadService, " + str);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        ILil("onDestroy");
        try {
            Timer timer = IL1Iii;
            if (timer != null) {
                timer.cancel();
                IL1Iii = null;
            }
            PreloadManager.getInstance(this).removeAllPreloadTask();
        } catch (Exception e) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("PreloadService destroy err, msg = ");
            sbIL1Iii.append(e.getMessage());
            IL1Iii(sbIL1Iii.toString());
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        ILil("onStartCommand");
        if (intent == null) {
            return 2;
        }
        try {
            ILil = intent.getIntExtra("period", ILil) * VideoNativePlayer.INTERVAL_TIME_PLAY_TIME_CD_THREAD;
            IL1Iii = new Timer();
            IL1Iii iL1Iii = new IL1Iii(this);
            Timer timer = IL1Iii;
            long j = ILil;
            timer.schedule(iL1Iii, j, j);
            return 2;
        } catch (Exception e) {
            AdLog.e(PreloadManager.tag, e.getMessage(), e);
            return 2;
        }
    }

    public MainPreloadService() {
        new ArrayList();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
    }

    public static void IL1Iii(Activity activity) {
        int preloadCachePeriod = UsLocalSaveHelper.getInstance().getPreloadCachePeriod();
        ILil("startPreloadService, period = " + preloadCachePeriod + "s");
        try {
            if (preloadCachePeriod <= 1) {
                ILil("startPreloadService failed, period <= 1 ");
            } else if (CoreUtils.isServiceRunning(activity, MainPreloadService.class)) {
                ILil("PreloadService has been activated");
            } else if (I1I) {
                ILil("PreloadService has started");
            } else {
                I1I = true;
                new com.yk.e.util.IL1Iii(5, new ILil(activity, preloadCachePeriod)).IL1Iii();
            }
        } catch (Exception e) {
            LogUtil.printException(e);
        }
    }

    public static void IL1Iii(String str) {
        AdLog.e(PreloadManager.tag, "preloadService, " + str);
    }
}
