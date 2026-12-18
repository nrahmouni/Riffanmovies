package d2;

import androidx.annotation.RestrictTo;
import com.facebook.internal.FeatureManager;
import o1.t;

/* JADX INFO: compiled from: InstrumentManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f {
    public static final f a = new f();

    public static final void e(boolean z) {
        if (z) {
            f2.c.b.c();
            FeatureManager featureManager = FeatureManager.a;
            if (FeatureManager.g(FeatureManager.Feature.CrashShield)) {
                b.b();
                g2.a.a();
            }
            if (FeatureManager.g(FeatureManager.Feature.ThreadCheck)) {
                i2.a.a();
            }
        }
    }

    public static final void f(boolean z) {
        if (z) {
            h2.e.d();
        }
    }

    public static final void g(boolean z) {
        if (z) {
            e2.e.c();
        }
    }

    public static final void d() {
        if (!t.p()) {
            return;
        }
        FeatureManager featureManager = FeatureManager.a;
        FeatureManager.a(FeatureManager.Feature.CrashReport, new FeatureManager.a() { // from class: d2.c
            public final void a(boolean z) {
                f.e(z);
            }
        });
        FeatureManager.a(FeatureManager.Feature.ErrorReport, new FeatureManager.a() { // from class: d2.d
            public final void a(boolean z) {
                f.f(z);
            }
        });
        FeatureManager.a(FeatureManager.Feature.AnrReport, new FeatureManager.a() { // from class: d2.e
            public final void a(boolean z) {
                f.g(z);
            }
        });
    }
}
