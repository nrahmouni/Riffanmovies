package com.facebook.login;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessTokenSource;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.j0;
import com.facebook.internal.v;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.utils.Logger;
import fi.y;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CustomTabLoginMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {
    public static boolean l;
    public String f;
    public String g;
    public String h;
    public final String i;
    public final AccessTokenSource j;
    public static final b k = new b(null);
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: CustomTabLoginMethodHandler.kt */
    public static final class a implements Parcelable.Creator<CustomTabLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public CustomTabLoginMethodHandler createFromParcel(Parcel parcel) {
            wh.p.g(parcel, "source");
            return new CustomTabLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public CustomTabLoginMethodHandler[] newArray(int i) {
            return new CustomTabLoginMethodHandler[i];
        }
    }

    /* JADX INFO: compiled from: CustomTabLoginMethodHandler.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        wh.p.g(loginClient, "loginClient");
        this.i = "custom_tab";
        this.j = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.g = j0.s(20);
        l = false;
        com.facebook.internal.e eVar = com.facebook.internal.e.a;
        this.h = com.facebook.internal.e.c(y());
    }

    public static void safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(Fragment p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroidx/fragment/app/Fragment;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.facebook");
        p0.startActivityForResult(p1, p2);
    }

    public final boolean B(Bundle bundle) {
        try {
            String string = bundle.getString("state");
            if (string == null) {
                return false;
            }
            return wh.p.b(new JSONObject(string).getString("7_challenge"), this.g);
        } catch (JSONException unused) {
            return false;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean j(int i, int i2, Intent intent) {
        if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.NO_ACTIVITY_EXCEPTION, false)) {
            return super.j(i, i2, intent);
        }
        if (i != 1) {
            return super.j(i, i2, intent);
        }
        LoginClient.Request requestN = d().n();
        if (requestN == null) {
            return false;
        }
        if (i2 == -1) {
            z(intent != null ? intent.getStringExtra(CustomTabMainActivity.EXTRA_URL) : null, requestN);
            return true;
        }
        super.u(requestN, null, new FacebookOperationCanceledException());
        return false;
    }

    public String r() {
        return "chrome_custom_tab";
    }

    public static final void A(CustomTabLoginMethodHandler customTabLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        wh.p.g(customTabLoginMethodHandler, "this$0");
        wh.p.g(request, "$request");
        wh.p.g(bundle, "$values");
        try {
            customTabLoginMethodHandler.u(request, customTabLoginMethodHandler.k(request, bundle), null);
        } catch (FacebookException e) {
            customTabLoginMethodHandler.u(request, null, e);
        }
    }

    public String f() {
        return this.i;
    }

    public String g() {
        return this.h;
    }

    public void l(JSONObject jSONObject) throws JSONException {
        wh.p.g(jSONObject, "param");
        jSONObject.put("7_challenge", this.g);
    }

    public int o(LoginClient.Request request) {
        wh.p.g(request, "request");
        LoginClient loginClientD = d();
        if (g().length() == 0) {
            return 0;
        }
        Bundle bundleP = p(q(request), request);
        if (l) {
            bundleP.putString("cct_over_app_switch", "1");
        }
        if (t.q) {
            if (request.r()) {
                CustomTabPrefetchHelper.b.c(v.c.a("oauth", bundleP));
            } else {
                CustomTabPrefetchHelper.b.c(com.facebook.internal.d.b.a("oauth", bundleP));
            }
        }
        FragmentActivity activity = loginClientD.getActivity();
        if (activity == null) {
            return 0;
        }
        Intent intent = new Intent(activity, (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.EXTRA_ACTION, "oauth");
        intent.putExtra(CustomTabMainActivity.EXTRA_PARAMS, bundleP);
        intent.putExtra(CustomTabMainActivity.EXTRA_CHROME_PACKAGE, x());
        intent.putExtra(CustomTabMainActivity.EXTRA_TARGET_APP, request.k().toString());
        Fragment fragmentJ = loginClientD.j();
        if (fragmentJ != null) {
            safedk_Fragment_startActivityForResult_6fd6bf7695baae8f1a141a4d4340bbe1(fragmentJ, intent, 1);
        }
        return 1;
    }

    public AccessTokenSource s() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        wh.p.g(parcel, "dest");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.g);
    }

    public final String x() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        String strA = com.facebook.internal.e.a();
        this.f = strA;
        return strA;
    }

    public final void z(String str, LoginClient.Request request) {
        int i;
        if (str != null) {
            if (y.O(str, "fbconnect://cct.", false, 2, null) || y.O(str, super.g(), false, 2, null)) {
                Uri uri = Uri.parse(str);
                j0 j0Var = j0.a;
                Bundle bundleJ0 = j0.j0(uri.getQuery());
                bundleJ0.putAll(j0.j0(uri.getFragment()));
                if (!B(bundleJ0)) {
                    super.u(request, null, new FacebookException("Invalid state parameter"));
                    return;
                }
                String string = bundleJ0.getString("error");
                if (string == null) {
                    string = bundleJ0.getString("error_type");
                }
                String string2 = bundleJ0.getString("error_msg");
                if (string2 == null) {
                    string2 = bundleJ0.getString("error_message");
                }
                if (string2 == null) {
                    string2 = bundleJ0.getString("error_description");
                }
                String string3 = bundleJ0.getString("error_code");
                if (string3 == null) {
                    i = -1;
                } else {
                    try {
                        i = Integer.parseInt(string3);
                    } catch (NumberFormatException unused) {
                        i = -1;
                    }
                }
                if (j0.X(string) && j0.X(string2) && i == -1) {
                    if (bundleJ0.containsKey("access_token")) {
                        super.u(request, bundleJ0, null);
                        return;
                    } else {
                        t.t().execute(new com.facebook.login.a(this, request, bundleJ0));
                        return;
                    }
                }
                if (string != null && (wh.p.b(string, "access_denied") || wh.p.b(string, "OAuthAccessDeniedException"))) {
                    super.u(request, null, new FacebookOperationCanceledException());
                } else if (i == 4201) {
                    super.u(request, null, new FacebookOperationCanceledException());
                } else {
                    super.u(request, null, new FacebookServiceException(new FacebookRequestError(i, string, string2), string2));
                }
            }
        }
    }

    public final String y() {
        return super.g();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(Parcel parcel) {
        super(parcel);
        wh.p.g(parcel, "source");
        this.i = "custom_tab";
        this.j = AccessTokenSource.CHROME_CUSTOM_TAB;
        this.g = parcel.readString();
        com.facebook.internal.e eVar = com.facebook.internal.e.a;
        this.h = com.facebook.internal.e.c(y());
    }
}
