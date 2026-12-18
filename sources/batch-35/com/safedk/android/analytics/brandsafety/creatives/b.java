package com.safedk.android.analytics.brandsafety.creatives;

import com.safedk.android.utils.Logger;
import com.safedk.android.utils.k;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public class b {
    private static final String b = "MraidParser";
    private static final String c = "markup";
    private static final String d = "advDomain";
    private static final String e = "creativeId";
    private static final String f = "content";
    protected JSONObject a;

    public class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        public a() {
        }
    }

    public b(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public a a() {
        a aVar = new a();
        if (this.a != null) {
            try {
                String string = this.a.getString(f);
                aVar.a = this.a.getString(e);
                aVar.c = this.a.optString(d, null);
                aVar.d = a(new JSONObject(string));
                Logger.d(b, "mraid Markup (url encoded)=" + aVar.d);
                aVar.b = a(aVar.d);
                Logger.d(b, "mraid clickURL = " + aVar.b);
                aVar.e = b(aVar.d);
                Logger.d(b, "mraid videoUrl = " + aVar.e);
            } catch (JSONException e2) {
                Logger.d(b, "mraid error " + e2.getMessage() + " parsing" + this.a.toString());
            }
        }
        return aVar;
    }

    protected String a(JSONObject jSONObject) throws JSONException {
        return jSONObject.getString(c);
    }

    private String a(String str) {
        Matcher matcher = com.safedk.android.utils.f.ay().matcher(str);
        if (matcher.find()) {
            return c(matcher.group(0));
        }
        return null;
    }

    private String b(String str) {
        Matcher matcher = com.safedk.android.utils.f.az().matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private String c(String str) {
        String strE = k.e(com.safedk.android.utils.f.aA(), str);
        Logger.d(b, "found click url: " + strE);
        return strE;
    }
}
