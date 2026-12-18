package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.browser.customtabs.CustomTabsClient;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookActivity;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.k0;
import fi.y;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import jh.b0;
import jh.p0;
import o1.t;

/* JADX INFO: compiled from: LoginManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public class LoginManager {
    public static final a j;
    public static final Set<String> k;
    public static final String l;
    public final SharedPreferences c;
    public String e;
    public boolean f;
    public boolean h;
    public boolean i;
    public LoginBehavior a = LoginBehavior.NATIVE_WITH_FALLBACK;
    public DefaultAudience b = DefaultAudience.FRIENDS;
    public String d = "rerequest";
    public LoginTargetApp g = LoginTargetApp.FACEBOOK;

    /* JADX INFO: compiled from: LoginManager.kt */
    public final class FacebookLoginActivityResultContract extends ActivityResultContract<Collection<? extends String>, o1.h.a> {
        public o1.h a;
        public String b;
        public final /* synthetic */ LoginManager c;

        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Intent createIntent(Context context, Collection<String> collection) {
            wh.p.g(context, "context");
            wh.p.g(collection, "permissions");
            LoginClient.Request requestE = this.c.e(new k(collection, null, 2, null));
            String str = this.b;
            if (str != null) {
                requestE.t(str);
            }
            this.c.i(context, requestE);
            Intent intentG = this.c.g(requestE);
            if (this.c.l(intentG)) {
                return intentG;
            }
            FacebookException facebookException = new FacebookException("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
            this.c.h(context, LoginClient.Result.Code.ERROR, null, facebookException, false, requestE);
            throw facebookException;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public o1.h.a parseResult(int i, Intent intent) {
            LoginManager.k(this.c, i, intent, null, 4, null);
            int requestCode = CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
            o1.h hVar = this.a;
            if (hVar != null) {
                hVar.onActivityResult(requestCode, i, intent);
            }
            return new o1.h.a(requestCode, i, intent);
        }
    }

    /* JADX INFO: compiled from: LoginManager.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public final boolean d(String str) {
            if (str != null) {
                return y.O(str, "publish", false, 2, null) || y.O(str, "manage", false, 2, null) || LoginManager.k.contains(str);
            }
            return false;
        }

        @VisibleForTesting(otherwise = 2)
        public final p b(LoginClient.Request request, AccessToken accessToken, AuthenticationToken authenticationToken) {
            wh.p.g(request, "request");
            wh.p.g(accessToken, "newToken");
            Set setN = request.n();
            Set setE0 = b0.E0(b0.T(accessToken.j()));
            if (request.s()) {
                setE0.retainAll(setN);
            }
            Set setE1 = b0.E0(b0.T(setN));
            setE1.removeAll(setE0);
            return new p(accessToken, authenticationToken, setE0, setE1);
        }

        public final Set<String> c() {
            return p0.f(new String[]{"ads_management", "create_event", "rsvp_event"});
        }
    }

    /* JADX INFO: compiled from: LoginManager.kt */
    public static final class b {
        public static final b a = new b();
        public static o b;

        public final synchronized o a(Context context) {
            if (context == null) {
                context = t.l();
            }
            if (context == null) {
                return null;
            }
            if (b == null) {
                b = new o(context, t.m());
            }
            return b;
        }
    }

    static {
        a aVar = new a(null);
        j = aVar;
        k = aVar.c();
        String string = LoginManager.class.toString();
        wh.p.f(string, "LoginManager::class.java.toString()");
        l = string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean k(LoginManager loginManager, int i, Intent intent, o1.i iVar, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onActivityResult");
        }
        if ((i2 & 4) != 0) {
            iVar = null;
        }
        return loginManager.j(i, intent, iVar);
    }

    public LoginClient.Request e(k kVar) {
        String strA;
        wh.p.g(kVar, "loginConfig");
        CodeChallengeMethod codeChallengeMethod = CodeChallengeMethod.S256;
        try {
            s sVar = s.a;
            strA = s.b(kVar.a(), codeChallengeMethod);
        } catch (FacebookException unused) {
            codeChallengeMethod = CodeChallengeMethod.PLAIN;
            strA = kVar.a();
        }
        LoginBehavior loginBehavior = this.a;
        Set setF0 = b0.F0(kVar.c());
        DefaultAudience defaultAudience = this.b;
        String str = this.d;
        String strM = t.m();
        String string = UUID.randomUUID().toString();
        wh.p.f(string, "randomUUID().toString()");
        LoginTargetApp loginTargetApp = this.g;
        String strB = kVar.b();
        String strA2 = kVar.a();
        LoginClient.Request request = new LoginClient.Request(loginBehavior, setF0, defaultAudience, str, strM, string, loginTargetApp, strB, strA2, strA, codeChallengeMethod);
        request.x(AccessToken.l.g());
        request.v(this.e);
        request.y(this.f);
        request.u(this.h);
        request.z(this.i);
        return request;
    }

    public final void f(AccessToken accessToken, AuthenticationToken authenticationToken, LoginClient.Request request, FacebookException facebookException, boolean z, o1.i<p> iVar) {
        if (accessToken != null) {
            AccessToken.l.h(accessToken);
            Profile.h.a();
        }
        if (authenticationToken != null) {
            AuthenticationToken.f.a(authenticationToken);
        }
        if (iVar != null) {
            p pVarB = (accessToken == null || request == null) ? null : j.b(request, accessToken, authenticationToken);
            if (z || (pVarB != null && pVarB.a().isEmpty())) {
                iVar.onCancel();
                return;
            }
            if (facebookException != null) {
                iVar.a(facebookException);
            } else {
                if (accessToken == null || pVarB == null) {
                    return;
                }
                m(true);
                iVar.onSuccess(pVarB);
            }
        }
    }

    public Intent g(LoginClient.Request request) {
        wh.p.g(request, "request");
        Intent intent = new Intent();
        intent.setClass(t.l(), FacebookActivity.class);
        intent.setAction(request.j().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable("request", request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        return intent;
    }

    public final void h(Context context, LoginClient.Result.Code code, Map<String, String> map, Exception exc, boolean z, LoginClient.Request request) {
        o oVarA = b.a.a(context);
        if (oVarA == null) {
            return;
        }
        if (request == null) {
            o.k(oVarA, "fb_mobile_login_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", null, 4, null);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("try_login_activity", z ? "1" : "0");
        oVarA.f(request.b(), map2, code, map, exc, request.q() ? "foa_mobile_login_complete" : "fb_mobile_login_complete");
    }

    public final void i(Context context, LoginClient.Request request) {
        o oVarA = b.a.a(context);
        if (oVarA == null || request == null) {
            return;
        }
        oVarA.i(request, request.q() ? "foa_mobile_login_start" : "fb_mobile_login_start");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051 */
    @VisibleForTesting(otherwise = 3)
    public boolean j(int i, Intent intent, o1.i<p> iVar) {
        LoginClient.Result.Code code;
        boolean z;
        AccessToken accessToken;
        AuthenticationToken authenticationToken;
        LoginClient.Request request;
        Map<String, String> map;
        AuthenticationToken authenticationToken2;
        LoginClient.Result.Code code2 = LoginClient.Result.Code.ERROR;
        FacebookException facebookException = null;
        boolean z2 = false;
        if (intent != null) {
            intent.setExtrasClassLoader(LoginClient.Result.class.getClassLoader());
            LoginClient.Result result = (LoginClient.Result) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (result != null) {
                request = result.f;
                LoginClient.Result.Code code3 = result.a;
                if (i != -1) {
                    z2 = i == 0;
                    accessToken = null;
                    authenticationToken2 = null;
                } else if (code3 == LoginClient.Result.Code.SUCCESS) {
                    accessToken = result.b;
                    authenticationToken2 = result.c;
                } else {
                    authenticationToken2 = null;
                    facebookException = new FacebookAuthorizationException(result.d);
                    accessToken = null;
                }
                map = result.g;
                z = z2;
                authenticationToken = authenticationToken2;
                code = code3;
            } else {
                code = code2;
                accessToken = null;
                authenticationToken = null;
                request = null;
                map = null;
                z = false;
            }
        } else if (i == 0) {
            code = LoginClient.Result.Code.CANCEL;
            z = true;
            accessToken = null;
            authenticationToken = null;
            request = null;
            map = null;
        } else {
            code = code2;
            accessToken = null;
            authenticationToken = null;
            request = null;
            map = null;
            z = false;
        }
        if (facebookException == null && accessToken == null && !z) {
            facebookException = new FacebookException("Unexpected call to LoginManager.onActivityResult");
        }
        FacebookException facebookException2 = facebookException;
        LoginClient.Request request2 = request;
        h(null, code, map, facebookException2, true, request2);
        f(accessToken, authenticationToken, request2, facebookException2, z, iVar);
        return true;
    }

    public final void m(boolean z) {
        SharedPreferences.Editor editorEdit = this.c.edit();
        editorEdit.putBoolean("express_login_allowed", z);
        editorEdit.apply();
    }

    public LoginManager() {
        k0.m();
        SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.loginManager", 0);
        wh.p.f(sharedPreferences, "getApplicationContext().getSharedPreferences(PREFERENCE_LOGIN_MANAGER, Context.MODE_PRIVATE)");
        this.c = sharedPreferences;
        if (t.q && com.facebook.internal.e.a() != null) {
            CustomTabsClient.bindCustomTabsService(t.l(), "com.android.chrome", new CustomTabPrefetchHelper());
            CustomTabsClient.connectAndInitialize(t.l(), t.l().getPackageName());
        }
    }

    public final boolean l(Intent intent) {
        if (t.l().getPackageManager().resolveActivity(intent, 0) == null) {
            return false;
        }
        return true;
    }
}
