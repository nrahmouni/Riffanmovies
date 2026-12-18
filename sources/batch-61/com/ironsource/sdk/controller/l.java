package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import com.ironsource.ih;
import com.ironsource.s9;
import com.ironsource.sa;
import com.ironsource.sm;
import com.ironsource.t9;
import com.ironsource.u9;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public interface l {

    public interface a {
        void a(f.a aVar);
    }

    public interface b {
        void a(sm smVar);
    }

    void a();

    void a(Activity activity);

    void a(Context context);

    void a(sa saVar);

    void a(sa saVar, Map<String, String> map, s9 s9Var);

    void a(sa saVar, Map<String, String> map, t9 t9Var);

    void a(f.c cVar, a aVar);

    void a(String str, t9 t9Var);

    void a(String str, String str2, sa saVar, s9 s9Var);

    void a(String str, String str2, sa saVar, t9 t9Var);

    void a(String str, String str2, sa saVar, u9 u9Var);

    void a(JSONObject jSONObject);

    void a(JSONObject jSONObject, s9 s9Var);

    void a(JSONObject jSONObject, t9 t9Var);

    void a(JSONObject jSONObject, u9 u9Var);

    boolean a(String str);

    void b(Context context);

    void b(sa saVar);

    void b(sa saVar, Map<String, String> map, t9 t9Var);

    void b(JSONObject jSONObject);

    void d();

    void destroy();

    @Deprecated
    void e();

    void f();

    ih.c g();
}
