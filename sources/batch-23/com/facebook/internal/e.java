package com.facebook.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CustomTabUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class e {
    public static final e a = new e();
    public static final String[] b = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    public static final String a() {
        if (g2.a.d(e.class)) {
            return null;
        }
        try {
            Context contextL = o1.t.l();
            List<ResolveInfo> listQueryIntentServices = contextL.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
            wh.p.f(listQueryIntentServices, "context.packageManager.queryIntentServices(serviceIntent, 0)");
            HashSet hashSetW = jh.n.W(b);
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (it.hasNext()) {
                ServiceInfo serviceInfo = it.next().serviceInfo;
                if (serviceInfo != null && hashSetW.contains(serviceInfo.packageName)) {
                    return serviceInfo.packageName;
                }
            }
            return null;
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return null;
        }
    }

    public static final String b() {
        if (g2.a.d(e.class)) {
            return null;
        }
        try {
            return wh.p.p("fbconnect://cct.", o1.t.l().getPackageName());
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return null;
        }
    }

    public static final String c(String str) {
        if (g2.a.d(e.class)) {
            return null;
        }
        try {
            wh.p.g(str, "developerDefinedRedirectURI");
            k0 k0Var = k0.a;
            if (k0.d(o1.t.l(), str)) {
                return str;
            }
            return k0.d(o1.t.l(), b()) ? b() : "";
        } catch (Throwable th) {
            g2.a.b(th, e.class);
            return null;
        }
    }
}
