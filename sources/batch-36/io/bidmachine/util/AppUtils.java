package io.bidmachine.util;

import android.content.Context;
import android.security.NetworkSecurityPolicy;
import wh.p;

/* JADX INFO: compiled from: AppUtils.kt */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class AppUtils {
    public static final AppUtils INSTANCE = new AppUtils();

    private AppUtils() {
    }

    public static final String getAppName(Context context) {
        p.g(context, "context");
        return AppUtilsKt.getAppName(context);
    }

    public static final String getAppVersion(Context context) {
        p.g(context, "context");
        return AppUtilsKt.getAppVersion(context);
    }

    public static final boolean isDebuggable(Context context) {
        p.g(context, "context");
        return AppUtilsKt.isDebuggable(context);
    }

    public static final boolean canUseCleartextTraffic() {
        boolean z;
        Boolean boolAccess$isCleartextTrafficPermitted$p = AppUtilsKt.access$isCleartextTrafficPermitted$p();
        if (boolAccess$isCleartextTrafficPermitted$p != null) {
            return boolAccess$isCleartextTrafficPermitted$p.booleanValue();
        }
        if (NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
            z = true;
        } else {
            z = false;
        }
        AppUtilsKt.access$setCleartextTrafficPermitted$p(Boolean.valueOf(z));
        return z;
    }
}
