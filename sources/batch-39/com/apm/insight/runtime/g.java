package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;
import com.apm.insight.ICommonParams;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DefaultCommonParams.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class g {
    private String a = null;
    private int b = -1;

    public static com.apm.insight.nativecrash.b a(Context context) {
        return new com.apm.insight.nativecrash.b(context, new ICommonParams() { // from class: com.apm.insight.runtime.g.1
            public final String getDeviceId() {
                return null;
            }

            public final List<String> getPatchInfo() {
                return null;
            }

            public final Map<String, Integer> getPluginInfo() {
                return null;
            }

            public final String getSessionId() {
                return null;
            }

            public final long getUserId() {
                return 0L;
            }

            public final Map<String, Object> getCommonParams() {
                return new HashMap();
            }
        });
    }

    public final void a(String str) {
        this.a = str;
        o.a().a(str);
    }

    public final boolean b() {
        return this.a != null;
    }

    public final String a() {
        if (!TextUtils.isEmpty(this.a) && !"0".equals(this.a)) {
            return this.a;
        }
        String strD = com.apm.insight.e.a().d();
        this.a = strD;
        if (!TextUtils.isEmpty(strD) && !"0".equals(this.a)) {
            return this.a;
        }
        String strB = o.a().b();
        this.a = strB;
        return strB;
    }
}
