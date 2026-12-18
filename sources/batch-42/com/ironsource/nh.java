package com.ironsource;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class nh implements gf {
    private static Map<String, Object> a = new HashMap();

    public static class b {
        public String a;
        public String b;
        public String c;
        public Context d;
        public String e;

        public b a(Context context) {
            this.d = context;
            return this;
        }

        public b a(String str) {
            this.b = str;
            return this;
        }

        public nh a() {
            return new nh(this);
        }

        public b b(String str) {
            this.c = str;
            return this;
        }

        public b c(String str) {
            this.a = str;
            return this;
        }

        public b d(String str) {
            this.e = str;
            return this;
        }
    }

    private nh(b bVar) {
        a(bVar);
        a(bVar.d);
    }

    private void a(Context context) {
        a.put("connectiontype", x8.b(context));
        a.put("rawconnectiontype", x8.d(context));
    }

    private void a(b bVar) {
        Context context = bVar.d;
        wa waVarB = wa.b(context);
        a.put("deviceos", SDKUtils.encodeString(waVarB.e()));
        a.put("deviceosversion", SDKUtils.encodeString(waVarB.f()));
        a.put("deviceapilevel", Integer.valueOf(waVarB.a()));
        a.put("deviceoem", SDKUtils.encodeString(waVarB.d()));
        a.put("devicemodel", SDKUtils.encodeString(waVarB.c()));
        a.put("bundleid", SDKUtils.encodeString(context.getPackageName()));
        a.put("applicationkey", SDKUtils.encodeString(bVar.b));
        a.put("sessionid", SDKUtils.encodeString(bVar.a));
        a.put("sdkversion", SDKUtils.encodeString(SDKUtils.getSDKVersion()));
        a.put("env", "prod");
        a.put("origin", "n");
        if (TextUtils.isEmpty(bVar.e)) {
            return;
        }
        a.put("applicationuserid", SDKUtils.encodeString(bVar.e));
    }

    public static void a(String str) {
        a.put("connectiontype", SDKUtils.encodeString(str));
    }

    public static void b(String str) {
        a.put("rawconnectiontype", SDKUtils.encodeString(str));
    }

    @Override // com.ironsource.gf
    public Map<String, Object> a() {
        return a;
    }
}
