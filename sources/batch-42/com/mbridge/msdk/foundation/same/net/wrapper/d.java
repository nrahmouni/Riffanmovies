package com.mbridge.msdk.foundation.same.net.wrapper;

import android.text.TextUtils;
import com.ironsource.vi;
import com.mbridge.msdk.foundation.tools.o0;
import org.json.JSONObject;

/* JADX INFO: compiled from: CommonMBListener.java */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public abstract class d extends com.mbridge.msdk.foundation.same.net.c<JSONObject> {
    private static final String a = "d";

    public abstract void a(String str);

    public abstract void a(JSONObject jSONObject);

    private void a(com.mbridge.msdk.foundation.same.net.e<JSONObject> eVar) {
        if (eVar.b.d == 204) {
            a(new JSONObject());
        } else {
            b(eVar);
        }
    }

    private void b(com.mbridge.msdk.foundation.same.net.e<JSONObject> eVar) {
        Object obj = eVar.c;
        if (obj == null) {
            a("response result is null");
            return;
        }
        int iOptInt = ((JSONObject) obj).optInt("status", -9999);
        if (iOptInt == -9999) {
            a((JSONObject) eVar.c);
            return;
        }
        if (iOptInt == 1 || iOptInt == 200) {
            a(((JSONObject) eVar.c).optJSONObject(vi.a));
            return;
        }
        String strOptString = ((JSONObject) eVar.c).optString("msg");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = "error message is null";
        }
        a(strOptString);
    }

    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        o0.b(a, "errorCode = " + aVar.a);
        a(com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    public void onSuccess(com.mbridge.msdk.foundation.same.net.e<JSONObject> eVar) {
        if (eVar == null) {
            a("response is null");
            return;
        }
        super.onSuccess(eVar);
        if (eVar.b == null) {
            b(eVar);
        } else {
            a(eVar);
        }
    }
}
