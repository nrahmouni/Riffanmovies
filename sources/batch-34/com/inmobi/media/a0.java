package com.inmobi.media;

import android.util.Log;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class a0 extends Lambda implements vh.a {
    public final /* synthetic */ c0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(c0 c0Var) {
        super(0);
        this.a = c0Var;
    }

    public final Object invoke() throws JSONException {
        c0 c0Var = this.a;
        c0Var.getClass();
        wh.p.g("AdQualityBeaconExecutor", "tag");
        wh.p.g("beacon handler execute", "message");
        Log.i("AdQualityBeaconExecutor", "beacon handler execute");
        c0Var.b.set(true);
        ScheduledExecutorService scheduledExecutorService = e0.a;
        ih.h hVar = Db.a;
        int iA = R1.a((R1) hVar.getValue());
        f0 f0Var = (f0) hVar.getValue();
        f0Var.getClass();
        Log.i("AdQualityDao", "peek");
        List<AdQualityResult> listA = R1.a(f0Var, null, null, null, null, null, Integer.valueOf(iA), 31);
        if (listA.isEmpty()) {
            listA = jh.s.h();
        }
        for (AdQualityResult adQualityResult : listA) {
            if (adQualityResult != null) {
                AdConfig adConfig = c0Var.a;
                a6 a6Var = new a6(adQualityResult, new Kc(adConfig.getIncludeIdParams()), adConfig.getAdQuality());
                b0 b0Var = new b0(c0Var, adQualityResult);
                wh.p.g(b0Var, "onBeaconHit");
                wh.p.g("JsonBeaconRequest", "tag");
                wh.p.g("hitBeacon", "message");
                Log.i("JsonBeaconRequest", "hitBeacon");
                a6Var.f();
                lb lbVar = new lb(a6Var.z.getMaxRetries(), a6Var.z.getRetryInterval());
                wh.p.g(lbVar, "retryPolicy");
                ((l9) a6Var).w = lbVar;
                a6Var.a(new Z5(b0Var));
            }
        }
        c0Var.c.set(true);
        return ih.s.a;
    }
}
