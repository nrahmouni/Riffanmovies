package o1;

import android.content.SharedPreferences;
import com.facebook.Profile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ProfileCache.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b0 {
    public static final a b = new a(null);
    public final SharedPreferences a;

    /* JADX INFO: compiled from: ProfileCache.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }
    }

    public final void a() {
        this.a.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
    }

    public final Profile b() {
        String string = this.a.getString("com.facebook.ProfileManager.CachedProfile", null);
        if (string != null) {
            try {
                return new Profile(new JSONObject(string));
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public final void c(Profile profile) {
        wh.p.g(profile, "profile");
        JSONObject jSONObjectB = profile.b();
        if (jSONObjectB != null) {
            this.a.edit().putString("com.facebook.ProfileManager.CachedProfile", jSONObjectB.toString()).apply();
        }
    }

    public b0() {
        SharedPreferences sharedPreferences = t.l().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        wh.p.f(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
        this.a = sharedPreferences;
    }
}
