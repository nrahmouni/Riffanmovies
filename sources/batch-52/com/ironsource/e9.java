package com.ironsource;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class e9 {
    public static final String a = "SSA_CORE.SDKController.runFunction";

    public static String a(f9 f9Var) {
        return String.format("%1$s('%2$s%3$s'%4$s)", a, f9Var.b(), a(f9Var.c()), b(f9Var));
    }

    private static String a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0) ? "" : jSONObject.toString();
    }

    private static String b(f9 f9Var) {
        return (f9Var.d() == null || f9Var.a() == null) ? "" : String.format(", '%1$s', '%2$s'", f9Var.d(), f9Var.a());
    }
}
