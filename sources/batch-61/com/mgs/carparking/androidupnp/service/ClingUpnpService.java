package com.mgs.carparking.androidupnp.service;

import android.content.Intent;
import android.os.IBinder;
import bl.b;
import org.fourthline.cling.android.AndroidUpnpServiceImpl;
import ql.e;
import yl.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class ClingUpnpService extends AndroidUpnpServiceImpl {
    public e c = null;

    public class a extends AndroidUpnpServiceImpl.b {
        public a() {
            super(ClingUpnpService.this);
        }

        public ClingUpnpService b() {
            return ClingUpnpService.this;
        }

        public /* bridge */ /* synthetic */ b get() {
            return super.get();
        }

        public /* bridge */ /* synthetic */ c getRegistry() {
            return super.getRegistry();
        }
    }

    public hl.b c() {
        return ((AndroidUpnpServiceImpl) this).a.b();
    }

    public c d() {
        return ((AndroidUpnpServiceImpl) this).a.getRegistry();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return ((AndroidUpnpServiceImpl) this).b;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ((AndroidUpnpServiceImpl) this).b = new a();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }
}
