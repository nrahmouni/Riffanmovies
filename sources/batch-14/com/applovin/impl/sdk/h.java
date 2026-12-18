package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.applovin.impl.a7;
import com.applovin.impl.l4;
import com.applovin.impl.y1;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class h implements AppLovinBroadcastManager.Receiver {
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f209c;
    private final Handler d;
    private final AtomicLong e = new AtomicLong(0L);
    private long f;
    private long g;
    private long h;

    public enum b {
        INELIGIBLE,
        IDLE,
        MONITORING
    }

    public class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (h.this.f208b.get() != b.MONITORING) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - h.this.e.get();
            if (jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= h.this.f) {
                h.this.d.postDelayed(this, h.this.h);
                return;
            }
            h.this.f208b.set(b.INELIGIBLE);
            AppLovinBroadcastManager.unregisterReceiver(h.this);
            StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
            if (stackTrace.length > 0) {
                StackTraceElement stackTraceElement = stackTrace[0];
                str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            } else {
                str = "None";
            }
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - k.n());
            HashMap map = new HashMap(3);
            map.put("top_main_method", str);
            map.put("source", h.this.a.z0() ? "non_first_session" : "first_session");
            map.put("details", "seconds_since_app_launch=" + seconds);
            h.this.a.E().d(y1.m0, map);
        }
    }

    public class d implements Runnable {
        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (h.this.f208b.get() != b.MONITORING) {
                return;
            }
            h.this.e.set(System.currentTimeMillis());
            h.this.f209c.postDelayed(this, h.this.g);
        }
    }

    private void b() {
        if (androidx.lifecycle.e.a(this.f208b, b.MONITORING, b.IDLE)) {
            this.f209c.removeCallbacksAndMessages(null);
            this.d.removeCallbacksAndMessages(null);
        }
    }

    private void c() {
        if (!(((Boolean) this.a.a(l4.D5)).booleanValue() && this.a.m0().getCurrentApplicationState() == SessionTracker.e.c) && androidx.lifecycle.e.a(this.f208b, b.IDLE, b.MONITORING)) {
            this.f209c.post(new d());
            this.d.postDelayed(new c(), this.h / 2);
        }
    }

    private void d() {
        AppLovinBroadcastManager.unregisterReceiver(this);
        this.f = ((Long) this.a.a(l4.A5)).longValue();
        this.g = ((Long) this.a.a(l4.B5)).longValue();
        this.h = ((Long) this.a.a(l4.C5)).longValue();
        if (((Boolean) this.a.a(l4.D5)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
        }
    }

    public void a() {
        if (this.f208b.get() == b.INELIGIBLE) {
            return;
        }
        if (!((Boolean) this.a.a(l4.z5)).booleanValue()) {
            b();
        } else {
            d();
            c();
        }
    }

    public h(k kVar) {
        b bVar;
        this.a = kVar;
        if (!a7.c(kVar)) {
            bVar = b.IDLE;
        } else {
            bVar = b.INELIGIBLE;
        }
        this.f208b = new AtomicReference(bVar);
        this.f209c = new Handler(k.o().getMainLooper());
        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:anr_detector");
        handlerThread.start();
        this.d = new Handler(handlerThread.getLooper());
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if ("com.applovin.application_paused".equals(action)) {
            b();
        } else if ("com.applovin.application_resumed".equals(action)) {
            c();
        }
    }
}
