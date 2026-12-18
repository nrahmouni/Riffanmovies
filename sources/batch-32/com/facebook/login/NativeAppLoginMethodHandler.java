package com.facebook.login;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import androidx.activity.result.ActivityResultLauncher;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.internal.g0;
import com.facebook.internal.j0;
import java.util.List;
import jh.b0;
import o1.t;

/* JADX INFO: compiled from: NativeAppLoginMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@VisibleForTesting(otherwise = 3)
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {
    public final AccessTokenSource d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        wh.p.g(loginClient, "loginClient");
        this.d = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }

    public boolean A(Intent intent, int i) {
        ActivityResultLauncher<Intent> activityResultLauncherH;
        if (intent == null || !x(intent)) {
            return false;
        }
        Fragment fragmentJ = d().j();
        ih.s sVar = null;
        LoginFragment loginFragment = fragmentJ instanceof LoginFragment ? (LoginFragment) fragmentJ : null;
        if (loginFragment != null && (activityResultLauncherH = loginFragment.h()) != null) {
            activityResultLauncherH.launch(intent);
            sVar = ih.s.a;
        }
        return sVar != null;
    }

    public String r(Bundle bundle) {
        String string = bundle == null ? null : bundle.getString("error");
        if (string != null) {
            return string;
        }
        if (bundle == null) {
            return null;
        }
        return bundle.getString("error_type");
    }

    public String s(Bundle bundle) {
        String string = bundle == null ? null : bundle.getString("error_message");
        if (string != null) {
            return string;
        }
        if (bundle == null) {
            return null;
        }
        return bundle.getString("error_description");
    }

    public void v(LoginClient.Request request, String str, String str2, String str3) {
        if (str != null && wh.p.b(str, "logged_out")) {
            CustomTabLoginMethodHandler.l = true;
            q(null);
        } else if (b0.L(g0.d(), str)) {
            q(null);
        } else if (b0.L(g0.e(), str)) {
            q(LoginClient.Result.i.a(request, null));
        } else {
            q(LoginClient.Result.i.c(request, str, str2, str3));
        }
    }

    public static final void z(NativeAppLoginMethodHandler nativeAppLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        wh.p.g(nativeAppLoginMethodHandler, "this$0");
        wh.p.g(request, "$request");
        wh.p.g(bundle, "$extras");
        try {
            nativeAppLoginMethodHandler.w(request, nativeAppLoginMethodHandler.k(request, bundle));
        } catch (FacebookServiceException e) {
            FacebookRequestError requestError = e.getRequestError();
            nativeAppLoginMethodHandler.v(request, requestError.d(), requestError.c(), String.valueOf(requestError.b()));
        } catch (FacebookException e2) {
            nativeAppLoginMethodHandler.v(request, null, e2.getMessage(), null);
        }
    }

    public final void q(LoginClient.Result result) {
        if (result != null) {
            d().g(result);
        } else {
            d().z();
        }
    }

    public AccessTokenSource t() {
        return this.d;
    }

    public void u(LoginClient.Request request, Intent intent) {
        Object obj;
        wh.p.g(intent, "data");
        Bundle extras = intent.getExtras();
        String strR = r(extras);
        String string = null;
        if (extras != null && (obj = extras.get("error_code")) != null) {
            string = obj.toString();
        }
        if (wh.p.b(g0.c(), string)) {
            q(LoginClient.Result.i.c(request, strR, s(extras), string));
        } else {
            q(LoginClient.Result.i.a(request, strR));
        }
    }

    public void w(LoginClient.Request request, Bundle bundle) {
        wh.p.g(request, "request");
        wh.p.g(bundle, "extras");
        try {
            LoginMethodHandler.a aVar = LoginMethodHandler.c;
            q(LoginClient.Result.i.b(request, aVar.b(request.n(), bundle, t(), request.a()), aVar.d(bundle, request.m())));
        } catch (FacebookException e) {
            q(LoginClient.Result.b.d(LoginClient.Result.i, request, null, e.getMessage(), null, 8, null));
        }
    }

    public final void y(LoginClient.Request request, Bundle bundle) {
        if (bundle.containsKey("code")) {
            j0 j0Var = j0.a;
            if (!j0.X(bundle.getString("code"))) {
                t.t().execute(new q(this, request, bundle));
                return;
            }
        }
        w(request, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(Parcel parcel) {
        super(parcel);
        wh.p.g(parcel, "source");
        this.d = AccessTokenSource.FACEBOOK_APPLICATION_WEB;
    }

    public boolean j(int i, int i2, Intent intent) {
        String string;
        LoginClient.Request requestN = d().n();
        if (intent == null) {
            q(LoginClient.Result.i.a(requestN, "Operation canceled"));
        } else if (i2 == 0) {
            u(requestN, intent);
        } else if (i2 != -1) {
            q(LoginClient.Result.b.d(LoginClient.Result.i, requestN, "Unexpected resultCode from authorization.", null, null, 8, null));
        } else {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                q(LoginClient.Result.b.d(LoginClient.Result.i, requestN, "Unexpected null from returned authorization data.", null, null, 8, null));
                return true;
            }
            String strR = r(extras);
            Object obj = extras.get("error_code");
            if (obj == null) {
                string = null;
            } else {
                string = obj.toString();
            }
            String strS = s(extras);
            String string2 = extras.getString("e2e");
            if (!j0.X(string2)) {
                h(string2);
            }
            if (strR == null && string == null && strS == null && requestN != null) {
                y(requestN, extras);
            } else {
                v(requestN, strR, strS, string);
            }
        }
        return true;
    }

    public final boolean x(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = t.l().getPackageManager().queryIntentActivities(intent, 65536);
        wh.p.f(listQueryIntentActivities, "FacebookSdk.getApplicationContext()\n            .packageManager\n            .queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
        return !listQueryIntentActivities.isEmpty();
    }
}
