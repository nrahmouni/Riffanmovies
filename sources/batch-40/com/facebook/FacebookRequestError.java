package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.VisibleForTesting;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import java.net.HttpURLConnection;
import java.util.Arrays;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;
import wh.i;
import wh.p;

/* JADX INFO: compiled from: FacebookRequestError.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class FacebookRequestError implements Parcelable {
    public final int a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final JSONObject g;
    public final JSONObject h;
    public final Object i;
    public final HttpURLConnection j;
    public final String k;
    public FacebookException l;
    public final Category m;
    public final String n;
    public static final b o = new b(null);
    public static final c p = new c(200, 299);
    public static final Parcelable.Creator<FacebookRequestError> CREATOR = new a();

    /* JADX INFO: compiled from: FacebookRequestError.kt */
    public enum Category {
        LOGIN_RECOVERABLE,
        OTHER,
        TRANSIENT;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Category[] valuesCustom() {
            Category[] categoryArrValuesCustom = values();
            return (Category[]) Arrays.copyOf(categoryArrValuesCustom, categoryArrValuesCustom.length);
        }
    }

    /* JADX INFO: compiled from: FacebookRequestError.kt */
    public static final class a implements Parcelable.Creator<FacebookRequestError> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public FacebookRequestError createFromParcel(Parcel parcel) {
            p.g(parcel, "parcel");
            return new FacebookRequestError(parcel, (i) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public FacebookRequestError[] newArray(int i) {
            return new FacebookRequestError[i];
        }
    }

    /* JADX INFO: compiled from: FacebookRequestError.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }

        public final synchronized j b() {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            q qVarF = FetchedAppSettingsManager.f(t.m());
            if (qVarF == null) {
                return j.g.b();
            }
            return qVarF.c();
        }

        public final FacebookRequestError a(JSONObject jSONObject, Object obj, HttpURLConnection httpURLConnection) {
            String strOptString;
            int iOptInt;
            boolean z;
            String strOptString2;
            String strOptString3;
            String str;
            String str2;
            p.g(jSONObject, "singleResult");
            try {
                if (jSONObject.has("code")) {
                    int i = jSONObject.getInt("code");
                    Object objK = j0.K(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT");
                    if (objK != null && (objK instanceof JSONObject)) {
                        boolean zOptBoolean = true;
                        zOptBoolean = false;
                        int iOptInt2 = -1;
                        if (((JSONObject) objK).has("error")) {
                            JSONObject jSONObject2 = (JSONObject) j0.K((JSONObject) objK, "error", null);
                            strOptString = jSONObject2 == null ? null : jSONObject2.optString("type", null);
                            String strOptString4 = jSONObject2 == null ? null : jSONObject2.optString("message", null);
                            int iOptInt3 = jSONObject2 == null ? -1 : jSONObject2.optInt("code", -1);
                            if (jSONObject2 != null) {
                                iOptInt2 = jSONObject2.optInt("error_subcode", -1);
                            }
                            strOptString2 = jSONObject2 == null ? null : jSONObject2.optString("error_user_msg", null);
                            strOptString3 = jSONObject2 == null ? null : jSONObject2.optString("error_user_title", null);
                            if (jSONObject2 != null) {
                                zOptBoolean = jSONObject2.optBoolean("is_transient", false);
                            }
                            z = zOptBoolean;
                            str = strOptString4;
                            iOptInt = iOptInt2;
                            iOptInt2 = iOptInt3;
                            str2 = strOptString;
                        } else if (((JSONObject) objK).has("error_code") || ((JSONObject) objK).has("error_msg") || ((JSONObject) objK).has("error_reason")) {
                            strOptString = ((JSONObject) objK).optString("error_reason", null);
                            String strOptString5 = ((JSONObject) objK).optString("error_msg", null);
                            int iOptInt4 = ((JSONObject) objK).optInt("error_code", -1);
                            iOptInt = ((JSONObject) objK).optInt("error_subcode", -1);
                            iOptInt2 = iOptInt4;
                            z = false;
                            strOptString2 = null;
                            strOptString3 = null;
                            str = strOptString5;
                            str2 = strOptString;
                        } else {
                            z = false;
                            iOptInt = -1;
                            str2 = null;
                            str = null;
                            strOptString2 = null;
                            strOptString3 = null;
                        }
                        if (zOptBoolean) {
                            return new FacebookRequestError(i, iOptInt2, iOptInt, str2, str, strOptString3, strOptString2, (JSONObject) objK, jSONObject, obj, httpURLConnection, null, z, null);
                        }
                    }
                    if (!c().a(i)) {
                        return new FacebookRequestError(i, -1, -1, null, null, null, null, jSONObject.has("body") ? (JSONObject) j0.K(jSONObject, "body", "FACEBOOK_NON_JSON_RESULT") : null, jSONObject, obj, httpURLConnection, null, false, null);
                    }
                }
            } catch (JSONException unused) {
            }
            return null;
        }

        public final c c() {
            return FacebookRequestError.p;
        }
    }

    /* JADX INFO: compiled from: FacebookRequestError.kt */
    public static final class c {
        public final int a;
        public final int b;

        public final boolean a(int i) {
            return i <= this.b && this.a <= i;
        }

        public c(int i, int i2) {
            this.a = i;
            this.b = i2;
        }
    }

    public FacebookRequestError(int i, int i2, int i3, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, FacebookException facebookException, boolean z) {
        boolean z2;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = str3;
        this.f = str4;
        this.g = jSONObject;
        this.h = jSONObject2;
        this.i = obj;
        this.j = httpURLConnection;
        this.k = str2;
        if (facebookException != null) {
            this.l = facebookException;
            z2 = true;
        } else {
            this.l = new FacebookServiceException(this, c());
            z2 = false;
        }
        Category categoryC = z2 ? Category.OTHER : o.b().c(i2, i3, z);
        this.m = categoryC;
        this.n = o.b().d(categoryC);
    }

    public /* synthetic */ FacebookRequestError(int i, int i2, int i3, String str, String str2, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, Object obj, HttpURLConnection httpURLConnection, FacebookException facebookException, boolean z, i iVar) {
        this(i, i2, i3, str, str2, str3, str4, jSONObject, jSONObject2, obj, httpURLConnection, facebookException, z);
    }

    public /* synthetic */ FacebookRequestError(Parcel parcel, i iVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int b() {
        return this.b;
    }

    public final String c() {
        String str = this.k;
        if (str != null) {
            return str;
        }
        FacebookException facebookException = this.l;
        if (facebookException == null) {
            return null;
        }
        return facebookException.getLocalizedMessage();
    }

    public final String d() {
        return this.d;
    }

    public final FacebookException e() {
        return this.l;
    }

    public final int f() {
        return this.a;
    }

    public final int g() {
        return this.c;
    }

    public String toString() {
        String str = "{HttpStatus: " + this.a + ", errorCode: " + this.b + ", subErrorCode: " + this.c + ", errorType: " + this.d + ", errorMessage: " + c() + "}";
        p.f(str, "StringBuilder(\"{HttpStatus: \")\n        .append(requestStatusCode)\n        .append(\", errorCode: \")\n        .append(errorCode)\n        .append(\", subErrorCode: \")\n        .append(subErrorCode)\n        .append(\", errorType: \")\n        .append(errorType)\n        .append(\", errorMessage: \")\n        .append(errorMessage)\n        .append(\"}\")\n        .toString()");
        return str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        p.g(parcel, "out");
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeString(this.d);
        parcel.writeString(c());
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }

    @VisibleForTesting(otherwise = 4)
    public FacebookRequestError(HttpURLConnection httpURLConnection, Exception exc) {
        this(-1, -1, -1, null, null, null, null, null, null, null, httpURLConnection, exc instanceof FacebookException ? (FacebookException) exc : new FacebookException(exc), false);
    }

    public FacebookRequestError(int i, String str, String str2) {
        this(-1, i, -1, str, str2, null, null, null, null, null, null, null, false);
    }

    public FacebookRequestError(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), null, null, null, null, null, false);
    }
}
