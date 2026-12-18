package com.bytedance.sdk.component.IlO;

import com.safedk.android.internal.partials.PangleVideoBridge;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class lEW {
    private rp IlO;

    public static lEW IlO(rp rpVar) {
        return new lEW(rpVar);
    }

    public <T> T IlO(String str, Type type) throws JSONException {
        IlO(str);
        return (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) ? (T) PangleVideoBridge.jsonObjectInit(str) : (T) this.IlO.IlO(str, type);
    }

    private lEW(rp rpVar) {
        this.IlO = rpVar;
    }

    public <T> String IlO(T t) {
        String string;
        if (t == null) {
            return "{}";
        }
        if (!(t instanceof JSONObject) && !(t instanceof JSONArray)) {
            string = this.IlO.IlO(t);
        } else {
            string = t.toString();
        }
        IlO(string);
        return string;
    }

    private static void IlO(String str) {
        if (str.startsWith("{") && str.endsWith("}")) {
            return;
        }
        DmF.IlO(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
