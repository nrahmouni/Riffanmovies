package com.applovin.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.applovin.impl.sdk.utils.StringUtils;
import com.safedk.android.internal.partials.AppLovinVideoBridge;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class j {
    private final com.applovin.impl.sdk.k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f75b;

    public enum a {
        UNSPECIFIED("UNSPECIFIED"),
        REGULAR("REGULAR"),
        AD_RESPONSE_JSON("AD_RESPONSE_JSON");

        private final String a;

        @Override // java.lang.Enum
        public String toString() {
            return this.a;
        }

        a(String str) {
            this.a = str;
        }
    }

    public JSONObject a() {
        if (c() != a.AD_RESPONSE_JSON) {
            return null;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(AppLovinVideoBridge.stringInit(Base64.decode(this.f75b.substring(d().length()), 0), "UTF-8"));
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().a("AdToken", "Decoded token into ad response: " + jSONObject);
                }
                return jSONObject;
            } catch (JSONException e) {
                this.a.O();
                if (com.applovin.impl.sdk.o.a()) {
                    this.a.O().a("AdToken", "Unable to decode token '" + this.f75b + "' into JSON", e);
                }
                this.a.E().a("AdToken", "decodeFullAdResponseStr", e);
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            this.a.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.a.O().a("AdToken", "Unable to process ad response from token '" + this.f75b + "'", e2);
            }
            this.a.E().a("AdToken", "decodeFullAdResponse", e2);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        String str = this.f75b;
        String str2 = ((j) obj).f75b;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public String b() {
        return this.f75b;
    }

    public a c() {
        if (a(l4.y0) != null) {
            return a.REGULAR;
        }
        return a(l4.z0) != null ? a.AD_RESPONSE_JSON : a.UNSPECIFIED;
    }

    public String d() {
        String strA = a(l4.y0);
        if (!TextUtils.isEmpty(strA)) {
            return strA;
        }
        String strA2 = a(l4.z0);
        if (TextUtils.isEmpty(strA2)) {
            return null;
        }
        return strA2;
    }

    public int hashCode() {
        String str = this.f75b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "AdToken{id=" + StringUtils.prefixToIndex(32, this.f75b) + ", type=" + c() + '}';
    }

    public j(String str, com.applovin.impl.sdk.k kVar) {
        if (!TextUtils.isEmpty(str)) {
            if (kVar != null) {
                this.f75b = str;
                this.a = kVar;
                return;
            }
            throw new IllegalArgumentException("No sdk specified");
        }
        throw new IllegalArgumentException("Identifier is empty");
    }

    private String a(l4 l4Var) {
        for (String str : this.a.c(l4Var)) {
            if (this.f75b.startsWith(str)) {
                return str;
            }
        }
        return null;
    }
}
