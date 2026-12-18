package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.internal.FacebookDialogFragment;
import com.facebook.internal.j0;
import com.facebook.internal.o0;

/* JADX INFO: compiled from: WebViewLoginMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class WebViewLoginMethodHandler extends WebLoginMethodHandler {
    public o0 f;
    public String g;
    public final String h;
    public final AccessTokenSource i;
    public static final c j = new c(null);
    public static final Parcelable.Creator<WebViewLoginMethodHandler> CREATOR = new b();

    /* JADX INFO: compiled from: WebViewLoginMethodHandler.kt */
    public final class a extends o0.a {
        public String h;
        public LoginBehavior i;
        public LoginTargetApp j;
        public boolean k;
        public boolean l;
        public String m;
        public String n;
        public final /* synthetic */ WebViewLoginMethodHandler o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WebViewLoginMethodHandler webViewLoginMethodHandler, Context context, String str, Bundle bundle) {
            super(context, str, "oauth", bundle);
            wh.p.g(webViewLoginMethodHandler, "this$0");
            wh.p.g(context, "context");
            wh.p.g(str, "applicationId");
            wh.p.g(bundle, "parameters");
            this.o = webViewLoginMethodHandler;
            this.h = "fbconnect://success";
            this.i = LoginBehavior.NATIVE_WITH_FALLBACK;
            this.j = LoginTargetApp.FACEBOOK;
        }

        public final String h() {
            String str = this.n;
            if (str != null) {
                return str;
            }
            wh.p.y("authType");
            throw null;
        }

        public final String i() {
            String str = this.m;
            if (str != null) {
                return str;
            }
            wh.p.y("e2e");
            throw null;
        }

        public final a j(String str) {
            wh.p.g(str, "authType");
            k(str);
            return this;
        }

        public final void k(String str) {
            wh.p.g(str, "<set-?>");
            this.n = str;
        }

        public final a l(String str) {
            wh.p.g(str, "e2e");
            m(str);
            return this;
        }

        public final void m(String str) {
            wh.p.g(str, "<set-?>");
            this.m = str;
        }

        public final a n(boolean z) {
            this.k = z;
            return this;
        }

        public final a o(boolean z) {
            this.h = z ? "fbconnect://chrome_os_success" : "fbconnect://success";
            return this;
        }

        public final a p(LoginBehavior loginBehavior) {
            wh.p.g(loginBehavior, "loginBehavior");
            this.i = loginBehavior;
            return this;
        }

        public final a q(LoginTargetApp loginTargetApp) {
            wh.p.g(loginTargetApp, "targetApp");
            this.j = loginTargetApp;
            return this;
        }

        public final a r(boolean z) {
            this.l = z;
            return this;
        }

        public o0 a() {
            String str;
            Bundle bundleE = e();
            if (bundleE != null) {
                bundleE.putString("redirect_uri", this.h);
                bundleE.putString("client_id", c());
                bundleE.putString("e2e", i());
                if (this.j == LoginTargetApp.INSTAGRAM) {
                    str = "token,signed_request,graph_domain,granted_scopes";
                } else {
                    str = "token,signed_request,graph_domain";
                }
                bundleE.putString("response_type", str);
                bundleE.putString("return_scopes", "true");
                bundleE.putString("auth_type", h());
                bundleE.putString("login_behavior", this.i.name());
                if (this.k) {
                    bundleE.putString("fx_app", this.j.toString());
                }
                if (this.l) {
                    bundleE.putString("skip_dedupe", "true");
                }
                o0.b bVar = o0.m;
                Context context = getContext();
                if (context != null) {
                    return bVar.d(context, "oauth", bundleE, f(), this.j, d());
                }
                throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.os.Bundle");
        }
    }

    /* JADX INFO: compiled from: WebViewLoginMethodHandler.kt */
    public static final class b implements Parcelable.Creator<WebViewLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public WebViewLoginMethodHandler createFromParcel(Parcel parcel) {
            wh.p.g(parcel, "source");
            return new WebViewLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public WebViewLoginMethodHandler[] newArray(int i) {
            return new WebViewLoginMethodHandler[i];
        }
    }

    /* JADX INFO: compiled from: WebViewLoginMethodHandler.kt */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: WebViewLoginMethodHandler.kt */
    public static final class d implements o0.e {
        public final /* synthetic */ LoginClient.Request b;

        public d(LoginClient.Request request) {
            this.b = request;
        }

        public void a(Bundle bundle, FacebookException facebookException) {
            WebViewLoginMethodHandler.this.w(this.b, bundle, facebookException);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        wh.p.g(loginClient, "loginClient");
        this.h = "web_view";
        this.i = AccessTokenSource.WEB_VIEW;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean i() {
        return true;
    }

    public void b() {
        o0 o0Var = this.f;
        if (o0Var != null) {
            if (o0Var != null) {
                o0Var.cancel();
            }
            this.f = null;
        }
    }

    public String f() {
        return this.h;
    }

    public int o(LoginClient.Request request) {
        wh.p.g(request, "request");
        Bundle bundleQ = q(request);
        d dVar = new d(request);
        String strA = LoginClient.m.a();
        this.g = strA;
        a("e2e", strA);
        FragmentActivity activity = d().getActivity();
        if (activity == null) {
            return 0;
        }
        boolean zR = j0.R(activity);
        a aVar = new a(this, activity, request.a(), bundleQ);
        String str = this.g;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        this.f = aVar.l(str).o(zR).j(request.c()).p(request.j()).q(request.k()).n(request.q()).r(request.A()).g(dVar).a();
        FacebookDialogFragment facebookDialogFragment = new FacebookDialogFragment();
        facebookDialogFragment.setRetainInstance(true);
        facebookDialogFragment.j(this.f);
        facebookDialogFragment.show(activity.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    public AccessTokenSource s() {
        return this.i;
    }

    public final void w(LoginClient.Request request, Bundle bundle, FacebookException facebookException) {
        wh.p.g(request, "request");
        super.u(request, bundle, facebookException);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        wh.p.g(parcel, "dest");
        super.writeToParcel(parcel, i);
        parcel.writeString(this.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewLoginMethodHandler(Parcel parcel) {
        super(parcel);
        wh.p.g(parcel, "source");
        this.h = "web_view";
        this.i = AccessTokenSource.WEB_VIEW;
        this.g = parcel.readString();
    }
}
