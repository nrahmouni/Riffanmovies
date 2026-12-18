package com.safedk.android.analytics.brandsafety;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.AppLovinBridge;
import com.safedk.android.analytics.reporters.CrashReporter;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class g implements AppLovinCommunicatorPublisher {
    private static final String a = "BrandSafetyReporter";
    private static final ExecutorService b = Executors.newSingleThreadExecutor();
    private static g c = null;

    private g() {
        d();
    }

    public static g a() {
        if (c == null) {
            c = new g();
        }
        return c;
    }

    private void d() {
        com.safedk.android.analytics.b bVar = new com.safedk.android.analytics.b() { // from class: com.safedk.android.analytics.brandsafety.g.1
            public void a(String str, Bundle bundle) {
                Logger.d(g.a, "Response received, response=" + bundle.toString());
            }
        };
        AppLovinBridge.registerListener("v1/image_uploaded", bVar);
        AppLovinBridge.registerListener("v1/resolved", bVar);
    }

    public static void a(final Bundle bundle) {
        Logger.d(a, "report image uploaded to server started");
        try {
            b.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.g.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bundle != null) {
                            if (bundle.size() > 0) {
                                Logger.d(g.a, "Starting image upload report event.");
                                AppLovinBridge.reportImageUploadEvent(bundle, g.c);
                                String string = bundle.getString(c.i);
                                c cVarH = b.h(string);
                                if (cVarH != null) {
                                    for (l lVar : cVarH.g()) {
                                        if (string.contains(lVar.a)) {
                                            g.b(lVar, cVarH.p);
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Logger.d(g.a, "Data argument is null, which means that the upload failed or that the validation check has failed. Nothing to report to the server.");
                    } catch (Throwable th) {
                        Logger.e(g.a, "Caught exception while creating json data", th);
                        new CrashReporter().caughtException(th);
                    }
                }
            });
        } catch (Throwable th) {
            Logger.e(a, "failed during reportImageUploadedToServer. data: " + bundle.toString(), th);
            new CrashReporter().caughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(l lVar, BrandSafetyUtils.AdType adType) {
        if (lVar != null) {
            a aVarA = SafeDK.getInstance().a(adType);
            if (aVarA != null) {
                Logger.d(a, "Executing image cleanup request");
                aVarA.b(lVar);
            } else {
                Logger.d(a, "Upload: finder not found for image cleanup request");
            }
        }
    }

    public static void b(final Bundle bundle) {
        try {
            b.execute(new Runnable() { // from class: com.safedk.android.analytics.brandsafety.g.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bundle != null) {
                            if (bundle.size() > 0) {
                                Logger.d(g.a, "Starting url resolution report event.");
                                AppLovinBridge.reportClickUrlResolvedEvent(bundle, g.c);
                            }
                        } else {
                            Logger.d(g.a, "Data argument is null, which means reporting a resolved click url is not possible. ");
                        }
                    } catch (Throwable th) {
                        Logger.e(g.a, "Caught exception while creating json data", th);
                        new CrashReporter().caughtException(th);
                    }
                }
            });
        } catch (Throwable th) {
            Logger.e(a, "failed during reportImageUploadedToServer. data: " + bundle.toString(), th);
            new CrashReporter().caughtException(th);
        }
    }

    public String b() {
        return "SafeDK";
    }
}
