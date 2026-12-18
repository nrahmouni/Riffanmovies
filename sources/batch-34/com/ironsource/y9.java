package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class y9 implements ba {
    private final SharedPreferences a;
    private final SharedPreferences.Editor b;

    public y9(Context context, String str) {
        wh.p.g(context, "context");
        wh.p.g(str, "fileName");
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.a = sharedPreferences;
        this.b = sharedPreferences.edit();
    }

    public void a(String str) {
        wh.p.g(str, a9.h.W);
        this.b.remove(str).apply();
    }

    public void a(String str, String str2) {
        wh.p.g(str, a9.h.W);
        wh.p.g(str2, a9.h.X);
        this.b.putString(str, str2).apply();
    }

    public Map<String, ?> allData() {
        Map<String, ?> all = this.a.getAll();
        wh.p.f(all, "sharedPreferences.all");
        return all;
    }

    public String getString(String str, String str2) {
        wh.p.g(str, a9.h.W);
        try {
            return this.a.getString(str, str2);
        } catch (Exception unused) {
            return null;
        }
    }
}
