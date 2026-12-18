package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.os.Bundle;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.creatives.AdNetworkConfiguration;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.infos.CreativeInfo;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public class q extends BannerFinder {
    public q(int i) {
        super(BrandSafetyUtils.AdType.b, Arrays.asList("MREC"), "MrecFinder", i);
    }

    @Override // com.safedk.android.analytics.brandsafety.b
    protected c a(String str, String str2, String str3, BrandSafetyUtils.ScreenShotOrientation screenShotOrientation, String str4, String str5) {
        return new r(str, str2, str3, screenShotOrientation, str4, str5);
    }

    protected e a(Activity activity, String str, int i, String str2, Bundle bundle, String str3) {
        r rVar = new r(a(com.safedk.android.internal.b.getInstance().getForegroundActivity()), str, i, str2, bundle, str3);
        rVar.af = new WeakReference<>(activity);
        return rVar;
    }

    protected boolean g(String str, String str2) {
        boolean zA = CreativeInfoManager.a(str2, AdNetworkConfiguration.n, false);
        String strA = CreativeInfoManager.a(str2, AdNetworkConfiguration.L, null);
        Logger.d(this.a, "sdk " + str2 + ": config item SUPPORTS_MREC_IMPRESSION_TRACKING is " + zA + ", config item AD_NETWORK_TO_IGNORE is " + strA + ", isOnUiThread = " + com.safedk.android.utils.k.c());
        if (zA && !str.equals(strA)) {
            return true;
        }
        Logger.d(this.a, "MREC tracking is not supported for this ad network (" + str + ")");
        return false;
    }

    protected boolean a(e eVar) {
        if (eVar == null) {
            return false;
        }
        if (!SafeDK.getInstance().I()) {
            CreativeInfo creativeInfoI = eVar.i();
            if (creativeInfoI == null) {
                Logger.d(this.a, "don't take screenshot, no creative info yet");
                return false;
            }
            if ("MREC".equals(creativeInfoI.I())) {
                boolean zA = CreativeInfoManager.a(eVar.v, AdNetworkConfiguration.R, false);
                if (creativeInfoI.ah() && !zA) {
                    Logger.d(this.a, "don't take screenshot, multi ad, sdk: " + eVar.v);
                    return false;
                }
                if (j(eVar.c())) {
                    if (!creativeInfoI.v()) {
                        Logger.d(this.a, "take screenshot, MREC ad is not a video ad");
                        return true;
                    }
                    if (eVar.H) {
                        Logger.d(this.a, "take screenshot, MREC video ad finished playing or sdk configured to take screenshots throughout the impression. ");
                        return true;
                    }
                    Logger.d(this.a, "don't take screenshot, MREC video hasn't finished playing yet, waiting for video completed event");
                    return false;
                }
                Logger.d(this.a, "take screenshot, sdk " + eVar.c() + " Mrec EOV is not supported");
                return true;
            }
            Logger.d(this.a, "take screenshot, MREC ad, take screenshot");
            return true;
        }
        Logger.d(this.a, "take screenshot, SafeDK Config item 'AlwaysTakeScreenshot' is true");
        return true;
    }

    protected boolean j(String str) {
        boolean zA = CreativeInfoManager.a(str, AdNetworkConfiguration.T, false);
        Logger.d(this.a, "take screenshot, supports Mrec EOV value is " + zA);
        return zA;
    }

    @Override // com.safedk.android.analytics.brandsafety.a
    public void a(String str, String str2, boolean z) {
        synchronized (BannerFinder.class) {
            Logger.d(this.a, "on video completed - keys : " + I.keySet() + ", isOnUiThread = " + com.safedk.android.utils.k.c());
            for (e eVar : I.values()) {
                if (eVar.K != null && eVar.K.equals(str2)) {
                    if (z) {
                        eVar.a("vie", new ImpressionLog.a[0]);
                    } else {
                        eVar.a("vib", new ImpressionLog.a("org", "webview"));
                    }
                    CreativeInfo creativeInfoI = eVar.i();
                    Logger.d(this.a, "on video completed - view address: " + str2 + ", ad format: " + (creativeInfoI != null ? creativeInfoI.I() : null) + ", video completed: " + z + ", current value: " + eVar.H);
                    if (creativeInfoI == null) {
                        break;
                    }
                    if (creativeInfoI.I() == null) {
                        Logger.d(this.a, "on video completed - setting CI ad format, based on view address match");
                        creativeInfoI.p("MREC");
                    }
                    if (!eVar.H && z) {
                        b(eVar);
                        if (!creativeInfoI.v()) {
                            Logger.d(this.a, "on video completed - setting CI as video ad");
                            creativeInfoI.d(true);
                        }
                        Logger.d(this.a, "on video completed - setting to: " + z);
                        eVar.H = true;
                        eVar.a("vie", new ImpressionLog.a[0]);
                        if (j(eVar.c())) {
                            if (eVar.am == null) {
                                break;
                            }
                            Logger.d(this.a, "on video completed - impressionHandlerTask = " + eVar.am + ", taskFuture = " + eVar.am.d);
                            if (eVar.am.d != null) {
                                Logger.d(this.a, "on video completed - cancelling existing taskFuture " + eVar.am.d);
                                eVar.am.d.cancel(false);
                                eVar.am.d = null;
                            }
                            int iW = SafeDK.getInstance().W() * 1000;
                            Logger.d(this.a, "on video completed - start taking screenshots for view: " + ((eVar.am.b == null || eVar.am.b.get() == null) ? "null" : eVar.am.b.get()) + ", samplingInterval = " + iW);
                            eVar.am.d = this.D.scheduleAtFixedRate(eVar.am, 500L, iW, TimeUnit.MILLISECONDS);
                            break;
                        }
                        Logger.d(this.a, "on video completed - Info impressionHandlerTask is null : " + eVar);
                        break;
                    }
                    if (!z) {
                        eVar.H = false;
                        eVar.a("vib", new ImpressionLog.a[0]);
                        break;
                    }
                    break;
                }
            }
        }
    }

    private void b(e eVar) {
        if (!eVar.H && !eVar.I) {
            Logger.d(this.a, "Video is marked as completed, clearing any images taken previously, isOnUiThread = " + com.safedk.android.utils.k.c());
            for (l lVar : eVar.g()) {
                if (lVar.c() != null && eVar.K.equals(lVar.c().af())) {
                    a(lVar);
                }
            }
            eVar.I = true;
            return;
        }
        Logger.d(this.a, "avoid clearing any images taken previously: onVideoCompletedEventHasBeenTriggered=" + eVar.H + ", impressionScreenshotsRemoved=" + eVar.I);
    }
}
