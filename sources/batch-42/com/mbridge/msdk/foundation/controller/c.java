package com.mbridge.msdk.foundation.controller;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: MBSDKContext.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class c extends a {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile c s;

    @Override // com.mbridge.msdk.foundation.controller.a
    public void a(a.e eVar) {
    }

    public static c m() {
        if (s == null) {
            synchronized (c.class) {
                if (s == null) {
                    s = new c();
                }
            }
        }
        return s;
    }

    private c() {
    }
}
