package com.luck.picture.lib.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.content.b;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import l8.l;
import x7.e;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class ForegroundService extends Service {
    public static final String a = "com.luck.picture.lib." + ForegroundService.class.getName();
    public static boolean b = false;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        b = false;
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        b = true;
        return super.onStartCommand(intent, i, i2);
    }

    public static void c(Context context) {
        try {
            if (!b && PictureSelectionConfig.c().p0) {
                Intent intent = new Intent(context, (Class<?>) ForegroundService.class);
                if (l.d()) {
                    b.a(context, intent);
                } else {
                    context.startService(intent);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void stopService(Context context) {
        try {
            if (b) {
                context.stopService(new Intent(context, (Class<?>) ForegroundService.class));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final Notification a() {
        int i;
        int i2;
        if (l.a()) {
            i = 4;
        } else {
            i = 0;
        }
        if (l.d()) {
            NotificationChannel notificationChannel = new NotificationChannel(a, "com.luck.picture.lib", i);
            notificationChannel.setLightColor(-16776961);
            notificationChannel.canBypassDnd();
            notificationChannel.setBypassDnd(true);
            notificationChannel.setLockscreenVisibility(0);
            androidx.browser.trusted.b.a((NotificationManager) getSystemService("notification"), notificationChannel);
        }
        if (PictureSelectionConfig.c().a == e.b()) {
            i2 = R.string.ps_use_sound;
        } else {
            i2 = R.string.ps_use_camera;
        }
        return new NotificationCompat.Builder(this, a).setSmallIcon(R.drawable.ps_ic_trans_1px).setContentTitle(b()).setContentText(getString(i2)).setOngoing(true).build();
    }

    public final String b() {
        try {
            return getPackageManager().getPackageInfo(getPackageName(), 0).applicationInfo.loadLabel(getPackageManager()).toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        startForeground(1, a());
    }
}
