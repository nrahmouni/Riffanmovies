package com.applovin.impl;

import android.net.Uri;
import android.webkit.URLUtil;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class j7 implements d4 {
    private a a;
    private Uri b;
    private String c;

    public enum a {
        UNSPECIFIED,
        STATIC,
        IFRAME,
        HTML
    }

    public static j7 a(c8 c8Var, j7 j7Var, com.applovin.impl.sdk.k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            if (j7Var == null) {
                j7Var = new j7();
            }
            if (j7Var.b == null && !StringUtils.isValidString(j7Var.c)) {
                String strA = a(c8Var, "StaticResource");
                if (URLUtil.isValidUrl(strA)) {
                    j7Var.b = Uri.parse(strA);
                    j7Var.a = a.STATIC;
                    return j7Var;
                }
                String strA2 = a(c8Var, "IFrameResource");
                if (StringUtils.isValidString(strA2)) {
                    j7Var.a = a.IFRAME;
                    if (URLUtil.isValidUrl(strA2)) {
                        j7Var.b = Uri.parse(strA2);
                    } else {
                        j7Var.c = strA2;
                    }
                    return j7Var;
                }
                String strA3 = a(c8Var, "HTMLResource");
                if (StringUtils.isValidString(strA3)) {
                    j7Var.a = a.HTML;
                    if (URLUtil.isValidUrl(strA3)) {
                        j7Var.b = Uri.parse(strA3);
                    } else {
                        j7Var.c = strA3;
                    }
                }
            }
            return j7Var;
        } catch (Throwable th) {
            kVar.O();
            if (com.applovin.impl.sdk.o.a()) {
                kVar.O().a("VastNonVideoResource", "Error occurred while initializing", th);
            }
            kVar.E().a("VastNonVideoResource", th);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j7)) {
            return false;
        }
        j7 j7Var = (j7) obj;
        if (this.a != j7Var.a) {
            return false;
        }
        Uri uri = this.b;
        if (uri == null ? j7Var.b != null : !uri.equals(j7Var.b)) {
            return false;
        }
        String str = this.c;
        String str2 = j7Var.c;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public String b() {
        return this.c;
    }

    public Uri c() {
        return this.b;
    }

    public a d() {
        return this.a;
    }

    public int hashCode() {
        a aVar = this.a;
        int iHashCode = (aVar != null ? aVar.hashCode() : 0) * 31;
        Uri uri = this.b;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "VastNonVideoResource{type=" + this.a + ", resourceUri=" + this.b + ", resourceContents='" + this.c + "'}";
    }

    private j7() {
    }

    private static String a(c8 c8Var, String str) {
        c8 c8VarC = c8Var.c(str);
        if (c8VarC != null) {
            return c8VarC.d();
        }
        return null;
    }

    public void a(Uri uri) {
        this.b = uri;
    }

    public void a(String str) {
        this.c = str;
    }

    public static j7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        if (jSONObject == null) {
            return null;
        }
        String string = JsonUtils.getString(jSONObject, NotificationCompat.MessagingStyle.Message.KEY_DATA_MIME_TYPE, null);
        a aVarValueOf = string == null ? null : a.valueOf(string);
        String string2 = JsonUtils.getString(jSONObject, "resource_uri", null);
        Uri uri = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        j7 j7Var = new j7();
        j7Var.a = aVarValueOf;
        j7Var.b = uri;
        j7Var.c = JsonUtils.getString(jSONObject, "resource_contents", null);
        return j7Var;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        a aVar = this.a;
        JsonUtils.putString(jSONObject, NotificationCompat.MessagingStyle.Message.KEY_DATA_MIME_TYPE, aVar == null ? null : aVar.toString());
        Uri uri = this.b;
        JsonUtils.putString(jSONObject, "resource_uri", uri != null ? uri.toString() : null);
        JsonUtils.putString(jSONObject, "resource_contents", this.c);
        return jSONObject;
    }
}
