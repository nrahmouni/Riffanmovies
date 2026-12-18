package com.inmobi.media;

import android.os.Build;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class qc {
    public TelemetryConfig a;

    public final void a(b1 b1Var) {
        if (Build.VERSION.SDK_INT < 30 || b1Var == null || b1Var.g != 6) {
            return;
        }
        a("ANREvent", b1Var);
    }

    public qc(TelemetryConfig telemetryConfig) {
        wh.p.g(telemetryConfig, "telemetryConfig");
        this.a = telemetryConfig;
    }

    public final void a(String str, x5 x5Var) {
        if (this.a.getPriorityEventsList().contains(str) && x5Var != null && Xc.a(x5Var)) {
            ic.b(str, new LinkedHashMap(), mc.SDK);
        }
    }
}
