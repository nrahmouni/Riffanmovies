package o1;

import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.facebook.Profile;

/* JADX INFO: compiled from: ProfileManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class c0 {
    public static final a d = new a(null);
    public static volatile c0 e;
    public final LocalBroadcastManager a;
    public final b0 b;
    public Profile c;

    /* JADX INFO: compiled from: ProfileManager.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(wh.i iVar) {
            this();
        }

        public final synchronized c0 a() {
            c0 c0Var;
            if (c0.e == null) {
                LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(t.l());
                wh.p.f(localBroadcastManager, "getInstance(applicationContext)");
                c0.e = new c0(localBroadcastManager, new b0());
            }
            c0Var = c0.e;
            if (c0Var == null) {
                wh.p.y("instance");
                throw null;
            }
            return c0Var;
        }
    }

    public final void f(Profile profile) {
        g(profile, true);
    }

    public c0(LocalBroadcastManager localBroadcastManager, b0 b0Var) {
        wh.p.g(localBroadcastManager, "localBroadcastManager");
        wh.p.g(b0Var, "profileCache");
        this.a = localBroadcastManager;
        this.b = b0Var;
    }

    public final Profile c() {
        return this.c;
    }

    public final boolean d() {
        Profile profileB = this.b.b();
        if (profileB == null) {
            return false;
        }
        g(profileB, false);
        return true;
    }

    public final void e(Profile profile, Profile profile2) {
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile2);
        this.a.sendBroadcast(intent);
    }

    public final void g(Profile profile, boolean z) {
        Profile profile2 = this.c;
        this.c = profile;
        if (z) {
            if (profile != null) {
                this.b.c(profile);
            } else {
                this.b.a();
            }
        }
        if (com.facebook.internal.j0.e(profile2, profile)) {
            return;
        }
        e(profile2, profile);
    }
}
