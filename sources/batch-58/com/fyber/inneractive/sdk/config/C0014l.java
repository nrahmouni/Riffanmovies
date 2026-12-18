package com.fyber.inneractive.sdk.config;

import java.util.HashMap;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class C0014l {
    public final HashMap a = new HashMap();

    public final boolean a() {
        try {
            if (this.a.containsKey("dsos")) {
                return Boolean.parseBoolean((String) this.a.get("dsos"));
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
