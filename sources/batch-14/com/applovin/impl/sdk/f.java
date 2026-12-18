package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.g3;
import com.applovin.impl.t6;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class f implements AppLovinBroadcastManager.Receiver {
    private t6 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f200b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f201c = new AtomicBoolean();
    private boolean d;
    private final k e;
    private final WeakReference f;
    private long g;

    public interface a {
        void onAdRefresh();
    }

    public void a(long j) {
        synchronized (this.f200b) {
            a();
            this.g = j;
            this.a = t6.a(j, this.e, new h0(this));
            if (!((Boolean) this.e.a(g3.b7)).booleanValue()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_displayed"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.fullscreen_ad_hidden"));
            }
            if (((Boolean) this.e.a(g3.a7)).booleanValue() && (this.e.I().c() || this.e.m0().isApplicationPaused())) {
                this.a.d();
            }
            if (this.f201c.compareAndSet(true, false) && ((Boolean) this.e.a(g3.c7)).booleanValue()) {
                this.e.O();
                if (o.a()) {
                    this.e.O().a("AdRefreshManager", "Pausing refresh for a previous request.");
                }
                this.a.d();
            }
        }
    }

    private void e() {
        if (((Boolean) this.e.a(g3.a7)).booleanValue()) {
            k();
        }
    }

    private void f() {
        if (((Boolean) this.e.a(g3.a7)).booleanValue()) {
            synchronized (this.f200b) {
                if (this.d) {
                    this.e.O();
                    if (o.a()) {
                        this.e.O().a("AdRefreshManager", "Fullscreen ad dismissed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                    }
                } else if (this.e.m0().isApplicationPaused()) {
                    this.e.O();
                    if (o.a()) {
                        this.e.O().a("AdRefreshManager", "Waiting for the application to enter foreground to resume the timer.");
                    }
                } else {
                    t6 t6Var = this.a;
                    if (t6Var != null) {
                        t6Var.e();
                    }
                }
            }
        }
    }

    private void k() {
        synchronized (this.f200b) {
            t6 t6Var = this.a;
            if (t6Var != null) {
                t6Var.d();
            } else {
                this.e.O();
                if (o.a()) {
                    this.e.O().a("AdRefreshManager", "An ad load is in progress. Will pause refresh once the ad finishes loading.");
                }
                this.f201c.set(true);
            }
        }
    }

    private void l() {
        synchronized (this.f200b) {
            this.a = null;
            if (!((Boolean) this.e.a(g3.b7)).booleanValue()) {
                AppLovinBroadcastManager.unregisterReceiver(this);
            }
        }
    }

    private void n() {
        synchronized (this.f200b) {
            t6 t6Var = this.a;
            if (t6Var != null) {
                t6Var.e();
            } else {
                this.f201c.set(false);
            }
        }
    }

    public long b() {
        long jC;
        synchronized (this.f200b) {
            t6 t6Var = this.a;
            jC = t6Var != null ? t6Var.c() : -1L;
        }
        return jC;
    }

    public void c() {
        if (((Boolean) this.e.a(g3.Z6)).booleanValue()) {
            k();
        }
    }

    public void d() {
        boolean z;
        a aVar;
        if (((Boolean) this.e.a(g3.Z6)).booleanValue()) {
            synchronized (this.f200b) {
                if (this.d) {
                    this.e.O();
                    if (o.a()) {
                        this.e.O().a("AdRefreshManager", "Application resumed but banner ad refresh paused by publisher. Waiting for publisher to resume banner ad refresh.");
                    }
                    return;
                }
                if (this.e.I().c()) {
                    this.e.O();
                    if (o.a()) {
                        this.e.O().a("AdRefreshManager", "Waiting for the full screen ad to be dismissed to resume the timer.");
                    }
                    return;
                }
                if (this.a != null) {
                    long jB = this.g - b();
                    long jLongValue = ((Long) this.e.a(g3.Y6)).longValue();
                    if (jLongValue < 0 || jB <= jLongValue) {
                        this.a.e();
                        z = false;
                    } else {
                        a();
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (!z || (aVar = (a) this.f.get()) == null) {
                    return;
                }
                aVar.onAdRefresh();
            }
        }
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        boolean z;
        synchronized (this.f200b) {
            z = this.a != null;
        }
        return z;
    }

    public void j() {
        synchronized (this.f200b) {
            k();
            this.d = true;
        }
    }

    public void m() {
        synchronized (this.f200b) {
            n();
            this.d = false;
        }
    }

    public f(k kVar, a aVar) {
        this.f = new WeakReference(aVar);
        this.e = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        l();
        a aVar = (a) this.f.get();
        if (aVar != null) {
            aVar.onAdRefresh();
        }
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if ("com.applovin.application_paused".equals(action)) {
            c();
            return;
        }
        if ("com.applovin.application_resumed".equals(action)) {
            d();
        } else if ("com.applovin.fullscreen_ad_displayed".equals(action)) {
            e();
        } else if ("com.applovin.fullscreen_ad_hidden".equals(action)) {
            f();
        }
    }

    public void a() {
        synchronized (this.f200b) {
            t6 t6Var = this.a;
            if (t6Var != null) {
                t6Var.a();
                l();
            }
        }
    }
}
