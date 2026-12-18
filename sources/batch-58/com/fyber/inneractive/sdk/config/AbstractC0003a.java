package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.HashMap;

/* JADX INFO: renamed from: com.fyber.inneractive.sdk.config.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class AbstractC0003a {
    public static S a(String str) {
        IAConfigManager iAConfigManager = IAConfigManager.O;
        HashMap map = iAConfigManager.b;
        if (map != null && map.containsKey(str)) {
            return (S) iAConfigManager.b.get(str);
        }
        IAlog.c("Requested unit config doesn't exists - %s", new Object[]{str});
        return null;
    }
}
