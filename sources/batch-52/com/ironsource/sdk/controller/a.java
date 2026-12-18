package com.ironsource.sdk.controller;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.ah;
import com.ironsource.dw;
import com.ironsource.fh;
import com.ironsource.jr;
import com.ironsource.n9;
import com.ironsource.sw;
import com.ironsource.uk;
import com.safedk.android.internal.partials.IronSourceVideoBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class a implements ah {
    private static final String d = "loadWithUrl";
    private static final String e = "sendMessage";
    public static final String f = "removeAdView";
    public static final String g = "webviewAction";
    public static final String h = "handleGetViewVisibility";
    private static final String i = "functionName";
    private static final String j = "functionParams";
    private static final String k = "success";
    private static final String l = "fail";
    public static final String m = "errMsg";
    private static final String n = "%s | unsupported AdViews API";
    private sw a;
    private fh b = fh.a();
    private Context c;

    public static class b {
        public String a;
        public JSONObject b;
        public String c;
        public String d;

        private b() {
        }
    }

    public a(Context context) {
        this.c = context;
    }

    private b a(String str) throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit(str);
        b bVar = new b();
        bVar.a = jSONObjectJsonObjectInit.optString(i);
        bVar.b = jSONObjectJsonObjectInit.optJSONObject(j);
        bVar.c = jSONObjectJsonObjectInit.optString("success");
        bVar.d = jSONObjectJsonObjectInit.optString(l);
        return bVar;
    }

    public void a(sw swVar) {
        this.a = swVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void a(String str, uk ukVar) throws Exception {
        b bVarA = a(str);
        jr jrVar = new jr();
        try {
            String str2 = bVarA.a;
            byte b2 = -1;
            switch (str2.hashCode()) {
                case -1384357108:
                    if (str2.equals(f)) {
                        b2 = 2;
                    }
                    break;
                case 691453791:
                    if (str2.equals(e)) {
                        b2 = 1;
                    }
                    break;
                case 842351363:
                    if (str2.equals(d)) {
                        b2 = 0;
                    }
                    break;
                case 1182065477:
                    if (str2.equals(h)) {
                        b2 = 3;
                    }
                    break;
                case 1491535759:
                    if (str2.equals(g)) {
                        b2 = 4;
                    }
                    break;
            }
            if (b2 == 0) {
                this.b.a(this, bVarA.b, this.c, bVarA.c, bVarA.d);
                return;
            }
            if (b2 == 1) {
                this.b.d(bVarA.b, bVarA.c, bVarA.d);
                return;
            }
            if (b2 == 2) {
                this.b.c(bVarA.b, bVarA.c, bVarA.d);
            } else if (b2 == 3) {
                this.b.a(bVarA.b, bVarA.c, bVarA.d);
            } else {
                if (b2 != 4) {
                    throw new IllegalArgumentException(String.format(n, bVarA.a));
                }
                this.b.b(bVarA.b, bVarA.c, bVarA.d);
            }
        } catch (Exception e2) {
            n9.d().a(e2);
            jrVar.b("errMsg", e2.getMessage());
            String strC = this.b.c(bVarA.b);
            if (!TextUtils.isEmpty(strC)) {
                jrVar.b("adViewId", strC);
            }
            ukVar.a(false, bVarA.d, jrVar);
        }
    }

    @Override // com.ironsource.ah
    public void a(String str, String str2, String str3) {
        a(str, dw.a(str2, str3));
    }

    @Override // com.ironsource.ah
    public void a(String str, JSONObject jSONObject) {
        if (this.a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.a.a(str, jSONObject);
    }
}
