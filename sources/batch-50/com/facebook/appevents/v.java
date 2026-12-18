package com.facebook.appevents;

import androidx.annotation.RestrictTo;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.internal.FeatureManager;
import com.facebook.internal.FetchedAppSettingsManager;

/* JADX INFO: compiled from: AppEventsManager.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class v {
    public static final v a = new v();

    /* JADX INFO: compiled from: AppEventsManager.kt */
    public static final class a implements FetchedAppSettingsManager.a {
        @Override // com.facebook.internal.FetchedAppSettingsManager.a
        public void onError() {
        }

        public static final void h(boolean z) {
            if (z) {
                p1.b.b();
            }
        }

        public static final void i(boolean z) {
            if (z) {
                z1.a.a();
            }
        }

        public static final void j(boolean z) {
            if (z) {
                ModelManager.f();
            }
        }

        public static final void k(boolean z) {
            if (z) {
                t1.a.a();
            }
        }

        public static final void l(boolean z) {
            if (z) {
                u1.k.a();
            }
        }

        public static final void m(boolean z) {
            if (z) {
                q1.b.b();
            }
        }

        @Override // com.facebook.internal.FetchedAppSettingsManager.a
        public void a(com.facebook.internal.q qVar) {
            FeatureManager featureManager = FeatureManager.a;
            FeatureManager.a(FeatureManager.Feature.AAM, new p());
            FeatureManager.a(FeatureManager.Feature.RestrictiveDataFiltering, new q());
            FeatureManager.a(FeatureManager.Feature.PrivacyProtection, new r());
            FeatureManager.a(FeatureManager.Feature.EventDeactivation, new s());
            FeatureManager.a(FeatureManager.Feature.IapLogging, new t());
            FeatureManager.a(FeatureManager.Feature.CloudBridge, new u());
        }
    }

    public static final void a() {
        if (g2.a.d(v.class)) {
            return;
        }
        try {
            FetchedAppSettingsManager fetchedAppSettingsManager = FetchedAppSettingsManager.a;
            FetchedAppSettingsManager.d(new a());
        } catch (Throwable th) {
            g2.a.b(th, v.class);
        }
    }
}
