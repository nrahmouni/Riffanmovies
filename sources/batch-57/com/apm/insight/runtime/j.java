package com.apm.insight.runtime;

import com.apm.insight.MonitorCrash;

/* JADX INFO: compiled from: MonitorCrashInner.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MonitorCrash f131a = null;
    private static int b = -1;
    private static int c;

    public static MonitorCrash a() {
        if (f131a == null) {
            MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(com.apm.insight.e.g(), "239017", 20079L, "2007-20250613121539", "com.apm.insight");
            f131a = monitorCrashInitSDK;
            monitorCrashInitSDK.config().setChannel("release");
        }
        return f131a;
    }

    public static void a(Throwable th, String str) {
        if (com.apm.insight.e.g() == null) {
            return;
        }
        if (b == -1) {
            b = 5;
        }
        int i = c;
        boolean z = true;
        if (i < b) {
            c = i + 1;
        } else {
            z = false;
        }
        if (z) {
            a().reportCustomErr(str, "INNER", th);
        }
    }
}
