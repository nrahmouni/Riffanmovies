package com.applovin.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class l0 {
    private static final a a = new a("Age Restricted User", n4.p);
    private static final a b = new a("Has User Consent", n4.o);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f49c = new a("\"Do Not Sell\"", n4.q);

    public static class a {
        private final String a;
        private final n4 b;

        public Boolean b(Context context) {
            if (context != null) {
                return (Boolean) o4.a(this.b, null, context);
            }
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Failed to get value for key: " + this.b);
            return null;
        }

        public String a() {
            return this.a;
        }

        public a(String str, n4 n4Var) {
            this.a = str;
            this.b = n4Var;
        }

        public String a(Context context) {
            Boolean boolB = b(context);
            return boolB != null ? boolB.toString() : "No value set";
        }
    }

    public static a a() {
        return f49c;
    }

    public static a b() {
        return b;
    }

    public static boolean a(boolean z, Context context) {
        return a(n4.q, Boolean.valueOf(z), context);
    }

    public static boolean b(boolean z, Context context) {
        return a(n4.o, Boolean.valueOf(z), context);
    }

    public static a c() {
        return a;
    }

    public static String a(Context context) {
        return a(b, context) + a(f49c, context);
    }

    private static boolean a(n4 n4Var, Boolean bool, Context context) {
        if (context == null) {
            com.applovin.impl.sdk.o.h("AppLovinSdk", "Failed to update compliance value for key: " + n4Var);
            return false;
        }
        try {
            Boolean bool2 = (Boolean) o4.a(n4Var, null, context);
            o4.b(n4Var, bool, context);
            return bool2 == null || bool2 != bool;
        } catch (Throwable th) {
            com.applovin.impl.sdk.o.c("ComplianceManager", "Unable to update compliance", th);
            com.applovin.impl.sdk.k kVar = com.applovin.impl.sdk.k.C0;
            if (kVar != null) {
                kVar.E().a("ComplianceManager", "updateCompliance", th);
            }
            return false;
        }
    }

    private static String a(a aVar, Context context) {
        return "\n" + aVar.a + " - " + aVar.a(context);
    }
}
