package u1;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import androidx.annotation.RestrictTo;
import com.facebook.internal.FeatureManager;
import fi.b0;
import java.util.concurrent.atomic.AtomicBoolean;
import o1.t;
import wh.p;

/* JADX INFO: compiled from: InAppPurchaseManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class k {
    public static final k a = new k();
    public static final AtomicBoolean b = new AtomicBoolean(false);

    public static final void a() {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            b.set(true);
            b();
        } catch (Throwable th2) {
            g2.a.b(th2, k.class);
        }
    }

    public static final void b() {
        if (g2.a.d(k.class)) {
            return;
        }
        try {
            if (b.get()) {
                if (a.c()) {
                    FeatureManager featureManager = FeatureManager.a;
                    if (FeatureManager.g(FeatureManager.Feature.IapLoggingLib2)) {
                        f fVar = f.a;
                        f.d(t.l());
                        return;
                    }
                }
                a.g();
            }
        } catch (Throwable th2) {
            g2.a.b(th2, k.class);
        }
    }

    public final boolean c() {
        if (g2.a.d(this)) {
            return false;
        }
        try {
            Context contextL = t.l();
            ApplicationInfo applicationInfo = contextL.getPackageManager().getApplicationInfo(contextL.getPackageName(), 128);
            p.f(applicationInfo, "context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)");
            String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
            if (string == null || Integer.parseInt((String) b0.K0(string, new String[]{"."}, false, 3, 2, null).get(0)) < 2) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        } catch (Throwable th2) {
            g2.a.b(th2, this);
            return false;
        }
    }
}
