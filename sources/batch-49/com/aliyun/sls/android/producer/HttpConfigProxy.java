package com.aliyun.sls.android.producer;

import com.qihoo.SdkProtected.OSETSDK.a;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@a
public final class HttpConfigProxy {
    private static final Map<String, String> PLUGIN_USER_AGENTS = new LinkedHashMap();

    static {
        addPluginUserAgent("sls-android-sdk", "2.7.0");
    }

    private HttpConfigProxy() {
    }

    public static void addPluginUserAgent(String str, String str2) {
        PLUGIN_USER_AGENTS.put(str, str2);
    }

    public static String getUserAgent() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : PLUGIN_USER_AGENTS.entrySet()) {
            sb.append(entry.getKey());
            sb.append("/");
            sb.append(entry.getValue());
            sb.append(";");
        }
        return sb.substring(0, sb.length() - 1);
    }
}
