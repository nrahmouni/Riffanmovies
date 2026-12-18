package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.facebook.internal.k0;
import fi.c;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: AuthenticationTokenHeader.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class AuthenticationTokenHeader implements Parcelable {
    public final String a;
    public final String b;
    public final String c;
    public static final b d = new b(null);
    public static final Parcelable.Creator<AuthenticationTokenHeader> CREATOR = new a();

    /* JADX INFO: compiled from: AuthenticationTokenHeader.kt */
    public static final class a implements Parcelable.Creator<AuthenticationTokenHeader> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public AuthenticationTokenHeader createFromParcel(Parcel parcel) {
            p.g(parcel, "source");
            return new AuthenticationTokenHeader(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public AuthenticationTokenHeader[] newArray(int i) {
            return new AuthenticationTokenHeader[i];
        }
    }

    /* JADX INFO: compiled from: AuthenticationTokenHeader.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }
    }

    public AuthenticationTokenHeader(String str) throws JSONException {
        p.g(str, "encodedHeaderString");
        if (!b(str)) {
            throw new IllegalArgumentException("Invalid Header".toString());
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        p.f(bArrDecode, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(bArrDecode, c.b));
        String string = jSONObject.getString("alg");
        p.f(string, "jsonObj.getString(\"alg\")");
        this.a = string;
        String string2 = jSONObject.getString("typ");
        p.f(string2, "jsonObj.getString(\"typ\")");
        this.b = string2;
        String string3 = jSONObject.getString("kid");
        p.f(string3, "jsonObj.getString(\"kid\")");
        this.c = string3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenHeader)) {
            return false;
        }
        AuthenticationTokenHeader authenticationTokenHeader = (AuthenticationTokenHeader) obj;
        return p.b(this.a, authenticationTokenHeader.a) && p.b(this.b, authenticationTokenHeader.b) && p.b(this.c, authenticationTokenHeader.c);
    }

    public final String a() {
        return this.c;
    }

    public final boolean b(String str) {
        k0.h(str, "encodedHeaderString");
        byte[] bArrDecode = Base64.decode(str, 0);
        p.f(bArrDecode, "decodedBytes");
        try {
            JSONObject jSONObject = new JSONObject(new String(bArrDecode, c.b));
            String strOptString = jSONObject.optString("alg");
            p.f(strOptString, "alg");
            boolean z = (strOptString.length() > 0) && p.b(strOptString, "RS256");
            String strOptString2 = jSONObject.optString("kid");
            p.f(strOptString2, "jsonObj.optString(\"kid\")");
            boolean z2 = strOptString2.length() > 0;
            String strOptString3 = jSONObject.optString("typ");
            p.f(strOptString3, "jsonObj.optString(\"typ\")");
            return z && z2 && (strOptString3.length() > 0);
        } catch (JSONException unused) {
            return false;
        }
    }

    public final JSONObject c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.a);
        jSONObject.put("typ", this.b);
        jSONObject.put("kid", this.c);
        return jSONObject;
    }

    public int hashCode() {
        return ((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "dest");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }

    public String toString() {
        String string = c().toString();
        p.f(string, "headerJsonObject.toString()");
        return string;
    }

    public AuthenticationTokenHeader(Parcel parcel) {
        p.g(parcel, "parcel");
        this.a = k0.l(parcel.readString(), "alg");
        this.b = k0.l(parcel.readString(), "typ");
        this.c = k0.l(parcel.readString(), "kid");
    }

    public AuthenticationTokenHeader(JSONObject jSONObject) throws JSONException {
        p.g(jSONObject, "jsonObject");
        String string = jSONObject.getString("alg");
        p.f(string, "jsonObject.getString(\"alg\")");
        this.a = string;
        String string2 = jSONObject.getString("typ");
        p.f(string2, "jsonObject.getString(\"typ\")");
        this.b = string2;
        String string3 = jSONObject.getString("kid");
        p.f(string3, "jsonObject.getString(\"kid\")");
        this.c = string3;
    }
}
