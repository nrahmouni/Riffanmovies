package com.bytedance.sdk.component.adexpress.tV;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class tV {
    public static void IlO(com.bytedance.sdk.component.lEW.lEW lew, int i) {
        if (lew == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.IlO.IlO.EO EO = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
        ExecutorService executorServiceBWL = EO != null ? EO.bWL() : null;
        if (executorServiceBWL == null) {
            com.bytedance.sdk.component.lEW.vCE.IlO(lew, i);
        } else {
            lew.setPriority(i);
            executorServiceBWL.execute(lew);
        }
    }

    public static void MY(com.bytedance.sdk.component.lEW.lEW lew, int i) {
        if (lew == null) {
            return;
        }
        com.bytedance.sdk.component.adexpress.IlO.IlO.EO EO = com.bytedance.sdk.component.adexpress.IlO.IlO.IlO.IlO().EO();
        ExecutorService executorServiceHp = EO != null ? EO.hp() : null;
        if (executorServiceHp == null) {
            com.bytedance.sdk.component.lEW.vCE.IlO(lew);
        } else {
            lew.setPriority(i);
            executorServiceHp.execute(lew);
        }
    }

    public static ScheduledFuture IlO(Runnable runnable, long j2, TimeUnit timeUnit) {
        return com.bytedance.sdk.component.lEW.vCE.vCE().schedule(runnable, j2, timeUnit);
    }
}
