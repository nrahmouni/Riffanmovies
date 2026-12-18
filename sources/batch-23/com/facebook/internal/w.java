package com.facebook.internal;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;

/* JADX INFO: compiled from: InstallReferrerUtil.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class w {
    public static final w a = new w();

    /* JADX INFO: compiled from: InstallReferrerUtil.kt */
    public interface a {
        void a(String str);
    }

    /* JADX INFO: compiled from: InstallReferrerUtil.kt */
    public static final class b implements InstallReferrerStateListener {
        public final /* synthetic */ InstallReferrerClient a;
        public final /* synthetic */ a b;

        public void onInstallReferrerServiceDisconnected() {
        }

        public b(InstallReferrerClient installReferrerClient, a aVar) {
            this.a = installReferrerClient;
            this.b = aVar;
        }

        public void onInstallReferrerSetupFinished(int i) {
            if (g2.a.d(this)) {
                return;
            }
            try {
                if (i != 0) {
                    if (i == 2) {
                        w.a.e();
                        return;
                    }
                    return;
                }
                try {
                    ReferrerDetails installReferrer = this.a.getInstallReferrer();
                    wh.p.f(installReferrer, "{\n                      referrerClient.installReferrer\n                    }");
                    String installReferrer2 = installReferrer.getInstallReferrer();
                    if (installReferrer2 != null && (fi.b0.U(installReferrer2, "fb", false, 2, null) || fi.b0.U(installReferrer2, "facebook", false, 2, null))) {
                        this.b.a(installReferrer2);
                    }
                    w.a.e();
                } catch (RemoteException unused) {
                }
            } catch (Throwable th) {
                g2.a.b(th, this);
            }
        }
    }

    public static final void d(a aVar) {
        wh.p.g(aVar, "callback");
        w wVar = a;
        if (wVar.b()) {
            return;
        }
        wVar.c(aVar);
    }

    public final boolean b() {
        return o1.t.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    public final void c(a aVar) {
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(o1.t.l()).build();
        try {
            installReferrerClientBuild.startConnection(new b(installReferrerClientBuild, aVar));
        } catch (Exception unused) {
        }
    }

    public final void e() {
        o1.t.l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }
}
