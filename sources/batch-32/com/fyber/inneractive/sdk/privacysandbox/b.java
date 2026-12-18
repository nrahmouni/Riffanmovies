package com.fyber.inneractive.sdk.privacysandbox;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.view.MotionEvent;
import androidx.core.content.c;
import androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class b {
    public final Context a;

    public final void a(String str, MotionEvent motionEvent) {
        Context context = this.a;
        MeasurementManagerFutures measurementManagerFuturesFrom = MeasurementManagerFutures.from(context.getApplicationContext());
        if (measurementManagerFuturesFrom == null) {
            IAlog.f("MeasurementManager required", new Object[0]);
        } else {
            measurementManagerFuturesFrom.registerSourceAsync(Uri.parse(str), motionEvent).addListener(new a(str), c.a(context));
        }
    }

    public b(Context context) {
        this.a = context.getApplicationContext();
    }

    public static b a(Context context) {
        ClassLoader classLoader;
        if (Build.VERSION.SDK_INT < 30) {
            return null;
        }
        int extensionVersion = SdkExtensions.getExtensionVersion(1000000);
        IAlog.c("Ad services version: %d", new Object[]{Integer.valueOf(extensionVersion)});
        if (extensionVersion < 4 || !o.a("android.permission.ACCESS_ADSERVICES_ATTRIBUTION") || (classLoader = context.getClass().getClassLoader()) == null) {
            return null;
        }
        try {
            if (classLoader.loadClass("androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures") != null) {
                return new b(context);
            }
            return null;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
