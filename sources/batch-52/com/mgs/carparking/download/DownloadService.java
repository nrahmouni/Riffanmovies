package com.mgs.carparking.download;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import androidx.annotation.Nullable;
import da.k0;
import f9.b;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class DownloadService extends Service {
    public HashMap<String, Object> a = new HashMap<>();
    public a b = new a();
    public y8.a c;
    public String d;

    public class a extends Binder {
        public a() {
        }
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.b;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        b.a("DownloadService onCreate");
        this.d = k0.a();
        this.c = y8.a.a();
    }
}
