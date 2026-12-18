package com.mbridge.msdk.reward.controller;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: RewardVideoControllerInitTask.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public class c implements Runnable {
    private final Context a;
    private final String b;

    @Override // java.lang.Runnable
    public void run() {
        CopyOnWriteArrayList copyOnWriteArrayListC;
        if (this.a == null || TextUtils.isEmpty(this.b)) {
            return;
        }
        try {
            com.mbridge.msdk.reward.report.a.a(this.a, this.b);
            m0.a();
            m0.a(e.b(com.mbridge.msdk.foundation.same.directory.c.e));
            m0.a(e.b(com.mbridge.msdk.foundation.same.directory.c.g));
            com.mbridge.msdk.videocommon.setting.b.b().b(this.b);
            if (q0.a().a("c_d_v_w_i", false) || TextUtils.isEmpty(this.b) || (copyOnWriteArrayListC = com.mbridge.msdk.videocommon.cache.a.a().c(this.b, 1)) == null || copyOnWriteArrayListC.size() <= 0) {
                return;
            }
            com.mbridge.msdk.videocommon.download.b.getInstance().createUnitCache(this.a, this.b, copyOnWriteArrayListC, 94, null);
        } catch (Exception e) {
            if (MBridgeConstans.DEBUG) {
                o0.b("RewardVideoControllerInitTask", "initRewardVideoController task ", e);
            }
        }
    }

    public c(Context context, String str) {
        this.a = context;
        this.b = str;
    }
}
