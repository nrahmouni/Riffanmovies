package p1;

import android.app.Activity;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.facebook.internal.FetchedAppSettingsManager;
import com.facebook.internal.j0;
import com.facebook.internal.q;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: MetadataIndexer.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class b {
    public static final b a = new b();
    public static final String b = b.class.getCanonicalName();
    public static boolean c;

    public static final void b() {
        try {
            if (g2.a.d(b.class)) {
                return;
            }
            try {
                t.t().execute(new Runnable() { // from class: p1.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c();
                    }
                });
            } catch (Exception e) {
                j0 j0Var = j0.a;
                j0.d0(b, e);
            }
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }

    public static final void c() {
        if (g2.a.d(b.class)) {
            return;
        }
        try {
            if (com.facebook.internal.b.f.h(t.l())) {
                return;
            }
            a.e();
            c = true;
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }

    @UiThread
    public static final void d(Activity activity) {
        if (g2.a.d(b.class)) {
            return;
        }
        try {
            p.g(activity, "activity");
            try {
                if (c && !d.d.c().isEmpty()) {
                    f.e.e(activity);
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            g2.a.b(th, b.class);
        }
    }

    public final void e() {
        String strF;
        if (g2.a.d(this)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            q qVarN = FetchedAppSettingsManager.n(t.m(), false);
            if (qVarN == null || (strF = qVarN.f()) == null) {
                return;
            }
            d.d.d(strF);
        } catch (Throwable th) {
            g2.a.b(th, this);
        }
    }
}
