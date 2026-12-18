package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.AccessTokenSource;
import com.facebook.internal.d0;
import java.util.Set;
import o1.t;

/* JADX INFO: compiled from: InstagramAppLoginMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class InstagramAppLoginMethodHandler extends NativeAppLoginMethodHandler {
    public final String e;
    public final AccessTokenSource f;
    public static final b g = new b(null);
    public static final Parcelable.Creator<InstagramAppLoginMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: InstagramAppLoginMethodHandler.kt */
    public static final class a implements Parcelable.Creator<InstagramAppLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public InstagramAppLoginMethodHandler createFromParcel(Parcel parcel) {
            wh.p.g(parcel, "source");
            return new InstagramAppLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public InstagramAppLoginMethodHandler[] newArray(int i) {
            return new InstagramAppLoginMethodHandler[i];
        }
    }

    /* JADX INFO: compiled from: InstagramAppLoginMethodHandler.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstagramAppLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        wh.p.g(loginClient, "loginClient");
        this.e = "instagram_login";
        this.f = AccessTokenSource.INSTAGRAM_APPLICATION_WEB;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String f() {
        return this.e;
    }

    public int o(LoginClient.Request request) {
        wh.p.g(request, "request");
        LoginClient.c cVar = LoginClient.m;
        String strA = cVar.a();
        d0 d0Var = d0.a;
        Context activity = d().getActivity();
        if (activity == null) {
            activity = t.l();
        }
        String strA2 = request.a();
        Set setN = request.n();
        boolean zS = request.s();
        boolean zP = request.p();
        DefaultAudience defaultAudienceG = request.g();
        if (defaultAudienceG == null) {
            defaultAudienceG = DefaultAudience.NONE;
        }
        Intent intentJ = d0.j(activity, strA2, setN, strA, zS, zP, defaultAudienceG, c(request.b()), request.c(), request.l(), request.o(), request.q(), request.A());
        a("e2e", strA);
        return A(intentJ, cVar.b()) ? 1 : 0;
    }

    public AccessTokenSource t() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        wh.p.g(parcel, "dest");
        super.writeToParcel(parcel, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstagramAppLoginMethodHandler(Parcel parcel) {
        super(parcel);
        wh.p.g(parcel, "source");
        this.e = "instagram_login";
        this.f = AccessTokenSource.INSTAGRAM_APPLICATION_WEB;
    }
}
