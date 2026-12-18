package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.j0;
import com.facebook.internal.k0;
import fi.c;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import o1.t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.o;
import wh.p;
import wh.v;

/* JADX INFO: compiled from: AuthenticationTokenClaims.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class AuthenticationTokenClaims implements Parcelable {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final long f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final Set<String> n;
    public final String o;
    public final Map<String, Integer> p;
    public final Map<String, String> q;
    public final Map<String, String> r;
    public final String s;
    public final String t;
    public static final b u = new b(null);
    public static final Parcelable.Creator<AuthenticationTokenClaims> CREATOR = new a();

    /* JADX INFO: compiled from: AuthenticationTokenClaims.kt */
    public static final class a implements Parcelable.Creator<AuthenticationTokenClaims> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public AuthenticationTokenClaims createFromParcel(Parcel parcel) {
            p.g(parcel, "source");
            return new AuthenticationTokenClaims(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public AuthenticationTokenClaims[] newArray(int i) {
            return new AuthenticationTokenClaims[i];
        }
    }

    /* JADX INFO: compiled from: AuthenticationTokenClaims.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }

        public final AuthenticationTokenClaims a(JSONObject jSONObject) throws JSONException {
            p.g(jSONObject, "jsonObject");
            String string = jSONObject.getString("jti");
            String string2 = jSONObject.getString("iss");
            String string3 = jSONObject.getString("aud");
            String string4 = jSONObject.getString("nonce");
            long j = jSONObject.getLong("exp");
            long j2 = jSONObject.getLong("iat");
            String string5 = jSONObject.getString("sub");
            String strB = b(jSONObject, "name");
            String strB2 = b(jSONObject, "given_name");
            String strB3 = b(jSONObject, "middle_name");
            String strB4 = b(jSONObject, "family_name");
            String strB5 = b(jSONObject, "email");
            String strB6 = b(jSONObject, "picture");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_friends");
            String strB7 = b(jSONObject, "user_birthday");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user_age_range");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_hometown");
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("user_location");
            String strB8 = b(jSONObject, "user_gender");
            String strB9 = b(jSONObject, "user_link");
            p.f(string, "jti");
            p.f(string2, "iss");
            p.f(string3, "aud");
            p.f(string4, "nonce");
            p.f(string5, "sub");
            return new AuthenticationTokenClaims(string, string2, string3, string4, j, j2, string5, strB, strB2, strB3, strB4, strB5, strB6, jSONArrayOptJSONArray == null ? null : j0.b0(jSONArrayOptJSONArray), strB7, jSONObjectOptJSONObject == null ? null : j0.n(jSONObjectOptJSONObject), jSONObjectOptJSONObject2 == null ? null : j0.o(jSONObjectOptJSONObject2), jSONObjectOptJSONObject3 != null ? j0.o(jSONObjectOptJSONObject3) : null, strB8, strB9);
        }

        public final String b(JSONObject jSONObject, String str) {
            p.g(jSONObject, "<this>");
            p.g(str, "name");
            if (jSONObject.has(str)) {
                return jSONObject.getString(str);
            }
            return null;
        }
    }

    public AuthenticationTokenClaims(String str, String str2) throws JSONException {
        p.g(str, "encodedClaims");
        p.g(str2, "expectedNonce");
        k0.h(str, "encodedClaims");
        byte[] bArrDecode = Base64.decode(str, 8);
        p.f(bArrDecode, "decodedBytes");
        JSONObject jSONObject = new JSONObject(new String(bArrDecode, c.b));
        if (!a(jSONObject, str2)) {
            throw new IllegalArgumentException("Invalid claims".toString());
        }
        String string = jSONObject.getString("jti");
        p.f(string, "jsonObj.getString(JSON_KEY_JIT)");
        this.a = string;
        String string2 = jSONObject.getString("iss");
        p.f(string2, "jsonObj.getString(JSON_KEY_ISS)");
        this.b = string2;
        String string3 = jSONObject.getString("aud");
        p.f(string3, "jsonObj.getString(JSON_KEY_AUD)");
        this.c = string3;
        String string4 = jSONObject.getString("nonce");
        p.f(string4, "jsonObj.getString(JSON_KEY_NONCE)");
        this.d = string4;
        this.e = jSONObject.getLong("exp");
        this.f = jSONObject.getLong("iat");
        String string5 = jSONObject.getString("sub");
        p.f(string5, "jsonObj.getString(JSON_KEY_SUB)");
        this.g = string5;
        b bVar = u;
        this.h = bVar.b(jSONObject, "name");
        this.i = bVar.b(jSONObject, "given_name");
        this.j = bVar.b(jSONObject, "middle_name");
        this.k = bVar.b(jSONObject, "family_name");
        this.l = bVar.b(jSONObject, "email");
        this.m = bVar.b(jSONObject, "picture");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("user_friends");
        this.n = jSONArrayOptJSONArray == null ? null : Collections.unmodifiableSet(j0.a0(jSONArrayOptJSONArray));
        this.o = bVar.b(jSONObject, "user_birthday");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("user_age_range");
        this.p = jSONObjectOptJSONObject == null ? null : Collections.unmodifiableMap(j0.n(jSONObjectOptJSONObject));
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("user_hometown");
        this.q = jSONObjectOptJSONObject2 == null ? null : Collections.unmodifiableMap(j0.o(jSONObjectOptJSONObject2));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("user_location");
        this.r = jSONObjectOptJSONObject3 != null ? Collections.unmodifiableMap(j0.o(jSONObjectOptJSONObject3)) : null;
        this.s = bVar.b(jSONObject, "user_gender");
        this.t = bVar.b(jSONObject, "user_link");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationTokenClaims)) {
            return false;
        }
        AuthenticationTokenClaims authenticationTokenClaims = (AuthenticationTokenClaims) obj;
        return p.b(this.a, authenticationTokenClaims.a) && p.b(this.b, authenticationTokenClaims.b) && p.b(this.c, authenticationTokenClaims.c) && p.b(this.d, authenticationTokenClaims.d) && this.e == authenticationTokenClaims.e && this.f == authenticationTokenClaims.f && p.b(this.g, authenticationTokenClaims.g) && p.b(this.h, authenticationTokenClaims.h) && p.b(this.i, authenticationTokenClaims.i) && p.b(this.j, authenticationTokenClaims.j) && p.b(this.k, authenticationTokenClaims.k) && p.b(this.l, authenticationTokenClaims.l) && p.b(this.m, authenticationTokenClaims.m) && p.b(this.n, authenticationTokenClaims.n) && p.b(this.o, authenticationTokenClaims.o) && p.b(this.p, authenticationTokenClaims.p) && p.b(this.q, authenticationTokenClaims.q) && p.b(this.r, authenticationTokenClaims.r) && p.b(this.s, authenticationTokenClaims.s) && p.b(this.t, authenticationTokenClaims.t);
    }

    public final boolean a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("jti");
        p.f(strOptString, "jti");
        if (strOptString.length() == 0) {
            return false;
        }
        try {
            String strOptString2 = jSONObject.optString("iss");
            p.f(strOptString2, "iss");
            if (!(strOptString2.length() == 0) && (p.b(new URL(strOptString2).getHost(), "facebook.com") || p.b(new URL(strOptString2).getHost(), "www.facebook.com"))) {
                String strOptString3 = jSONObject.optString("aud");
                p.f(strOptString3, "aud");
                if (!(strOptString3.length() == 0) && p.b(strOptString3, t.m())) {
                    long j = 1000;
                    if (new Date().after(new Date(jSONObject.optLong("exp") * j))) {
                        return false;
                    }
                    if (new Date().after(new Date((jSONObject.optLong("iat") * j) + 600000))) {
                        return false;
                    }
                    String strOptString4 = jSONObject.optString("sub");
                    p.f(strOptString4, "sub");
                    if (strOptString4.length() == 0) {
                        return false;
                    }
                    String strOptString5 = jSONObject.optString("nonce");
                    p.f(strOptString5, "nonce");
                    if (!(strOptString5.length() == 0) && p.b(strOptString5, str)) {
                        return true;
                    }
                }
            }
        } catch (MalformedURLException unused) {
        }
        return false;
    }

    @VisibleForTesting(otherwise = 2)
    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.a);
        jSONObject.put("iss", this.b);
        jSONObject.put("aud", this.c);
        jSONObject.put("nonce", this.d);
        jSONObject.put("exp", this.e);
        jSONObject.put("iat", this.f);
        String str = this.g;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.h;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.i;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.j;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.k;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.l;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.m;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        if (this.n != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) this.n));
        }
        String str8 = this.o;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        if (this.p != null) {
            jSONObject.put("user_age_range", new JSONObject(this.p));
        }
        if (this.q != null) {
            jSONObject.put("user_hometown", new JSONObject(this.q));
        }
        if (this.r != null) {
            jSONObject.put("user_location", new JSONObject(this.r));
        }
        String str9 = this.s;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.t;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    public int hashCode() {
        int iHashCode = (((((((((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + Long.hashCode(this.e)) * 31) + Long.hashCode(this.f)) * 31) + this.g.hashCode()) * 31;
        String str = this.h;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.i;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.l;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.m;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Set<String> set = this.n;
        int iHashCode8 = (iHashCode7 + (set == null ? 0 : set.hashCode())) * 31;
        String str7 = this.o;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, Integer> map = this.p;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.q;
        int iHashCode11 = (iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.r;
        int iHashCode12 = (iHashCode11 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str8 = this.s;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.t;
        return iHashCode13 + (str9 != null ? str9.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "dest");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
        parcel.writeString(this.k);
        parcel.writeString(this.l);
        parcel.writeString(this.m);
        if (this.n == null) {
            parcel.writeStringList(null);
        } else {
            parcel.writeStringList(new ArrayList(this.n));
        }
        parcel.writeString(this.o);
        parcel.writeMap(this.p);
        parcel.writeMap(this.q);
        parcel.writeMap(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
    }

    public String toString() {
        String string = b().toString();
        p.f(string, "claimsJsonObject.toString()");
        return string;
    }

    @VisibleForTesting(otherwise = 2)
    public AuthenticationTokenClaims(String str, String str2, String str3, String str4, long j, long j2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Collection<String> collection, String str12, Map<String, Integer> map, Map<String, String> map2, Map<String, String> map3, String str13, String str14) {
        p.g(str, "jti");
        p.g(str2, "iss");
        p.g(str3, "aud");
        p.g(str4, "nonce");
        p.g(str5, "sub");
        k0.h(str, "jti");
        k0.h(str2, "iss");
        k0.h(str3, "aud");
        k0.h(str4, "nonce");
        k0.h(str5, "sub");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = j;
        this.f = j2;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = str9;
        this.l = str10;
        this.m = str11;
        this.n = collection != null ? Collections.unmodifiableSet(new HashSet(collection)) : null;
        this.o = str12;
        this.p = map != null ? Collections.unmodifiableMap(new HashMap(map)) : null;
        this.q = map2 != null ? Collections.unmodifiableMap(new HashMap(map2)) : null;
        this.r = map3 != null ? Collections.unmodifiableMap(new HashMap(map3)) : null;
        this.s = str13;
        this.t = str14;
    }

    public AuthenticationTokenClaims(Parcel parcel) {
        p.g(parcel, "parcel");
        this.a = k0.l(parcel.readString(), "jti");
        this.b = k0.l(parcel.readString(), "iss");
        this.c = k0.l(parcel.readString(), "aud");
        this.d = k0.l(parcel.readString(), "nonce");
        this.e = parcel.readLong();
        this.f = parcel.readLong();
        this.g = k0.l(parcel.readString(), "sub");
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.l = parcel.readString();
        this.m = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.n = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.o = parcel.readString();
        HashMap hashMap = parcel.readHashMap(o.a.getClass().getClassLoader());
        hashMap = hashMap instanceof HashMap ? hashMap : null;
        this.p = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        v vVar = v.a;
        HashMap hashMap2 = parcel.readHashMap(vVar.getClass().getClassLoader());
        hashMap2 = hashMap2 instanceof HashMap ? hashMap2 : null;
        this.q = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(vVar.getClass().getClassLoader());
        hashMap3 = hashMap3 instanceof HashMap ? hashMap3 : null;
        this.r = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.s = parcel.readString();
        this.t = parcel.readString();
    }
}
