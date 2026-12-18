package com.fyber.inneractive.sdk.config;

import android.content.Context;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public abstract class N {
    public static void a(Context context, C0024w c0024w) {
        Throwable th;
        boolean zIsLimitAdTrackingEnabled;
        String id = null;
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            try {
                IAlog.e("limit ad tracking: %s", new Object[]{Boolean.valueOf(zIsLimitAdTrackingEnabled)});
                if (zIsLimitAdTrackingEnabled) {
                    IAlog.e("user has opt out of Ads Personalization. not accessing Advertising ID.", new Object[0]);
                } else {
                    id = advertisingIdInfo.getId();
                    IAlog.e("advertising id: %s", new Object[]{id});
                }
            } catch (Throwable th2) {
                th = th2;
                IAlog.e("Handled Exception:", new Object[0]);
                IAlog.e(com.fyber.inneractive.sdk.util.t.a(th), new Object[0]);
                IAlog.c("Advertising ID is not available. Please add Google Play Services library to improve your ad targeting.", new Object[0]);
            }
        } catch (Throwable th3) {
            th = th3;
            zIsLimitAdTrackingEnabled = false;
        }
        synchronized (c0024w) {
            C0023v c0023v = c0024w.b;
            c0023v.a = id;
            c0023v.b = zIsLimitAdTrackingEnabled;
            c0023v.c = false;
        }
    }
}
