package com.fyber.inneractive.sdk.config.global;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class m implements com.fyber.inneractive.sdk.cache.a {
    public final /* bridge */ /* synthetic */ void a(Object obj) {
    }

    public final String b() {
        return "IALastModifiedFromHeader.remote";
    }

    public final String c() {
        return "ia-remote.config";
    }

    public final boolean d() {
        return true;
    }

    public final Object a(String str) throws Exception {
        try {
            return l.a(new JSONObject(str));
        } catch (Exception e) {
            IAlog.b("internal error while parsing remote features config file", new Object[0]);
            if (IAlog.a <= 5) {
                e.printStackTrace();
            }
            throw e;
        }
    }

    public final String a() {
        int i = com.fyber.inneractive.sdk.config.k.a;
        if (System.getProperty("ia.testEnvironmentConfiguration.remoteConfigUrl") == null) {
            Locale locale = Locale.ENGLISH;
            return "https://cdn2.inner-active.mobi/ia-sdk-config/features_config.json";
        }
        return System.getProperty("ia.testEnvironmentConfiguration.remoteConfigUrl");
    }
}
