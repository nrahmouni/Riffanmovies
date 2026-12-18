package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.inmobi.adquality.models.AdQualityControl;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class n0 {
    public final AdConfig.AdQualityConfig a;
    public final f5 b;
    public final AtomicBoolean c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final CopyOnWriteArrayList f;
    public AdQualityControl g;
    public qd h;
    public AdQualityResult i;
    public String j;
    public JSONObject k;
    public final AtomicBoolean l;

    public final boolean a() {
        if (this.c.get()) {
            a("ad quality session is already in progress. skipping...");
            return false;
        }
        if (!this.a.getEnabled()) {
            a("config kill switch - false. ad quality will skip");
            return false;
        }
        if (this.g == null) {
            a("setup not done. skipping");
            return false;
        }
        qd qdVar = this.h;
        if (qdVar != qd.UNKNOWN && qdVar != qd.HIDDEN) {
            return true;
        }
        a("ad view is not visible. skipping");
        return false;
    }

    public n0(AdConfig.AdQualityConfig adQualityConfig, f5 f5Var) {
        wh.p.g(adQualityConfig, "adQualityConfig");
        this.a = adQualityConfig;
        this.b = f5Var;
        this.c = new AtomicBoolean(false);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new CopyOnWriteArrayList();
        this.h = qd.UNKNOWN;
        this.j = "";
        this.k = new JSONObject();
        this.l = new AtomicBoolean(false);
    }

    public final void a(AdQualityResult adQualityResult, boolean z) {
        if (adQualityResult.getBeaconUrl().length() == 0) {
            a("beacon is empty");
            return;
        }
        xa xaVar = new xa(adQualityResult);
        h0 h0Var = new h0(this, z);
        i0 i0Var = i0.a;
        wh.p.g(xaVar, "process");
        wh.p.g(i0Var, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = e0.a;
        e0.a(0L, new d(i0Var, xaVar, h0Var));
    }

    public final void a(Ya ya, long j, boolean z, La la) {
        a("isCapture started - " + this.l.get() + ", isReporting - " + z);
        if (this.l.get() && !z) {
            a((Exception) null, "Screenshot process already in progress... skipping...");
        } else {
            ya.post(new z6.q5(this, ya, j, z, la));
        }
    }

    public static final void a(n0 n0Var, View view, long j, boolean z, La la) {
        wh.p.g(n0Var, "this$0");
        wh.p.g(view, "$adView");
        wh.p.g("AdQualityManager", "tag");
        wh.p.g("starting capture - draw", "message");
        Log.i("AdQualityManager", "starting capture - draw");
        n0Var.getClass();
        wh.p.g(view, "adView");
        Gb gb = new Gb(view, n0Var.a);
        if (!z) {
            n0Var.f.add(gb);
        }
        l0 l0Var = new l0(n0Var, gb, z, la);
        m0 m0Var = new m0(n0Var);
        wh.p.g(gb, "process");
        wh.p.g(m0Var, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = e0.a;
        e0.a(j, new d(m0Var, gb, l0Var));
        n0Var.l.set(!z);
    }

    public final void a(Activity activity, long j, boolean z, La la) {
        a("isCapture started - " + this.l.get() + ", isReporting - " + z);
        if (this.l.get() && !z) {
            a((Exception) null, "Screenshot process already in progress... skipping...");
        } else {
            activity.getWindow().getDecorView().post(new z6.r5(this, activity, j, z, la));
        }
    }

    public static final void a(n0 n0Var, Activity activity, long j, boolean z, La la) {
        wh.p.g(n0Var, "this$0");
        wh.p.g(activity, "$activity");
        n0Var.a("activity is visible");
        Window window = activity.getWindow();
        wh.p.f(window, "getWindow(...)");
        wh.p.g(window, "window");
        S9 s9 = new S9(window, n0Var.a);
        if (!z) {
            n0Var.f.add(s9);
        }
        l0 l0Var = new l0(n0Var, s9, z, la);
        m0 m0Var = new m0(n0Var);
        wh.p.g(s9, "process");
        wh.p.g(m0Var, "shouldProcess");
        ScheduledExecutorService scheduledExecutorService = e0.a;
        e0.a(j, new d(m0Var, s9, l0Var));
        n0Var.l.set(!z);
    }

    public final void a(String str, byte[] bArr, boolean z) {
        Context contextD = Kb.d();
        if (contextD != null) {
            Wb wb = new Wb(contextD.getFilesDir().getAbsolutePath() + "/adQuality/screenshots", bArr);
            if (!z) {
                this.f.add(wb);
            }
            j0 j0Var = new j0(this, z, wb, str);
            k0 k0Var = k0.a;
            wh.p.g(wb, "process");
            wh.p.g(k0Var, "shouldProcess");
            ScheduledExecutorService scheduledExecutorService = e0.a;
            e0.a(0L, new d(k0Var, wb, j0Var));
        }
    }

    public final void a(boolean z) {
        String beacon;
        wh.p.g("AdQualityManager", "tag");
        wh.p.g("checking for trigger", "message");
        Log.i("AdQualityManager", "checking for trigger");
        AdQualityControl adQualityControl = this.g;
        if (adQualityControl == null || (beacon = adQualityControl.getBeacon()) == null) {
            return;
        }
        if (this.f.isEmpty() && this.d.get() && !this.e.get()) {
            this.e.set(true);
            a("session end - queuing result");
            AdQualityResult adQualityResult = this.i;
            if (adQualityResult == null) {
                adQualityResult = new AdQualityResult("null", null, beacon, null, 8, null);
            }
            a(adQualityResult, true);
            return;
        }
        if (this.d.get() && !z && !this.e.get()) {
            this.e.set(true);
            a("session stop - queuing result");
            ScheduledExecutorService scheduledExecutorService = e0.a;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
                try {
                    scheduledExecutorService.shutdownNow();
                } catch (InterruptedException unused) {
                    try {
                        scheduledExecutorService.shutdownNow();
                    } catch (Exception e) {
                        wh.p.g("AdQualityComponent", "tag");
                        wh.p.g("shutdown fail", "message");
                        Log.e("AdQualityComponent", "shutdown fail", e);
                    }
                    Thread.currentThread().interrupt();
                }
            }
            AdQualityResult adQualityResult2 = this.i;
            if (adQualityResult2 == null) {
                adQualityResult2 = new AdQualityResult("null", null, beacon, null, 8, null);
            }
            a(adQualityResult2, true);
            return;
        }
        String str = "list size - " + this.f.size() + " session end triggered - " + this.d.get() + " queue triggered - " + this.e + " waiting";
        wh.p.g("AdQualityManager", "tag");
        wh.p.g(str, "message");
        Log.i("AdQualityManager", str);
    }

    public final void a(String str) {
        f5 f5Var = this.b;
        if (f5Var != null) {
            ((g5) f5Var).a("AdQualityManager", str);
        }
    }

    public final void a(Exception exc, String str) {
        ih.s sVar;
        if (exc != null) {
            f5 f5Var = this.b;
            if (f5Var != null) {
                ((g5) f5Var).a("AdQualityManager", str, exc);
                sVar = ih.s.a;
            } else {
                sVar = null;
            }
            if (sVar != null) {
                return;
            }
        }
        f5 f5Var2 = this.b;
        if (f5Var2 != null) {
            ((g5) f5Var2).b("AdQualityManager", g0.a("Error with null exception : ", str));
            ih.s sVar2 = ih.s.a;
        }
    }
}
