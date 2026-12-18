package com.inmobi.media;

import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class c0 {
    public AdConfig a;
    public final AtomicBoolean b;
    public final AtomicBoolean c;
    public final HashMap d;

    public static final void a(c0 c0Var) {
        wh.p.g(c0Var, "this$0");
        ScheduledExecutorService scheduledExecutorService = e0.a;
        f0 f0Var = (f0) Db.a.getValue();
        f0Var.getClass();
        wh.p.g(c0Var, "queueUpdateListener");
        f0Var.b = c0Var;
    }

    public c0(AdConfig adConfig) {
        wh.p.g(adConfig, "adConfig");
        this.a = adConfig;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
        this.d = new HashMap();
        wh.p.g("AdQualityBeaconExecutor", "tag");
        wh.p.g("adding listener to dao", "message");
        Log.i("AdQualityBeaconExecutor", "adding listener to dao");
        Kb.a(new z6.o4(this));
    }

    public final void a() {
        if (this.b.get()) {
            wh.p.g("AdQualityBeaconExecutor", "tag");
            wh.p.g("executor already started. ignore.", "message");
            Log.i("AdQualityBeaconExecutor", "executor already started. ignore.");
        } else {
            if (!this.a.getAdQuality().getEnabled()) {
                wh.p.g("AdQualityBeaconExecutor", "tag");
                wh.p.g("kill switch encountered. skip", "message");
                Log.i("AdQualityBeaconExecutor", "kill switch encountered. skip");
                return;
            }
            wh.p.g("AdQualityBeaconExecutor", "tag");
            wh.p.g("beacon executor starting", "message");
            Log.i("AdQualityBeaconExecutor", "beacon executor starting");
            a0 a0Var = new a0(this);
            wh.p.g(a0Var, "execute");
            ScheduledExecutorService scheduledExecutorService = e0.a;
            e0.a(new c(a0Var));
        }
    }
}
