package com.facebook.login;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.FragmentActivity;
import com.facebook.internal.d0;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o1.t;

/* JADX INFO: compiled from: KatanaProxyLoginMethodHandler.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@VisibleForTesting(otherwise = 3)
public final class KatanaProxyLoginMethodHandler extends NativeAppLoginMethodHandler {
    public final String e;
    public static final b f = new b(null);
    public static final Parcelable.Creator<KatanaProxyLoginMethodHandler> CREATOR = new a();

    /* JADX INFO: compiled from: KatanaProxyLoginMethodHandler.kt */
    public static final class a implements Parcelable.Creator<KatanaProxyLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public KatanaProxyLoginMethodHandler createFromParcel(Parcel parcel) {
            wh.p.g(parcel, "source");
            return new KatanaProxyLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public KatanaProxyLoginMethodHandler[] newArray(int i) {
            return new KatanaProxyLoginMethodHandler[i];
        }
    }

    /* JADX INFO: compiled from: KatanaProxyLoginMethodHandler.kt */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(wh.i iVar) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        wh.p.g(loginClient, "loginClient");
        this.e = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean n() {
        return true;
    }

    public String f() {
        return this.e;
    }

    public int o(LoginClient.Request request) {
        wh.p.g(request, "request");
        boolean z = t.r && com.facebook.internal.e.a() != null && request.j().allowsCustomTabAuth();
        String strA = LoginClient.m.a();
        d0 d0Var = d0.a;
        FragmentActivity activity = d().getActivity();
        String strA2 = request.a();
        Set setN = request.n();
        boolean zS = request.s();
        boolean zP = request.p();
        DefaultAudience defaultAudienceG = request.g();
        if (defaultAudienceG == null) {
            defaultAudienceG = DefaultAudience.NONE;
        }
        DefaultAudience defaultAudience = defaultAudienceG;
        String strC = c(request.b());
        String strC2 = request.c();
        String strL = request.l();
        boolean zO = request.o();
        boolean zQ = request.q();
        boolean zA = request.A();
        String strM = request.m();
        String strD = request.d();
        CodeChallengeMethod codeChallengeMethodE = request.e();
        List listN = d0.n(activity, strA2, setN, strA, zS, zP, defaultAudience, strC, strC2, z, strL, zO, zQ, zA, strM, strD, codeChallengeMethodE == null ? null : codeChallengeMethodE.name());
        a("e2e", strA);
        Iterator it = listN.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            if (A((Intent) it.next(), LoginClient.m.b())) {
                return i;
            }
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KatanaProxyLoginMethodHandler(Parcel parcel) {
        super(parcel);
        wh.p.g(parcel, "source");
        this.e = "katana_proxy_auth";
    }
}
