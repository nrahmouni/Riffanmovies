package com.fyber.inneractive.sdk.video;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.factories.h;
import com.fyber.inneractive.sdk.player.cache.m;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.s;
import com.fyber.inneractive.sdk.util.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class IAVideoKit extends BroadcastReceiver {
    private static final v sProvider = new a();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        v vVar = sProvider;
        IAConfigManager.O.J.put(vVar.getType(), vVar);
        m mVar = m.f;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            mVar.getClass();
            IAlog.f("context is null, would not start the video cache.", new Object[0]);
        } else if (!mVar.c || !s.a()) {
            mVar.a = applicationContext;
            new Thread(mVar.e, "VideoCache").start();
        }
        IAlog.a("IAVideoKit: onReceive in package: %s", new Object[]{context.getApplicationContext().getPackageName()});
        com.fyber.inneractive.sdk.factories.d.a.a(com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_VAST, new b());
        h.a.a.add(new c());
        com.fyber.inneractive.sdk.factories.b.a.a.add(new d());
    }
}
