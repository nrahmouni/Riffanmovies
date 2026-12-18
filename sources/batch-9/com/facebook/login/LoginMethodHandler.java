package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.GraphRequest;
import com.facebook.appevents.x;
import com.facebook.internal.j0;
import fi.b0;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import o1.t;
import o1.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoginMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@VisibleForTesting(otherwise = 3)
public abstract class LoginMethodHandler implements Parcelable {
    public static final a c = new a(null);
    public Map<String, String> a;
    public LoginClient b;

    /* JADX INFO: compiled from: LoginMethodHandler.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final AccessToken a(Bundle bundle, AccessTokenSource accessTokenSource, String str) {
            String string;
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "applicationId");
            j0 j0Var = j0.a;
            Date dateW = j0.w(bundle, "com.facebook.platform.extra.EXPIRES_SECONDS_SINCE_EPOCH", new Date(0L));
            ArrayList<String> stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
            Date dateW2 = j0.w(bundle, "com.facebook.platform.extra.EXTRA_DATA_ACCESS_EXPIRATION_TIME", new Date(0L));
            if (string2 != null) {
                if (!(string2.length() == 0) && (string = bundle.getString("com.facebook.platform.extra.USER_ID")) != null) {
                    if (!(string.length() == 0)) {
                        return new AccessToken(string2, str, string, stringArrayList, null, null, accessTokenSource, dateW, new Date(), dateW2, bundle.getString("graph_domain"));
                    }
                }
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0074 */
        /* JADX WARN: Code duplicated, block: B:30:0x00b2 */
        /* JADX WARN: Code duplicated, block: B:43:0x00ef */
        public final AccessToken b(Collection<String> collection, Bundle bundle, AccessTokenSource accessTokenSource, String str) throws FacebookException {
            Collection<String> collectionD;
            ArrayList arrayListD;
            ArrayList arrayListD2;
            wh.p.g(bundle, "bundle");
            wh.p.g(str, "applicationId");
            j0 j0Var = j0.a;
            Date dateW = j0.w(bundle, "expires_in", new Date());
            String string = bundle.getString("access_token");
            if (string == null) {
                return null;
            }
            Date dateW2 = j0.w(bundle, "data_access_expiration_time", new Date(0L));
            String string2 = bundle.getString("granted_scopes");
            if (string2 == null) {
                collectionD = collection;
            } else {
                if (string2.length() > 0) {
                    Object[] array = b0.K0(string2, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr = (String[]) array;
                    collectionD = jh.s.d(Arrays.copyOf(strArr, strArr.length));
                } else {
                    collectionD = collection;
                }
            }
            String string3 = bundle.getString("denied_scopes");
            if (string3 == null) {
                arrayListD = null;
            } else {
                if (string3.length() > 0) {
                    Object[] array2 = b0.K0(string3, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                    if (array2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr2 = (String[]) array2;
                    arrayListD = jh.s.d(Arrays.copyOf(strArr2, strArr2.length));
                } else {
                    arrayListD = null;
                }
            }
            String string4 = bundle.getString("expired_scopes");
            if (string4 == null) {
                arrayListD2 = null;
            } else {
                if (string4.length() > 0) {
                    Object[] array3 = b0.K0(string4, new String[]{","}, false, 0, 6, null).toArray(new String[0]);
                    if (array3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr3 = (String[]) array3;
                    arrayListD2 = jh.s.d(Arrays.copyOf(strArr3, strArr3.length));
                } else {
                    arrayListD2 = null;
                }
            }
            if (j0.X(string)) {
                return null;
            }
            return new AccessToken(string, str, e(bundle.getString("signed_request")), collectionD, arrayListD, arrayListD2, accessTokenSource, dateW, new Date(), dateW2, bundle.getString("graph_domain"));
        }

        public final AuthenticationToken c(Bundle bundle, String str) throws FacebookException {
            wh.p.g(bundle, "bundle");
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string != null) {
                if (!(string.length() == 0) && str != null) {
                    if (!(str.length() == 0)) {
                        try {
                            return new AuthenticationToken(string, str);
                        } catch (Exception e) {
                            throw new FacebookException(e.getMessage());
                        }
                    }
                }
            }
            return null;
        }

        public final AuthenticationToken d(Bundle bundle, String str) throws FacebookException {
            wh.p.g(bundle, "bundle");
            String string = bundle.getString("id_token");
            if (string != null) {
                if (!(string.length() == 0) && str != null) {
                    if (!(str.length() == 0)) {
                        try {
                            return new AuthenticationToken(string, str);
                        } catch (Exception e) {
                            throw new FacebookException(e.getMessage(), e);
                        }
                    }
                }
            }
            return null;
        }

        public final String e(String str) throws FacebookException {
            if (str != null) {
                if (!(str.length() == 0)) {
                    try {
                        Object[] array = b0.K0(str, new String[]{"."}, false, 0, 6, null).toArray(new String[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        String[] strArr = (String[]) array;
                        if (strArr.length == 2) {
                            byte[] bArrDecode = Base64.decode(strArr[1], 0);
                            wh.p.f(bArrDecode, "data");
                            String string = new JSONObject(new String(bArrDecode, fi.c.b)).getString("user_id");
                            wh.p.f(string, "jsonObject.getString(\"user_id\")");
                            return string;
                        }
                        throw new FacebookException("Failed to retrieve user_id from signed_request");
                    } catch (UnsupportedEncodingException | JSONException unused) {
                    }
                }
            }
            throw new FacebookException("Authorization response does not contain the signed_request");
        }
    }

    public LoginMethodHandler(LoginClient loginClient) {
        wh.p.g(loginClient, "loginClient");
        m(loginClient);
    }

    public void b() {
    }

    public abstract String f();

    public boolean i() {
        return false;
    }

    public boolean j(int i, int i2, Intent intent) {
        return false;
    }

    public void l(JSONObject jSONObject) throws JSONException {
        wh.p.g(jSONObject, "param");
    }

    public boolean n() {
        return false;
    }

    public abstract int o(LoginClient.Request request);

    public void a(String str, Object obj) {
        if (this.a == null) {
            this.a = new HashMap();
        }
        Map<String, String> map = this.a;
        if (map == null) {
            return;
        }
        map.put(str, obj == null ? null : obj.toString());
    }

    public String c(String str) {
        wh.p.g(str, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", str);
            jSONObject.put("3_method", f());
            l(jSONObject);
        } catch (JSONException e) {
            Log.w("LoginMethodHandler", wh.p.p("Error creating client state json: ", e.getMessage()));
        }
        String string = jSONObject.toString();
        wh.p.f(string, "param.toString()");
        return string;
    }

    public final LoginClient d() {
        LoginClient loginClient = this.b;
        if (loginClient != null) {
            return loginClient;
        }
        wh.p.y("loginClient");
        throw null;
    }

    public final Map<String, String> e() {
        return this.a;
    }

    public String g() {
        return "fb" + t.m() + "://authorize/";
    }

    public Bundle k(LoginClient.Request request, Bundle bundle) throws FacebookException {
        GraphRequest graphRequestA;
        wh.p.g(request, "request");
        wh.p.g(bundle, "values");
        String string = bundle.getString("code");
        if (j0.X(string)) {
            throw new FacebookException("No code param found from the request");
        }
        if (string == null) {
            graphRequestA = null;
        } else {
            s sVar = s.a;
            String strG = g();
            String strF = request.f();
            if (strF == null) {
                strF = "";
            }
            graphRequestA = s.a(string, strG, strF);
        }
        if (graphRequestA == null) {
            throw new FacebookException("Failed to create code exchange request");
        }
        z zVarK = graphRequestA.k();
        FacebookRequestError facebookRequestErrorB = zVarK.b();
        if (facebookRequestErrorB != null) {
            throw new FacebookServiceException(facebookRequestErrorB, facebookRequestErrorB.c());
        }
        try {
            JSONObject jSONObjectC = zVarK.c();
            String string2 = jSONObjectC != null ? jSONObjectC.getString("access_token") : null;
            if (jSONObjectC == null || j0.X(string2)) {
                throw new FacebookException("No access token found from result");
            }
            bundle.putString("access_token", string2);
            if (jSONObjectC.has("id_token")) {
                bundle.putString("id_token", jSONObjectC.getString("id_token"));
            }
            return bundle;
        } catch (JSONException e) {
            throw new FacebookException(wh.p.p("Fail to process code exchange response: ", e.getMessage()));
        }
    }

    public final void m(LoginClient loginClient) {
        wh.p.g(loginClient, "<set-?>");
        this.b = loginClient;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        wh.p.g(parcel, "dest");
        j0 j0Var = j0.a;
        j0.C0(parcel, this.a);
    }

    public LoginMethodHandler(Parcel parcel) {
        wh.p.g(parcel, "source");
        Map mapO0 = j0.o0(parcel);
        this.a = mapO0 == null ? null : kotlin.collections.a.z(mapO0);
    }

    public void h(String str) {
        String strA;
        LoginClient.Request requestN = d().n();
        if (requestN == null) {
            strA = null;
        } else {
            strA = requestN.a();
        }
        if (strA == null) {
            strA = t.m();
        }
        x xVar = new x(d().getActivity(), strA);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", strA);
        xVar.h("fb_dialogs_web_login_dialog_complete", null, bundle);
    }
}
