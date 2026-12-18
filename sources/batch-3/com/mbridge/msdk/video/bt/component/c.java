package com.mbridge.msdk.video.bt.component;

import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.aq;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: HandlerH5MessageManager.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c {
    private String a;
    public int b;
    public int c;

    /* JADX INFO: compiled from: HandlerH5MessageManager.java */
    public static final class b {
        private static c a = new c();
    }

    public static c a() {
        return b.a;
    }

    private c() {
        this.a = "handlerNativeResult";
        this.b = 0;
        this.c = 1;
    }

    public void a(Object obj, JSONObject jSONObject) {
        try {
            if (jSONObject != null && !TextUtils.isEmpty(jSONObject.toString())) {
                String strOptString = jSONObject.optString("uniqueIdentifier");
                String strOptString2 = jSONObject.optString("name");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                    int iOptInt = 0;
                    if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.toString())) {
                        iOptInt = jSONObjectOptJSONObject.optInt(aq.c, 0);
                    }
                    a(this.b, "receivedMessage", obj);
                    if (strOptString.equalsIgnoreCase("reporter")) {
                        com.mbridge.msdk.mbsignalcommon.Report.a.a().a(obj, strOptString2, jSONArrayOptJSONArray, iOptInt);
                        return;
                    } else {
                        if (strOptString.equalsIgnoreCase("MediaPlayer")) {
                            com.mbridge.msdk.video.bt.component.b.a().a(obj, strOptString2, jSONArrayOptJSONArray, iOptInt);
                            return;
                        }
                        return;
                    }
                }
                a(this.c, "module or method is null", obj);
                return;
            }
            a(this.c, "params is null", obj);
        } catch (Exception e) {
            o0.a("HandlerH5MessageManager", e.getMessage());
            a(this.c, e.getMessage(), obj);
        } catch (Throwable th) {
            o0.a("HandlerH5MessageManager", th.getMessage());
            a(this.c, th.getMessage(), obj);
        }
    }

    public void a(int i, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("message", str);
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e) {
            o0.a("HandlerH5MessageManager", e.getMessage());
        } catch (Throwable th) {
            o0.a("HandlerH5MessageManager", th.getMessage());
        }
    }
}
