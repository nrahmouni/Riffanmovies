package o1;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.AccessToken;
import com.facebook.AccessTokenSource;
import com.facebook.CurrentAccessTokenExpirationBroadcastReceiver;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.HttpMethod;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AccessTokenManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class f {
    public static final a f = new a(null);
    public static f g;
    public final LocalBroadcastManager a;
    public final o1.a b;
    public AccessToken c;
    public final AtomicBoolean d;
    public Date e;

    /* JADX INFO: compiled from: AccessTokenManager.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final GraphRequest d(AccessToken accessToken, GraphRequest.b bVar) {
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            GraphRequest graphRequestX = GraphRequest.n.x(accessToken, "me/permissions", bVar);
            graphRequestX.G(bundle);
            graphRequestX.F(HttpMethod.GET);
            return graphRequestX;
        }

        public final GraphRequest c(AccessToken accessToken, GraphRequest.b bVar) {
            e eVarF = f(accessToken);
            Bundle bundle = new Bundle();
            bundle.putString("grant_type", eVarF.a());
            bundle.putString("client_id", accessToken.c());
            bundle.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            GraphRequest graphRequestX = GraphRequest.n.x(accessToken, eVarF.b(), bVar);
            graphRequestX.G(bundle);
            graphRequestX.F(HttpMethod.GET);
            return graphRequestX;
        }

        public final f e() {
            f fVar;
            f fVar2 = f.g;
            if (fVar2 == null) {
                synchronized (this) {
                    fVar = f.g;
                    if (fVar == null) {
                        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(t.l());
                        wh.p.f(localBroadcastManager, "getInstance(applicationContext)");
                        f fVar3 = new f(localBroadcastManager, new o1.a());
                        f.g = fVar3;
                        fVar = fVar3;
                    }
                }
                return fVar;
            }
            return fVar2;
        }

        public final e f(AccessToken accessToken) {
            String strH = accessToken.h();
            if (strH == null) {
                strH = "facebook";
            }
            if (wh.p.b(strH, "instagram")) {
                return new c();
            }
            return new b();
        }
    }

    /* JADX INFO: compiled from: AccessTokenManager.kt */
    public static final class b implements e {
        public final String a = "oauth/access_token";
        public final String b = "fb_extend_sso_token";

        @Override // o1.f.e
        public String a() {
            return this.b;
        }

        @Override // o1.f.e
        public String b() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: AccessTokenManager.kt */
    public static final class c implements e {
        public final String a = "refresh_access_token";
        public final String b = "ig_refresh_token";

        @Override // o1.f.e
        public String a() {
            return this.b;
        }

        @Override // o1.f.e
        public String b() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: AccessTokenManager.kt */
    public static final class d {
        public String a;
        public int b;
        public int c;
        public Long d;
        public String e;

        public final String a() {
            return this.a;
        }

        public final Long b() {
            return this.d;
        }

        public final int c() {
            return this.b;
        }

        public final int d() {
            return this.c;
        }

        public final String e() {
            return this.e;
        }

        public final void f(String str) {
            this.a = str;
        }

        public final void g(Long l2) {
            this.d = l2;
        }

        public final void h(int i) {
            this.b = i;
        }

        public final void i(int i) {
            this.c = i;
        }

        public final void j(String str) {
            this.e = str;
        }
    }

    /* JADX INFO: compiled from: AccessTokenManager.kt */
    public interface e {
        String a();

        String b();
    }

    public static final void p(d dVar, AccessToken accessToken, AccessToken.a aVar, AtomicBoolean atomicBoolean, Set set, Set set2, Set set3, f fVar, y yVar) throws Throwable {
        Throwable th;
        AccessToken accessToken2;
        wh.p.g(dVar, "$refreshResult");
        wh.p.g(atomicBoolean, "$permissionsCallSucceeded");
        wh.p.g(set, "$permissions");
        wh.p.g(set2, "$declinedPermissions");
        wh.p.g(set3, "$expiredPermissions");
        wh.p.g(fVar, "this$0");
        wh.p.g(yVar, "it");
        String strA = dVar.a();
        int iC = dVar.c();
        Long lB = dVar.b();
        String strE = dVar.e();
        try {
            a aVar2 = f;
            if (aVar2.e().i() != null) {
                AccessToken accessTokenI = aVar2.e().i();
                if ((accessTokenI == null ? null : accessTokenI.m()) == accessToken.m()) {
                    if (!atomicBoolean.get() && strA == null && iC == 0) {
                        if (aVar != null) {
                            aVar.a(new FacebookException("Failed to refresh access token"));
                        }
                        fVar.d.set(false);
                        return;
                    }
                    Date dateG = accessToken.g();
                    if (dVar.c() != 0) {
                        dateG = new Date(((long) dVar.c()) * 1000);
                    } else if (dVar.d() != 0) {
                        dateG = new Date((((long) dVar.d()) * 1000) + new Date().getTime());
                    }
                    Date date = dateG;
                    if (strA == null) {
                        strA = accessToken.l();
                    }
                    String str = strA;
                    String strC = accessToken.c();
                    String strM = accessToken.m();
                    Set setJ = atomicBoolean.get() ? set : accessToken.j();
                    Set setE = atomicBoolean.get() ? set2 : accessToken.e();
                    Set setF = atomicBoolean.get() ? set3 : accessToken.f();
                    AccessTokenSource accessTokenSourceK = accessToken.k();
                    Date date2 = new Date();
                    Date date3 = lB != null ? new Date(lB.longValue() * 1000) : accessToken.d();
                    if (strE == null) {
                        strE = accessToken.h();
                    }
                    AccessToken accessToken3 = new AccessToken(str, strC, strM, setJ, setE, setF, accessTokenSourceK, date, date2, date3, strE);
                    try {
                        aVar2.e().r(accessToken3);
                        fVar.d.set(false);
                        if (aVar != null) {
                            aVar.b(accessToken3);
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        accessToken2 = accessToken3;
                        fVar.d.set(false);
                        if (aVar != null && accessToken2 != null) {
                            aVar.b(accessToken2);
                        }
                        throw th;
                    }
                }
            }
            if (aVar != null) {
                aVar.a(new FacebookException("No current access token to refresh"));
            }
            fVar.d.set(false);
        } catch (Throwable th3) {
            th = th3;
            accessToken2 = null;
        }
    }

    public final void r(AccessToken accessToken) {
        s(accessToken, true);
    }

    public f(LocalBroadcastManager localBroadcastManager, o1.a aVar) {
        wh.p.g(localBroadcastManager, "localBroadcastManager");
        wh.p.g(aVar, "accessTokenCache");
        this.a = localBroadcastManager;
        this.b = aVar;
        this.d = new AtomicBoolean(false);
        this.e = new Date(0L);
    }

    public static final void l(f fVar, AccessToken.a aVar) {
        wh.p.g(fVar, "this$0");
        fVar.m(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a2 */
    public static final void n(AtomicBoolean atomicBoolean, Set set, Set set2, Set set3, z zVar) {
        JSONArray jSONArrayOptJSONArray;
        wh.p.g(atomicBoolean, "$permissionsCallSucceeded");
        wh.p.g(set, "$permissions");
        wh.p.g(set2, "$declinedPermissions");
        wh.p.g(set3, "$expiredPermissions");
        wh.p.g(zVar, "response");
        JSONObject jSONObjectD = zVar.d();
        if (jSONObjectD == null || (jSONArrayOptJSONArray = jSONObjectD.optJSONArray("data")) == null) {
            return;
        }
        atomicBoolean.set(true);
        int i = 0;
        int length = jSONArrayOptJSONArray.length();
        if (length <= 0) {
            return;
        }
        while (true) {
            int i2 = i + 1;
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("permission");
                String strOptString2 = jSONObjectOptJSONObject.optString("status");
                if (!com.facebook.internal.j0.X(strOptString) && !com.facebook.internal.j0.X(strOptString2)) {
                    wh.p.f(strOptString2, "status");
                    Locale locale = Locale.US;
                    wh.p.f(locale, "US");
                    String lowerCase = strOptString2.toLowerCase(locale);
                    wh.p.f(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                    wh.p.f(lowerCase, "status");
                    int iHashCode = lowerCase.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && lowerCase.equals("declined")) {
                                set2.add(strOptString);
                            } else {
                                Log.w("AccessTokenManager", wh.p.p("Unexpected status: ", lowerCase));
                            }
                        } else if (lowerCase.equals("granted")) {
                            set.add(strOptString);
                        } else {
                            Log.w("AccessTokenManager", wh.p.p("Unexpected status: ", lowerCase));
                        }
                    } else if (lowerCase.equals("expired")) {
                        set3.add(strOptString);
                    } else {
                        Log.w("AccessTokenManager", wh.p.p("Unexpected status: ", lowerCase));
                    }
                }
            }
            if (i2 >= length) {
                return;
            } else {
                i = i2;
            }
        }
    }

    public static final void o(d dVar, z zVar) {
        wh.p.g(dVar, "$refreshResult");
        wh.p.g(zVar, "response");
        JSONObject jSONObjectD = zVar.d();
        if (jSONObjectD == null) {
            return;
        }
        dVar.f(jSONObjectD.optString("access_token"));
        dVar.h(jSONObjectD.optInt("expires_at"));
        dVar.i(jSONObjectD.optInt("expires_in"));
        dVar.g(Long.valueOf(jSONObjectD.optLong("data_access_expiration_time")));
        dVar.j(jSONObjectD.optString("graph_domain", null));
    }

    public final AccessToken i() {
        return this.c;
    }

    public final boolean j() {
        AccessToken accessTokenF = this.b.f();
        if (accessTokenF == null) {
            return false;
        }
        s(accessTokenF, false);
        return true;
    }

    public final void q(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(t.l(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.a.sendBroadcast(intent);
    }

    public final void s(AccessToken accessToken, boolean z) {
        AccessToken accessToken2 = this.c;
        this.c = accessToken;
        this.d.set(false);
        this.e = new Date(0L);
        if (z) {
            if (accessToken != null) {
                this.b.g(accessToken);
            } else {
                this.b.a();
                com.facebook.internal.j0 j0Var = com.facebook.internal.j0.a;
                com.facebook.internal.j0.i(t.l());
            }
        }
        if (com.facebook.internal.j0.e(accessToken2, accessToken)) {
            return;
        }
        q(accessToken2, accessToken);
        t();
    }

    public final void g() {
        q(i(), i());
    }

    public final void h() {
        if (!u()) {
            return;
        }
        k(null);
    }

    public final void k(final AccessToken.a aVar) {
        if (wh.p.b(Looper.getMainLooper(), Looper.myLooper())) {
            m(aVar);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: o1.b
                @Override // java.lang.Runnable
                public final void run() {
                    f.l(this.a, aVar);
                }
            });
        }
    }

    public final void m(final AccessToken.a aVar) {
        final AccessToken accessTokenI = i();
        if (accessTokenI == null) {
            if (aVar != null) {
                aVar.a(new FacebookException("No current access token to refresh"));
                return;
            }
            return;
        }
        if (!this.d.compareAndSet(false, true)) {
            if (aVar != null) {
                aVar.a(new FacebookException("Refresh already in progress"));
                return;
            }
            return;
        }
        this.e = new Date();
        final HashSet hashSet = new HashSet();
        final HashSet hashSet2 = new HashSet();
        final HashSet hashSet3 = new HashSet();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final d dVar = new d();
        a aVar2 = f;
        y yVar = new y(new GraphRequest[]{aVar2.d(accessTokenI, new GraphRequest.b() { // from class: o1.c
            public final void a(z zVar) {
                f.n(atomicBoolean, hashSet, hashSet2, hashSet3, zVar);
            }
        }), aVar2.c(accessTokenI, new GraphRequest.b() { // from class: o1.d
            public final void a(z zVar) {
                f.o(dVar, zVar);
            }
        })});
        yVar.f(new y.a() { // from class: o1.e
            public final void a(y yVar2) throws Throwable {
                f.p(dVar, accessTokenI, aVar, atomicBoolean, hashSet, hashSet2, hashSet3, this, yVar2);
            }
        });
        yVar.j();
    }

    public final void t() {
        Date dateG;
        Context contextL = t.l();
        AccessToken.c cVar = AccessToken.l;
        AccessToken accessTokenE = cVar.e();
        AlarmManager alarmManager = (AlarmManager) contextL.getSystemService("alarm");
        if (cVar.g()) {
            if (accessTokenE == null) {
                dateG = null;
            } else {
                dateG = accessTokenE.g();
            }
            if (dateG != null && alarmManager != null) {
                Intent intent = new Intent(contextL, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
                intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
                try {
                    alarmManager.set(1, accessTokenE.g().getTime(), PendingIntent.getBroadcast(contextL, 0, intent, 67108864));
                } catch (Exception unused) {
                }
            }
        }
    }

    public final boolean u() {
        AccessToken accessTokenI = i();
        if (accessTokenI == null) {
            return false;
        }
        long time = new Date().getTime();
        if (!accessTokenI.k().canExtendToken() || time - this.e.getTime() <= 3600000 || time - accessTokenI.i().getTime() <= 86400000) {
            return false;
        }
        return true;
    }
}
