package com.applovin.impl.sdk;

import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.impl.o1;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class a implements AppLovinBroadcastManager.Receiver {
    private static final long e = TimeUnit.SECONDS.toMillis(2L);
    private final k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashSet f190c = new HashSet();
    private final Object d = new Object();

    /* JADX INFO: renamed from: com.applovin.impl.sdk.a$a, reason: collision with other inner class name */
    public interface InterfaceC0009a {
        void onAdExpired(o1 o1Var);
    }

    private b b(o1 o1Var) {
        synchronized (this.d) {
            try {
                if (o1Var == null) {
                    return null;
                }
                for (b bVar : this.f190c) {
                    if (o1Var == bVar.b()) {
                        return bVar;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(o1 o1Var, InterfaceC0009a interfaceC0009a) {
        synchronized (this.d) {
            if (b(o1Var) != null) {
                if (o.a()) {
                    this.f189b.a("AdExpirationManager", "Ad expiration already scheduled for ad: " + o1Var);
                }
                return true;
            }
            if (o1Var.getTimeToLiveMillis() <= e) {
                if (o.a()) {
                    this.f189b.a("AdExpirationManager", "Ad has already expired: " + o1Var);
                }
                o1Var.setExpired();
                return false;
            }
            if (o.a()) {
                this.f189b.a("AdExpirationManager", "Scheduling ad expiration " + TimeUnit.MILLISECONDS.toSeconds(o1Var.getTimeToLiveMillis()) + " seconds from now for " + o1Var + "...");
            }
            if (this.f190c.isEmpty()) {
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_paused"));
                AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.application_resumed"));
            }
            this.f190c.add(b.a(o1Var, interfaceC0009a, this.a));
            return true;
        }
    }

    public a(k kVar) {
        this.a = kVar;
        this.f189b = kVar.O();
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if ("com.applovin.application_paused".equals(action)) {
            a();
        } else if ("com.applovin.application_resumed".equals(action)) {
            b();
        }
    }

    private void b() {
        HashSet<b> hashSet = new HashSet();
        synchronized (this.d) {
            for (b bVar : this.f190c) {
                o1 o1VarB = bVar.b();
                if (o1VarB == null) {
                    hashSet.add(bVar);
                } else {
                    long timeToLiveMillis = o1VarB.getTimeToLiveMillis();
                    if (timeToLiveMillis <= 0) {
                        if (o.a()) {
                            this.f189b.a("AdExpirationManager", "Ad expired while app was paused. Preparing to notify listener for ad: " + o1VarB);
                        }
                        hashSet.add(bVar);
                    } else {
                        if (o.a()) {
                            this.f189b.a("AdExpirationManager", "Rescheduling expiration with remaining " + TimeUnit.MILLISECONDS.toSeconds(timeToLiveMillis) + " seconds for ad: " + o1VarB);
                        }
                        bVar.a(timeToLiveMillis);
                    }
                }
            }
        }
        for (b bVar2 : hashSet) {
            a(bVar2);
            bVar2.d();
        }
    }

    public void a(o1 o1Var) {
        synchronized (this.d) {
            b bVarB = b(o1Var);
            if (bVarB != null) {
                if (o.a()) {
                    this.f189b.a("AdExpirationManager", "Cancelling expiration timer for ad: " + o1Var);
                }
                bVarB.a();
                a(bVarB);
            }
        }
    }

    public void a(b bVar) {
        synchronized (this.d) {
            this.f190c.remove(bVar);
            if (this.f190c.isEmpty()) {
                AppLovinBroadcastManager.unregisterReceiver(this);
            }
        }
    }

    private void a() {
        synchronized (this.d) {
            Iterator it = this.f190c.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a();
            }
        }
    }
}
