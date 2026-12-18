package o1;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.facebook.AccessToken;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AccessTokenCache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class a {
    public static final C0012a d = new C0012a(null);
    public final SharedPreferences a;
    public final b b;
    public a0 c;

    /* JADX INFO: renamed from: o1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccessTokenCache.kt */
    public static final class C0012a {
        public C0012a() {
        }

        public /* synthetic */ C0012a(wh.i iVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: AccessTokenCache.kt */
    public static final class b {
        public final a0 a() {
            return new a0(t.l(), null, 2, null);
        }
    }

    public a(SharedPreferences sharedPreferences, b bVar) {
        wh.p.g(sharedPreferences, "sharedPreferences");
        wh.p.g(bVar, "tokenCachingStrategyFactory");
        this.a = sharedPreferences;
        this.b = bVar;
    }

    public final void a() {
        this.a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (h()) {
            d().a();
        }
    }

    public final AccessToken b() {
        String string = this.a.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (string == null) {
            return null;
        }
        try {
            return AccessToken.l.b(new JSONObject(string));
        } catch (JSONException unused) {
            return null;
        }
    }

    public final boolean e() {
        return this.a.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    public final void g(AccessToken accessToken) {
        wh.p.g(accessToken, "accessToken");
        try {
            this.a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.o().toString()).apply();
        } catch (JSONException unused) {
        }
    }

    public final AccessToken c() {
        Bundle bundleC = d().c();
        if (bundleC != null && a0.c.g(bundleC)) {
            return AccessToken.l.c(bundleC);
        }
        return null;
    }

    public final a0 d() {
        if (g2.a.d(this)) {
            return null;
        }
        try {
            if (this.c == null) {
                synchronized (this) {
                    if (this.c == null) {
                        this.c = this.b.a();
                    }
                    ih.s sVar = ih.s.a;
                }
            }
            a0 a0Var = this.c;
            if (a0Var != null) {
                return a0Var;
            }
            throw new IllegalStateException("Required value was null.".toString());
        } catch (Throwable th) {
            g2.a.b(th, this);
            return null;
        }
    }

    public final AccessToken f() {
        if (e()) {
            return b();
        }
        if (h()) {
            AccessToken accessTokenC = c();
            if (accessTokenC != null) {
                g(accessTokenC);
                d().a();
                return accessTokenC;
            }
            return accessTokenC;
        }
        return null;
    }

    public final boolean h() {
        return t.G();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a() {
        SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        wh.p.f(sharedPreferences, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AccessTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
        this(sharedPreferences, new b());
    }
}
