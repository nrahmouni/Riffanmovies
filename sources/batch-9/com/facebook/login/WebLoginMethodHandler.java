package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.j0;
import o1.t;

/* JADX INFO: compiled from: WebLoginMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class WebLoginMethodHandler extends LoginMethodHandler {
    public static final a e = new a(null);
    public String d;

    /* JADX INFO: compiled from: WebLoginMethodHandler.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        wh.p.g(loginClient, "loginClient");
    }

    public String r() {
        return null;
    }

    public abstract AccessTokenSource s();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(Parcel parcel) {
        super(parcel);
        wh.p.g(parcel, "source");
    }

    public Bundle p(Bundle bundle, LoginClient.Request request) {
        wh.p.g(bundle, "parameters");
        wh.p.g(request, "request");
        bundle.putString("redirect_uri", g());
        if (request.r()) {
            bundle.putString("app_id", request.a());
        } else {
            bundle.putString("client_id", request.a());
        }
        bundle.putString("e2e", LoginClient.m.a());
        if (request.r()) {
            bundle.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.n().contains("openid")) {
                bundle.putString("nonce", request.m());
            }
            bundle.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        bundle.putString("code_challenge", request.d());
        CodeChallengeMethod codeChallengeMethodE = request.e();
        bundle.putString("code_challenge_method", codeChallengeMethodE == null ? null : codeChallengeMethodE.name());
        bundle.putString("return_scopes", "true");
        bundle.putString("auth_type", request.c());
        bundle.putString("login_behavior", request.j().name());
        bundle.putString("sdk", wh.p.p("android-", t.B()));
        if (r() != null) {
            bundle.putString("sso", r());
        }
        bundle.putString("cct_prefetching", t.q ? "1" : "0");
        if (request.q()) {
            bundle.putString("fx_app", request.k().toString());
        }
        if (request.A()) {
            bundle.putString("skip_dedupe", "true");
        }
        if (request.l() != null) {
            bundle.putString("messenger_page_id", request.l());
            bundle.putString("reset_messenger_state", request.o() ? "1" : "0");
        }
        return bundle;
    }

    public Bundle q(LoginClient.Request request) {
        wh.p.g(request, "request");
        Bundle bundle = new Bundle();
        j0 j0Var = j0.a;
        if (!j0.Y(request.n())) {
            String strJoin = TextUtils.join(",", request.n());
            bundle.putString("scope", strJoin);
            a("scope", strJoin);
        }
        DefaultAudience defaultAudienceG = request.g();
        if (defaultAudienceG == null) {
            defaultAudienceG = DefaultAudience.NONE;
        }
        bundle.putString("default_audience", defaultAudienceG.getNativeProtocolAudience());
        bundle.putString("state", c(request.b()));
        AccessToken accessTokenE = AccessToken.l.e();
        String strL = accessTokenE == null ? null : accessTokenE.l();
        if (strL == null || !wh.p.b(strL, t())) {
            FragmentActivity activity = d().getActivity();
            if (activity != null) {
                j0.i(activity);
            }
            a("access_token", "0");
        } else {
            bundle.putString("access_token", strL);
            a("access_token", "1");
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        bundle.putString("ies", t.p() ? "1" : "0");
        return bundle;
    }

    @VisibleForTesting(otherwise = 4)
    public void u(LoginClient.Request request, Bundle bundle, FacebookException facebookException) {
        String strValueOf;
        LoginClient.Result resultC;
        wh.p.g(request, "request");
        LoginClient loginClientD = d();
        this.d = null;
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.d = bundle.getString("e2e");
            }
            try {
                LoginMethodHandler.a aVar = LoginMethodHandler.c;
                AccessToken accessTokenB = aVar.b(request.n(), bundle, s(), request.a());
                resultC = LoginClient.Result.i.b(loginClientD.n(), accessTokenB, aVar.d(bundle, request.m()));
                if (loginClientD.getActivity() != null) {
                    try {
                        CookieSyncManager.createInstance(loginClientD.getActivity()).sync();
                    } catch (Exception unused) {
                    }
                    if (accessTokenB != null) {
                        v(accessTokenB.l());
                    }
                }
            } catch (FacebookException e2) {
                resultC = LoginClient.Result.b.d(LoginClient.Result.i, loginClientD.n(), null, e2.getMessage(), null, 8, null);
            }
        } else if (facebookException instanceof FacebookOperationCanceledException) {
            resultC = LoginClient.Result.i.a(loginClientD.n(), "User canceled log in.");
        } else {
            this.d = null;
            String message = facebookException == null ? null : facebookException.getMessage();
            if (facebookException instanceof FacebookServiceException) {
                FacebookRequestError requestError = ((FacebookServiceException) facebookException).getRequestError();
                strValueOf = String.valueOf(requestError.b());
                message = requestError.toString();
            } else {
                strValueOf = null;
            }
            resultC = LoginClient.Result.i.c(loginClientD.n(), null, message, strValueOf);
        }
        j0 j0Var = j0.a;
        if (!j0.X(this.d)) {
            h(this.d);
        }
        loginClientD.g(resultC);
    }

    public final String t() {
        Context activity = d().getActivity();
        if (activity == null) {
            activity = t.l();
        }
        return activity.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", "");
    }

    public final void v(String str) {
        Context activity = d().getActivity();
        if (activity == null) {
            activity = t.l();
        }
        activity.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str).apply();
    }
}
