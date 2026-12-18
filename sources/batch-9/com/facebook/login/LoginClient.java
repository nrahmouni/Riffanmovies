package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookException;
import com.facebook.common.R;
import com.facebook.internal.CallbackManagerImpl;
import com.facebook.internal.j0;
import com.facebook.internal.k0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import o1.t;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LoginClient.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class LoginClient implements Parcelable {
    public LoginMethodHandler[] a;
    public int b;
    public Fragment c;
    public d d;
    public a e;
    public boolean f;
    public Request g;
    public Map<String, String> h;
    public Map<String, String> i;
    public o j;
    public int k;
    public int l;
    public static final c m = new c(null);
    public static final Parcelable.Creator<LoginClient> CREATOR = new b();

    /* JADX INFO: compiled from: LoginClient.kt */
    public static final class Request implements Parcelable {
        public final LoginBehavior a;
        public Set<String> b;
        public final DefaultAudience c;
        public final String d;
        public String e;
        public boolean f;
        public String g;
        public String h;
        public String i;
        public String j;
        public boolean k;
        public final LoginTargetApp l;
        public boolean m;
        public boolean n;
        public final String o;
        public final String p;
        public final String q;
        public final CodeChallengeMethod r;
        public static final b s = new b(null);
        public static final Parcelable.Creator<Request> CREATOR = new a();

        /* JADX INFO: compiled from: LoginClient.kt */
        public static final class a implements Parcelable.Creator<Request> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public Request createFromParcel(Parcel parcel) {
                wh.p.g(parcel, "source");
                return new Request(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public Request[] newArray(int i) {
                return new Request[i];
            }
        }

        /* JADX INFO: compiled from: LoginClient.kt */
        public static final class b {
            public b() {
            }

            public /* synthetic */ b(wh.i iVar) {
                this();
            }
        }

        public /* synthetic */ Request(Parcel parcel, wh.i iVar) {
            this(parcel);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0046 */
        public Request(LoginBehavior loginBehavior, Set<String> set, DefaultAudience defaultAudience, String str, String str2, String str3, LoginTargetApp loginTargetApp, String str4, String str5, String str6, CodeChallengeMethod codeChallengeMethod) {
            wh.p.g(loginBehavior, "loginBehavior");
            wh.p.g(defaultAudience, "defaultAudience");
            wh.p.g(str, "authType");
            wh.p.g(str2, "applicationId");
            wh.p.g(str3, "authId");
            this.a = loginBehavior;
            this.b = set == null ? new HashSet<>() : set;
            this.c = defaultAudience;
            this.h = str;
            this.d = str2;
            this.e = str3;
            this.l = loginTargetApp == null ? LoginTargetApp.FACEBOOK : loginTargetApp;
            if (str4 == null) {
                String string = UUID.randomUUID().toString();
                wh.p.f(string, "randomUUID().toString()");
                this.o = string;
            } else {
                if (str4.length() == 0) {
                    String string2 = UUID.randomUUID().toString();
                    wh.p.f(string2, "randomUUID().toString()");
                    this.o = string2;
                } else {
                    this.o = str4;
                }
            }
            this.p = str5;
            this.q = str6;
            this.r = codeChallengeMethod;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final boolean A() {
            return this.n;
        }

        public final String a() {
            return this.d;
        }

        public final String b() {
            return this.e;
        }

        public final String c() {
            return this.h;
        }

        public final String d() {
            return this.q;
        }

        public final CodeChallengeMethod e() {
            return this.r;
        }

        public final String f() {
            return this.p;
        }

        public final DefaultAudience g() {
            return this.c;
        }

        public final String h() {
            return this.i;
        }

        public final String i() {
            return this.g;
        }

        public final LoginBehavior j() {
            return this.a;
        }

        public final LoginTargetApp k() {
            return this.l;
        }

        public final String l() {
            return this.j;
        }

        public final String m() {
            return this.o;
        }

        public final Set<String> n() {
            return this.b;
        }

        public final boolean o() {
            return this.k;
        }

        public final boolean p() {
            Iterator<String> it = this.b.iterator();
            while (it.hasNext()) {
                if (LoginManager.j.d(it.next())) {
                    return true;
                }
            }
            return false;
        }

        public final boolean q() {
            return this.m;
        }

        public final boolean r() {
            return this.l == LoginTargetApp.INSTAGRAM;
        }

        public final boolean s() {
            return this.f;
        }

        public final void t(String str) {
            wh.p.g(str, "<set-?>");
            this.e = str;
        }

        public final void u(boolean z) {
            this.m = z;
        }

        public final void v(String str) {
            this.j = str;
        }

        public final void w(Set<String> set) {
            wh.p.g(set, "<set-?>");
            this.b = set;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            wh.p.g(parcel, "dest");
            parcel.writeString(this.a.name());
            parcel.writeStringList(new ArrayList(this.b));
            parcel.writeString(this.c.name());
            parcel.writeString(this.d);
            parcel.writeString(this.e);
            parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
            parcel.writeString(this.g);
            parcel.writeString(this.h);
            parcel.writeString(this.i);
            parcel.writeString(this.j);
            parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
            parcel.writeString(this.l.name());
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
            parcel.writeString(this.o);
            parcel.writeString(this.p);
            parcel.writeString(this.q);
            CodeChallengeMethod codeChallengeMethod = this.r;
            parcel.writeString(codeChallengeMethod == null ? null : codeChallengeMethod.name());
        }

        public final void x(boolean z) {
            this.f = z;
        }

        public final void y(boolean z) {
            this.k = z;
        }

        public final void z(boolean z) {
            this.n = z;
        }

        public Request(Parcel parcel) {
            DefaultAudience defaultAudienceValueOf;
            LoginTargetApp loginTargetAppValueOf;
            k0 k0Var = k0.a;
            this.a = LoginBehavior.valueOf(k0.l(parcel.readString(), "loginBehavior"));
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.b = new HashSet(arrayList);
            String string = parcel.readString();
            if (string != null) {
                defaultAudienceValueOf = DefaultAudience.valueOf(string);
            } else {
                defaultAudienceValueOf = DefaultAudience.NONE;
            }
            this.c = defaultAudienceValueOf;
            this.d = k0.l(parcel.readString(), "applicationId");
            this.e = k0.l(parcel.readString(), "authId");
            this.f = parcel.readByte() != 0;
            this.g = parcel.readString();
            this.h = k0.l(parcel.readString(), "authType");
            this.i = parcel.readString();
            this.j = parcel.readString();
            this.k = parcel.readByte() != 0;
            String string2 = parcel.readString();
            if (string2 != null) {
                loginTargetAppValueOf = LoginTargetApp.valueOf(string2);
            } else {
                loginTargetAppValueOf = LoginTargetApp.FACEBOOK;
            }
            this.l = loginTargetAppValueOf;
            this.m = parcel.readByte() != 0;
            this.n = parcel.readByte() != 0;
            this.o = k0.l(parcel.readString(), "nonce");
            this.p = parcel.readString();
            this.q = parcel.readString();
            String string3 = parcel.readString();
            this.r = string3 == null ? null : CodeChallengeMethod.valueOf(string3);
        }
    }

    /* JADX INFO: compiled from: LoginClient.kt */
    public static final class Result implements Parcelable {
        public final Code a;
        public final AccessToken b;
        public final AuthenticationToken c;
        public final String d;
        public final String e;
        public final Request f;
        public Map<String, String> g;
        public Map<String, String> h;
        public static final b i = new b(null);
        public static final Parcelable.Creator<Result> CREATOR = new a();

        /* JADX INFO: compiled from: LoginClient.kt */
        public enum Code {
            SUCCESS("success"),
            CANCEL("cancel"),
            ERROR("error");

            private final String loggingValue;

            /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
            public static Code[] valuesCustom() {
                Code[] codeArrValuesCustom = values();
                return (Code[]) Arrays.copyOf(codeArrValuesCustom, codeArrValuesCustom.length);
            }

            public final String getLoggingValue() {
                return this.loggingValue;
            }

            Code(String str) {
                this.loggingValue = str;
            }
        }

        /* JADX INFO: compiled from: LoginClient.kt */
        public static final class a implements Parcelable.Creator<Result> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
            public Result createFromParcel(Parcel parcel) {
                wh.p.g(parcel, "source");
                return new Result(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public Result[] newArray(int i) {
                return new Result[i];
            }
        }

        /* JADX INFO: compiled from: LoginClient.kt */
        public static final class b {
            public b() {
            }

            public /* synthetic */ b(wh.i iVar) {
                this();
            }

            public static /* synthetic */ Result d(b bVar, Request request, String str, String str2, String str3, int i, Object obj) {
                if ((i & 8) != 0) {
                    str3 = null;
                }
                return bVar.c(request, str, str2, str3);
            }

            public final Result a(Request request, String str) {
                return new Result(request, Code.CANCEL, null, str, null);
            }

            public final Result b(Request request, AccessToken accessToken, AuthenticationToken authenticationToken) {
                return new Result(request, Code.SUCCESS, accessToken, authenticationToken, null, null);
            }

            public final Result c(Request request, String str, String str2, String str3) {
                ArrayList arrayList = new ArrayList();
                if (str != null) {
                    arrayList.add(str);
                }
                if (str2 != null) {
                    arrayList.add(str2);
                }
                return new Result(request, Code.ERROR, null, TextUtils.join(": ", arrayList), str3);
            }

            public final Result e(Request request, AccessToken accessToken) {
                wh.p.g(accessToken, "token");
                return new Result(request, Code.SUCCESS, accessToken, null, null);
            }
        }

        public /* synthetic */ Result(Parcel parcel, wh.i iVar) {
            this(parcel);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(Request request, Code code, AccessToken accessToken, String str, String str2) {
            this(request, code, accessToken, null, str, str2);
            wh.p.g(code, "code");
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Result(Request request, Code code, AccessToken accessToken, AuthenticationToken authenticationToken, String str, String str2) {
            wh.p.g(code, "code");
            this.f = request;
            this.b = accessToken;
            this.c = authenticationToken;
            this.d = str;
            this.a = code;
            this.e = str2;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            wh.p.g(parcel, "dest");
            parcel.writeString(this.a.name());
            parcel.writeParcelable(this.b, i2);
            parcel.writeParcelable(this.c, i2);
            parcel.writeString(this.d);
            parcel.writeString(this.e);
            parcel.writeParcelable(this.f, i2);
            j0 j0Var = j0.a;
            j0.B0(parcel, this.g);
            j0.B0(parcel, this.h);
        }

        public Result(Parcel parcel) {
            String string = parcel.readString();
            this.a = Code.valueOf(string == null ? "error" : string);
            this.b = (AccessToken) parcel.readParcelable(AccessToken.class.getClassLoader());
            this.c = (AuthenticationToken) parcel.readParcelable(AuthenticationToken.class.getClassLoader());
            this.d = parcel.readString();
            this.e = parcel.readString();
            this.f = (Request) parcel.readParcelable(Request.class.getClassLoader());
            this.g = j0.m0(parcel);
            this.h = j0.m0(parcel);
        }
    }

    /* JADX INFO: compiled from: LoginClient.kt */
    public interface a {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: LoginClient.kt */
    public static final class b implements Parcelable.Creator<LoginClient> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public LoginClient createFromParcel(Parcel parcel) {
            wh.p.g(parcel, "source");
            return new LoginClient(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public LoginClient[] newArray(int i) {
            return new LoginClient[i];
        }
    }

    /* JADX INFO: compiled from: LoginClient.kt */
    public static final class c {
        public c() {
        }

        public /* synthetic */ c(wh.i iVar) {
            this();
        }

        public final String a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("init", System.currentTimeMillis());
            } catch (JSONException unused) {
            }
            String string = jSONObject.toString();
            wh.p.f(string, "e2e.toString()");
            return string;
        }

        public final int b() {
            return CallbackManagerImpl.RequestCodeOffset.Login.toRequestCode();
        }
    }

    /* JADX INFO: compiled from: LoginClient.kt */
    public interface d {
        void a(Result result);
    }

    public LoginClient(Fragment fragment) {
        wh.p.g(fragment, "fragment");
        this.b = -1;
        v(fragment);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void A(Result result) {
        wh.p.g(result, "pendingResult");
        if (result.b == null) {
            throw new FacebookException("Can't validate without a token");
        }
        AccessToken accessTokenE = AccessToken.l.e();
        try {
            f((accessTokenE == null || !wh.p.b(accessTokenE.m(), result.b.m())) ? Result.b.d(Result.i, this.g, "User logged in as different Facebook user.", null, null, 8, null) : Result.i.b(this.g, result.b, result.c));
        } catch (Exception e) {
            f(Result.b.d(Result.i, this.g, "Caught exception", e.getMessage(), null, 8, null));
        }
    }

    public final void a(String str, String str2, boolean z) {
        Map<String, String> map = this.h;
        if (map == null) {
            map = new HashMap<>();
        }
        if (this.h == null) {
            this.h = map;
        }
        if (map.containsKey(str) && z) {
            str2 = ((Object) map.get(str)) + ',' + str2;
        }
        map.put(str, str2);
    }

    public final void b(Request request) {
        if (request == null) {
            return;
        }
        if (this.g != null) {
            throw new FacebookException("Attempted to authorize while a request is pending.");
        }
        if (!AccessToken.l.g() || d()) {
            this.g = request;
            this.a = k(request);
            z();
        }
    }

    public final boolean d() {
        if (this.f) {
            return true;
        }
        if (e("android.permission.INTERNET") == 0) {
            this.f = true;
            return true;
        }
        FragmentActivity activity = getActivity();
        f(Result.b.d(Result.i, this.g, activity == null ? null : activity.getString(R.string.com_facebook_internet_permission_error_title), activity != null ? activity.getString(R.string.com_facebook_internet_permission_error_message) : null, null, 8, null));
        return false;
    }

    public final int e(String str) {
        wh.p.g(str, "permission");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return -1;
        }
        return activity.checkCallingOrSelfPermission(str);
    }

    public final void f(Result result) {
        wh.p.g(result, "outcome");
        LoginMethodHandler loginMethodHandlerI = i();
        if (loginMethodHandlerI != null) {
            o(loginMethodHandlerI.f(), result, loginMethodHandlerI.e());
        }
        Map<String, String> map = this.h;
        if (map != null) {
            result.g = map;
        }
        Map<String, String> map2 = this.i;
        if (map2 != null) {
            result.h = map2;
        }
        this.a = null;
        this.b = -1;
        this.g = null;
        this.h = null;
        this.k = 0;
        this.l = 0;
        s(result);
    }

    public final void g(Result result) {
        wh.p.g(result, "outcome");
        if (result.b == null || !AccessToken.l.g()) {
            f(result);
        } else {
            A(result);
        }
    }

    public final FragmentActivity getActivity() {
        Fragment fragment = this.c;
        if (fragment == null) {
            return null;
        }
        return fragment.getActivity();
    }

    public final void h() {
        f(Result.b.d(Result.i, this.g, "Login attempt failed.", null, null, 8, null));
    }

    public final LoginMethodHandler i() {
        LoginMethodHandler[] loginMethodHandlerArr;
        int i = this.b;
        if (i < 0 || (loginMethodHandlerArr = this.a) == null) {
            return null;
        }
        return loginMethodHandlerArr[i];
    }

    public final Fragment j() {
        return this.c;
    }

    public LoginMethodHandler[] k(Request request) {
        wh.p.g(request, "request");
        ArrayList arrayList = new ArrayList();
        LoginBehavior loginBehaviorJ = request.j();
        if (!request.r()) {
            if (loginBehaviorJ.allowsGetTokenAuth()) {
                arrayList.add(new GetTokenLoginMethodHandler(this));
            }
            if (!t.s && loginBehaviorJ.allowsKatanaAuth()) {
                arrayList.add(new KatanaProxyLoginMethodHandler(this));
            }
        } else if (!t.s && loginBehaviorJ.allowsInstagramAppAuth()) {
            arrayList.add(new InstagramAppLoginMethodHandler(this));
        }
        if (loginBehaviorJ.allowsCustomTabAuth()) {
            arrayList.add(new CustomTabLoginMethodHandler(this));
        }
        if (loginBehaviorJ.allowsWebViewAuth()) {
            arrayList.add(new WebViewLoginMethodHandler(this));
        }
        if (!request.r() && loginBehaviorJ.allowsDeviceAuth()) {
            arrayList.add(new DeviceAuthMethodHandler(this));
        }
        Object[] array = arrayList.toArray(new LoginMethodHandler[0]);
        if (array != null) {
            return (LoginMethodHandler[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final boolean l() {
        return this.g != null && this.b >= 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018 */
    /* JADX WARN: Code duplicated, block: B:12:0x0020 */
    /* JADX WARN: Code duplicated, block: B:15:0x0028 */
    /* JADX WARN: Code duplicated, block: B:16:0x002d */
    public final o m() {
        Context activity;
        Request request;
        String strA;
        o oVar = this.j;
        if (oVar != null) {
            String strB = oVar.b();
            Request request2 = this.g;
            if (!wh.p.b(strB, request2 == null ? null : request2.a())) {
                activity = getActivity();
                if (activity == null) {
                    activity = t.l();
                }
                request = this.g;
                if (request == null) {
                    strA = t.m();
                } else {
                    strA = request.a();
                }
                oVar = new o(activity, strA);
                this.j = oVar;
            }
        } else {
            activity = getActivity();
            if (activity == null) {
                activity = t.l();
            }
            request = this.g;
            if (request == null) {
                strA = t.m();
            } else {
                strA = request.a();
            }
            oVar = new o(activity, strA);
            this.j = oVar;
        }
        return oVar;
    }

    public final Request n() {
        return this.g;
    }

    public final void o(String str, Result result, Map<String, String> map) {
        p(str, result.a.getLoggingValue(), result.d, result.e, map);
    }

    public final void p(String str, String str2, String str3, String str4, Map<String, String> map) {
        Request request = this.g;
        if (request == null) {
            m().j("fb_mobile_login_method_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", str);
        } else {
            m().c(request.b(), str, str2, str3, str4, map, request.q() ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete");
        }
    }

    public final void q() {
        a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.a();
    }

    public final void r() {
        a aVar = this.e;
        if (aVar == null) {
            return;
        }
        aVar.b();
    }

    public final void s(Result result) {
        d dVar = this.d;
        if (dVar == null) {
            return;
        }
        dVar.a(result);
    }

    public final boolean t(int i, int i2, Intent intent) {
        this.k++;
        if (this.g != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.NO_ACTIVITY_EXCEPTION, false)) {
                z();
                return false;
            }
            LoginMethodHandler loginMethodHandlerI = i();
            if (loginMethodHandlerI != null && (!loginMethodHandlerI.n() || intent != null || this.k >= this.l)) {
                return loginMethodHandlerI.j(i, i2, intent);
            }
        }
        return false;
    }

    public final void u(a aVar) {
        this.e = aVar;
    }

    public final void v(Fragment fragment) {
        if (this.c != null) {
            throw new FacebookException("Can't set fragment once it is already set.");
        }
        this.c = fragment;
    }

    public final void w(d dVar) {
        this.d = dVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        wh.p.g(parcel, "dest");
        parcel.writeParcelableArray(this.a, i);
        parcel.writeInt(this.b);
        parcel.writeParcelable(this.g, i);
        j0 j0Var = j0.a;
        j0.B0(parcel, this.h);
        j0.B0(parcel, this.i);
    }

    public final void c() {
        LoginMethodHandler loginMethodHandlerI = i();
        if (loginMethodHandlerI != null) {
            loginMethodHandlerI.b();
        }
    }

    public final void x(Request request) {
        if (!l()) {
            b(request);
        }
    }

    public final boolean y() {
        String str;
        String str2;
        LoginMethodHandler loginMethodHandlerI = i();
        if (loginMethodHandlerI == null) {
            return false;
        }
        if (loginMethodHandlerI.i() && !d()) {
            a("no_internet_permission", "1", false);
            return false;
        }
        Request request = this.g;
        if (request == null) {
            return false;
        }
        int iO = loginMethodHandlerI.o(request);
        this.k = 0;
        if (iO > 0) {
            o oVarM = m();
            String strB = request.b();
            String strF = loginMethodHandlerI.f();
            if (request.q()) {
                str2 = "foa_mobile_login_method_start";
            } else {
                str2 = "fb_mobile_login_method_start";
            }
            oVarM.e(strB, strF, str2);
            this.l = iO;
        } else {
            o oVarM2 = m();
            String strB2 = request.b();
            String strF2 = loginMethodHandlerI.f();
            if (request.q()) {
                str = "foa_mobile_login_method_not_tried";
            } else {
                str = "fb_mobile_login_method_not_tried";
            }
            oVarM2.d(strB2, strF2, str);
            a("not_tried", loginMethodHandlerI.f(), true);
        }
        if (iO <= 0) {
            return false;
        }
        return true;
    }

    public final void z() {
        LoginMethodHandler loginMethodHandlerI = i();
        if (loginMethodHandlerI != null) {
            p(loginMethodHandlerI.f(), "skipped", null, null, loginMethodHandlerI.e());
        }
        LoginMethodHandler[] loginMethodHandlerArr = this.a;
        while (loginMethodHandlerArr != null) {
            int i = this.b;
            if (i >= loginMethodHandlerArr.length - 1) {
                break;
            }
            this.b = i + 1;
            if (y()) {
                return;
            }
        }
        if (this.g != null) {
            h();
        }
    }

    public LoginClient(Parcel parcel) {
        wh.p.g(parcel, "source");
        this.b = -1;
        Parcelable[] parcelableArray = parcel.readParcelableArray(LoginMethodHandler.class.getClassLoader());
        parcelableArray = parcelableArray == null ? new Parcelable[0] : parcelableArray;
        ArrayList arrayList = new ArrayList();
        int length = parcelableArray.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Parcelable parcelable = parcelableArray[i];
            LoginMethodHandler loginMethodHandler = parcelable instanceof LoginMethodHandler ? (LoginMethodHandler) parcelable : null;
            if (loginMethodHandler != null) {
                loginMethodHandler.m(this);
            }
            if (loginMethodHandler != null) {
                arrayList.add(loginMethodHandler);
            }
            i++;
        }
        Object[] array = arrayList.toArray(new LoginMethodHandler[0]);
        if (array != null) {
            this.a = (LoginMethodHandler[]) array;
            this.b = parcel.readInt();
            this.g = (Request) parcel.readParcelable(Request.class.getClassLoader());
            Map mapM0 = j0.m0(parcel);
            this.h = mapM0 == null ? null : kotlin.collections.a.z(mapM0);
            Map mapM1 = j0.m0(parcel);
            this.i = mapM1 != null ? kotlin.collections.a.z(mapM1) : null;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
