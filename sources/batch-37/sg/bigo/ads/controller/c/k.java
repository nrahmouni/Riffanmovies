package sg.bigo.ads.controller.c;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class k implements sg.bigo.ads.api.core.c.b {
    private String a;
    private final String b;
    private final int c;
    private final JSONArray d;
    private final String e;
    private final int f;
    private final String g;
    private final int h;
    private final String i;
    private final Map<String, String> j = new LinkedHashMap();
    private final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f44l;

    public k(@NonNull JSONObject jSONObject) {
        this.a = jSONObject.optString("land_url", "");
        this.b = jSONObject.optString("deeplink_url", "");
        this.c = jSONObject.optInt("web_ad_model", 0);
        this.e = jSONObject.optString("return_tracker_url", "");
        this.f = jSONObject.optInt("land_preload_type", 0);
        this.g = jSONObject.optString("click_open_pkg", "");
        this.h = jSONObject.optInt("probe_interval", 0);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pixel");
        if (jSONObjectOptJSONObject != null) {
            this.i = jSONObjectOptJSONObject.optString("host", "");
            String strOptString = jSONObjectOptJSONObject.optString("value", "");
            if (!sg.bigo.ads.common.utils.q.a(strOptString)) {
                b(strOptString);
            }
        } else {
            this.i = "";
        }
        this.k = jSONObject.optString("pre_landing_url", "");
        this.f44l = jSONObject.optInt("pre_landing_scene", 0);
        this.d = jSONObject.optJSONArray("webview_bundle");
    }

    private void b(String str) {
        this.j.clear();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split("&")) {
            if (str2.indexOf("=") >= 0) {
                String strSubstring = str2.substring(0, str2.indexOf("="));
                if (!TextUtils.isEmpty(strSubstring)) {
                    String str3 = this.j.get(strSubstring);
                    if (sg.bigo.ads.common.utils.q.b(str3)) {
                        str2 = str3 + "&" + str2;
                    }
                    this.j.put(strSubstring, str2);
                }
            }
        }
    }

    public final String a() {
        return this.a;
    }

    public final void a(@NonNull String str) {
        this.a = str;
    }

    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final JSONArray d() {
        return this.d;
    }

    public final String e() {
        return this.e;
    }

    public final int f() {
        return this.f;
    }

    public final String g() {
        return this.g;
    }

    public final String h() {
        return this.i;
    }

    public final Map<String, String> i() {
        return this.j;
    }

    public final String j() {
        return this.k;
    }

    public final int k() {
        return this.f44l;
    }
}
