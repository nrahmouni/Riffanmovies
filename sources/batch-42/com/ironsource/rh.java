package com.ironsource;

import com.safedk.android.internal.partials.IronSourceVideoBridge;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public class rh extends File {
    public rh(String str) {
        super(str);
    }

    public rh(String str, String str2) {
        super(str, str2);
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObjectJsonObjectInit = IronSourceVideoBridge.jsonObjectInit();
        jSONObjectJsonObjectInit.put(sh.a, getName());
        jSONObjectJsonObjectInit.put("path", getPath());
        jSONObjectJsonObjectInit.put(sh.c, lastModified());
        if (isFile()) {
            jSONObjectJsonObjectInit.put(sh.f, length());
        }
        return jSONObjectJsonObjectInit;
    }

    @Override // java.io.File
    public String toString() {
        return "ISNFile(name: " + getName() + ", path: " + getPath() + ", isFile: " + isFile() + ", isDirectory: " + isDirectory() + ", lastModified: " + lastModified() + ", length: " + length() + ")";
    }
}
