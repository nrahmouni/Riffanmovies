package com.applovin.impl.sdk;

import com.applovin.impl.l3;
import com.applovin.impl.l4;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class n {
    private static final a j = new a();
    private final k a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f226c;
    private long f;
    private Object g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f225b = new AtomicBoolean();
    private final Object d = new Object();
    private final AtomicBoolean e = new AtomicBoolean();
    private final Map h = new HashMap();
    private final Object i = new Object();

    public static class a {
        private long a = -1L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f227b;

        public boolean a(Object obj) {
            return obj instanceof a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.a((Object) this) && b() == aVar.b() && a() == aVar.a();
        }

        public long b() {
            return this.a;
        }

        public String toString() {
            return "FullScreenAdTracker.LostShowAttemptsData(lastAttemptedTimeMillis=" + b() + ", attemptCount=" + a() + ")";
        }

        public static /* synthetic */ int a(a aVar) {
            int i = aVar.f227b;
            aVar.f227b = i + 1;
            return i;
        }

        public int hashCode() {
            long jB = b();
            return ((((int) (jB ^ (jB >>> 32))) + 59) * 59) + a();
        }

        public int a() {
            return this.f227b;
        }
    }

    public void a(boolean z) {
        synchronized (this.d) {
            this.e.set(z);
            if (z) {
                this.f = System.currentTimeMillis();
                this.a.O();
                if (o.a()) {
                    this.a.O().a("FullScreenAdTracker", "Setting fullscreen ad pending display: " + this.f);
                }
                Long l = (Long) this.a.a(l4.H1);
                if (l.longValue() >= 0) {
                    AppLovinSdkUtils.runOnUiThreadDelayed(new b1(this, l), l.longValue());
                }
            } else {
                this.f = 0L;
                this.a.O();
                if (o.a()) {
                    this.a.O().a("FullScreenAdTracker", "Setting fullscreen ad not pending display: " + System.currentTimeMillis());
                }
            }
        }
    }

    public long b() {
        return this.f226c;
    }

    public boolean c() {
        return this.f225b.get();
    }

    public void b(Object obj) {
        if (!l3.a(obj) && this.f225b.compareAndSet(true, false)) {
            this.g = null;
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Setting fullscreen ad hidden: " + System.currentTimeMillis());
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_hidden", obj);
        }
    }

    public void c(String str) {
        synchronized (this.i) {
            a aVar = (a) this.h.get(str);
            if (aVar == null) {
                aVar = new a();
                this.h.put(str, aVar);
            }
            aVar.a = System.currentTimeMillis();
            a.a(aVar);
        }
    }

    public boolean d() {
        return this.e.get();
    }

    public n(k kVar) {
        this.a = kVar;
    }

    public a b(String str) {
        a aVar;
        synchronized (this.i) {
            aVar = (a) this.h.get(str);
            if (aVar == null) {
                aVar = j;
            }
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l) {
        if (d() && System.currentTimeMillis() - this.f >= l.longValue()) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Resetting \"pending display\" state...");
            }
            this.e.set(false);
        }
    }

    public Object a() {
        return this.g;
    }

    public void a(Object obj) {
        if (!l3.a(obj) && this.f225b.compareAndSet(false, true)) {
            this.g = obj;
            this.f226c = System.currentTimeMillis();
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Setting fullscreen ad displayed: " + this.f226c);
            }
            AppLovinBroadcastManager.sendBroadcastWithAdObject("com.applovin.fullscreen_ad_displayed", obj);
            Long l = (Long) this.a.a(l4.I1);
            if (l.longValue() >= 0) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new a1(this, l, obj), l.longValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Long l, Object obj) {
        if (this.f225b.get() && System.currentTimeMillis() - this.f226c >= l.longValue()) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("FullScreenAdTracker", "Resetting \"display\" state...");
            }
            b(obj);
        }
    }

    public void a(String str) {
        synchronized (this.i) {
            this.h.remove(str);
        }
    }
}
