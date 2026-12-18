package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class c0 implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f95c = new HashSet();
    private final t6 a;
    private final com.applovin.impl.sdk.k b;

    public static c0 a(long j, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return a(j, false, kVar, runnable);
    }

    public static c0 a(long j, boolean z, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        return new c0(j, z, kVar, runnable);
    }

    public long b() {
        return this.a.c();
    }

    private c0(long j, boolean z, com.applovin.impl.sdk.k kVar, Runnable runnable) {
        this.a = t6.a(j, z, kVar, new v8(this, z, runnable));
        this.b = kVar;
        f95c.add(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Runnable runnable) {
        if (!z) {
            a();
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if ("com.applovin.application_paused".equals(action)) {
            this.a.d();
        } else if ("com.applovin.application_resumed".equals(action)) {
            this.a.e();
        }
    }

    public void a() {
        this.a.a();
        AppLovinBroadcastManager.unregisterReceiver(this);
        f95c.remove(this);
    }
}
