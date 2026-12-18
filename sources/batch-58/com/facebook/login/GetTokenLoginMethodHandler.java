package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.AccessTokenSource;
import com.facebook.FacebookException;
import com.facebook.internal.j0;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jh.p0;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GetTokenLoginMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {
    public i d;
    public final String e;
    public static final b f = new b(null);
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: GetTokenLoginMethodHandler.kt */
    public static final class a implements Parcelable.Creator<GetTokenLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public GetTokenLoginMethodHandler createFromParcel(Parcel parcel) {
            wh.p.g(parcel, "source");
            return new GetTokenLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public GetTokenLoginMethodHandler[] newArray(int i) {
            return new GetTokenLoginMethodHandler[i];
        }
    }

    /* JADX INFO: compiled from: GetTokenLoginMethodHandler.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: GetTokenLoginMethodHandler.kt */
    public static final class c implements j0.a {
        public final /* synthetic */ Bundle a;
        public final /* synthetic */ GetTokenLoginMethodHandler b;
        public final /* synthetic */ LoginClient.Request c;

        public c(Bundle bundle, GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request) {
            this.a = bundle;
            this.b = getTokenLoginMethodHandler;
            this.c = request;
        }

        public void a(JSONObject jSONObject) {
            try {
                this.a.putString("com.facebook.platform.extra.USER_ID", jSONObject == null ? null : jSONObject.getString("id"));
                this.b.s(this.c, this.a);
            } catch (JSONException e) {
                this.b.d().f(LoginClient.Result.b.d(LoginClient.Result.i, this.b.d().n(), "Caught exception", e.getMessage(), null, 8, null));
            }
        }

        public void b(FacebookException facebookException) {
            this.b.d().f(LoginClient.Result.b.d(LoginClient.Result.i, this.b.d().n(), "Caught exception", facebookException == null ? null : facebookException.getMessage(), null, 8, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        wh.p.g(loginClient, "loginClient");
        this.e = "get_token";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static final void t(GetTokenLoginMethodHandler getTokenLoginMethodHandler, LoginClient.Request request, Bundle bundle) {
        wh.p.g(getTokenLoginMethodHandler, "this$0");
        wh.p.g(request, "$request");
        getTokenLoginMethodHandler.r(request, bundle);
    }

    public void b() {
        i iVar = this.d;
        if (iVar == null) {
            return;
        }
        iVar.m();
        iVar.q(null);
        this.d = null;
    }

    public String f() {
        return this.e;
    }

    public int o(LoginClient.Request request) {
        wh.p.g(request, "request");
        Context activity = d().getActivity();
        if (activity == null) {
            activity = t.l();
        }
        i iVar = new i(activity, request);
        this.d = iVar;
        if (wh.p.b(Boolean.valueOf(iVar.r()), Boolean.FALSE)) {
            return 0;
        }
        d().q();
        j jVar = new j(this, request);
        i iVar2 = this.d;
        if (iVar2 == null) {
            return 1;
        }
        iVar2.q(jVar);
        return 1;
    }

    public final void q(LoginClient.Request request, Bundle bundle) {
        wh.p.g(request, "request");
        wh.p.g(bundle, "result");
        String string = bundle.getString("com.facebook.platform.extra.USER_ID");
        if (!(string == null || string.length() == 0)) {
            s(request, bundle);
            return;
        }
        d().q();
        String string2 = bundle.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (string2 == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        j0 j0Var = j0.a;
        j0.D(string2, new c(bundle, this, request));
    }

    public final void r(LoginClient.Request request, Bundle bundle) {
        wh.p.g(request, "request");
        i iVar = this.d;
        if (iVar != null) {
            iVar.q(null);
        }
        this.d = null;
        d().r();
        if (bundle != null) {
            List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = jh.s.h();
            }
            Set<String> setN = request.n();
            if (setN == null) {
                setN = p0.b();
            }
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (setN.contains("openid")) {
                if (string == null || string.length() == 0) {
                    d().z();
                    return;
                }
            }
            if (stringArrayList.containsAll(setN)) {
                q(request, bundle);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : setN) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                a("new_permissions", TextUtils.join(",", hashSet));
            }
            request.w(hashSet);
        }
        d().z();
    }

    public final void s(LoginClient.Request request, Bundle bundle) {
        LoginClient.Result resultD;
        wh.p.g(request, "request");
        wh.p.g(bundle, "result");
        try {
            LoginMethodHandler.a aVar = LoginMethodHandler.c;
            resultD = LoginClient.Result.i.b(request, aVar.a(bundle, AccessTokenSource.FACEBOOK_APPLICATION_SERVICE, request.a()), aVar.c(bundle, request.m()));
        } catch (FacebookException e) {
            resultD = LoginClient.Result.b.d(LoginClient.Result.i, d().n(), null, e.getMessage(), null, 8, null);
        }
        d().g(resultD);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetTokenLoginMethodHandler(Parcel parcel) {
        super(parcel);
        wh.p.g(parcel, "source");
        this.e = "get_token";
    }
}
