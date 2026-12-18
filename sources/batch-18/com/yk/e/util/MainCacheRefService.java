package com.yk.e.util;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.yk.e.I1I;
import com.yk.e.pl.PreloadManager;
import io.bidmachine.media3.common.TrackSelectionParameters;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class MainCacheRefService extends Service {
    public static int I1I = 30000;
    public static Timer IL1Iii;
    public static TimerTask ILil;

    public class IL1Iii implements com.yk.e.util.IL1Iii.ILil {

        /* JADX INFO: renamed from: com.yk.e.util.MainCacheRefService$IL1Iii$IL1Iii, reason: collision with other inner class name */
        public class C0000IL1Iii extends TimerTask {
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                MainCacheRefService.IL1Iii("refTime onRefresh");
            }
        }

        public final void ILil() {
        }

        public final void IL1Iii() {
            MainCacheRefService.IL1Iii("start cacheRef");
            MainCacheRefService.IL1Iii = new Timer();
            MainCacheRefService.ILil = new C0000IL1Iii();
            Timer timer = MainCacheRefService.IL1Iii;
            TimerTask timerTask = MainCacheRefService.ILil;
            long j = MainCacheRefService.I1I;
            timer.schedule(timerTask, j, j);
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    public static void IL1Iii(String str) {
        AdLog.d("MainCacheRefService", "preloadService, " + str);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        IL1Iii("onDestroy");
        try {
            Timer timer = IL1Iii;
            if (timer != null) {
                timer.cancel();
                IL1Iii = null;
            }
            PreloadManager.getInstance(this).removeAllPreloadTask();
        } catch (Exception e2) {
            StringBuilder sbIL1Iii = I1I.IL1Iii("PreloadService destroy err, msg = ");
            sbIL1Iii.append(e2.getMessage());
            AdLog.e("MainCacheRefService", "preloadService, " + sbIL1Iii.toString());
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        IL1Iii("onStartCommand");
        try {
            I1I = intent.getIntExtra("refTime", I1I) * TrackSelectionParameters.FIELD_CUSTOM_ID_BASE;
            new com.yk.e.util.IL1Iii(60, new IL1Iii()).IL1Iii();
            return 2;
        } catch (Exception e2) {
            AdLog.e(PreloadManager.tag, e2.getMessage(), e2);
            return 2;
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
    }
}
