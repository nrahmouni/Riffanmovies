package com.mgs.carparking.server;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class killSelfService extends Service {
    public static long c = 1;
    public Handler a = new Handler();
    public String b;

    public class a implements Runnable {
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            p0.startActivity(p1);
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(killSelfService.this, killSelfService.this.getPackageManager().getLaunchIntentForPackage(killSelfService.this.b));
            killSelfService.this.stopSelf();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        c = intent.getLongExtra("Delayed", 1L);
        this.b = intent.getStringExtra("PackageName");
        this.a.postDelayed(new a(), 200L);
        return super.onStartCommand(intent, i, i2);
    }
}
