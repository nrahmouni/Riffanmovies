package com.ironsource;

import android.app.Activity;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@Deprecated
public interface kr {
    void a(Activity activity);

    void a(String str, String str2, int i);

    void a(String str, String str2, String str3, Map<String, String> map, po poVar);

    void a(String str, String str2, String str3, Map<String, String> map, uo uoVar);

    void a(JSONObject jSONObject);

    boolean a(String str);

    void b(JSONObject jSONObject);

    void c(JSONObject jSONObject);

    void onPause(Activity activity);

    void onResume(Activity activity);
}
