package com.liulishuo.filedownloader.services;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import androidx.browser.trusted.b;
import com.yk.e.util.AdLog;
import j7.c0;
import java.lang.ref.WeakReference;
import m7.a;
import r7.g;
import r7.i;
import r7.j;
import t7.c;
import t7.d;
import t7.e;
import t7.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@SuppressLint({"Registered"})
public class FileDownloadService extends Service {
    public j a;
    public c0 b;

    public static class SeparateProcessService extends FileDownloadService {
    }

    public static class SharedMainProcessService extends FileDownloadService {
    }

    public final void a(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (intent.getBooleanExtra("is_foreground", false)) {
                i iVarH = a.j().h();
                if (iVarH.f() && Build.VERSION.SDK_INT >= 26) {
                    NotificationChannel notificationChannel = new NotificationChannel(iVarH.c(), iVarH.d(), 2);
                    NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
                    if (notificationManager == null) {
                        return;
                    } else {
                        b.a(notificationManager, notificationChannel);
                    }
                }
                if (Build.VERSION.SDK_INT < 29) {
                    startForeground(iVarH.e(), iVarH.b(this));
                }
                if (d.a) {
                    d.a(this, "run service foreground with config: %s", new Object[]{iVarH});
                }
            }
        } catch (Exception e) {
            AdLog.e(e.getMessage(), e);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.a.onBind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.b.e();
        stopForeground(true);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.a.f(intent, i, i2);
        a(intent);
        return 1;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        c.b(this);
        try {
            f.T(e.a().a);
            f.U(e.a().b);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        g gVar = new g();
        if (e.a().d) {
            this.a = new r7.e(new WeakReference(this), gVar);
        } else {
            this.a = new r7.d(new WeakReference(this), gVar);
        }
        c0.a();
        c0 c0Var = new c0((o7.b) this.a);
        this.b = c0Var;
        c0Var.d();
    }
}
