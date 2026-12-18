package com.android.cast.dlna.dmc;

import android.content.Intent;
import bl.c;
import cl.d;
import org.fourthline.cling.android.AndroidUpnpServiceImpl;
import ul.s;
import v.b;
import wh.p;

/* JADX INFO: compiled from: DLNACastService.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class DLNACastService extends AndroidUpnpServiceImpl {
    public final b c = b.b.a("CastService");

    /* JADX INFO: compiled from: DLNACastService.kt */
    public static final class a extends d {
        public s[] q() {
            w.a aVar = w.a.a;
            return new s[]{aVar.l(), aVar.n(), aVar.m(), aVar.k()};
        }
    }

    public c a() {
        return new a();
    }

    @Override // android.app.Service
    public void onCreate() {
        b.f(this.c, "DLNACastService onCreate", null, 2, null);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        b.i(this.c, "DLNACastService onDestroy", null, 2, null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        p.g(intent, "intent");
        b.f(this.c, "DLNACastService onStartCommand: " + i + ", " + i2 + ", " + intent, null, 2, null);
        return super.onStartCommand(intent, i, i2);
    }
}
