package org.fourthline.cling.android;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import bl.c;
import bl.d;
import yl.g;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class AndroidUpnpServiceImpl extends Service {
    public bl.b a;
    public b b = new b();

    public class a extends d {
        public synchronized void shutdown() {
            ((cl.b) c()).v();
            super.i(true);
        }

        public a(c cVar, g... gVarArr) {
            super(cVar, gVarArr);
        }

        public im.a h(vl.a aVar, yl.c cVar) {
            return AndroidUpnpServiceImpl.this.b(getConfiguration(), aVar, AndroidUpnpServiceImpl.this);
        }
    }

    public class b extends Binder implements cl.c {
        public b() {
        }

        public bl.b get() {
            return AndroidUpnpServiceImpl.this.a;
        }

        public yl.c getRegistry() {
            return AndroidUpnpServiceImpl.this.a.getRegistry();
        }
    }

    public c a() {
        return new cl.d();
    }

    public cl.b b(c cVar, vl.a aVar, Context context) {
        return new cl.b(cVar, aVar, context);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.b;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.a = new a(a(), new g[0]);
    }
}
