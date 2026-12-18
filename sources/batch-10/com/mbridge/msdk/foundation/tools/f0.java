package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;

/* JADX INFO: compiled from: NetManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class f0 {
    private static ConnectivityManager a;

    public static synchronized ConnectivityManager a() {
        try {
            if (a == null && com.mbridge.msdk.foundation.controller.c.m().d() != null) {
                a = (ConnectivityManager) com.mbridge.msdk.foundation.controller.c.m().d().getSystemService("connectivity");
            }
        } catch (Exception e) {
            o0.b("NetManager", e.getMessage());
        }
        return a;
    }
}
