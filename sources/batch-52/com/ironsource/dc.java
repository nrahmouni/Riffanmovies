package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
class dc {
    public static final String a = "ironbeast";
    public static final String b = "outcome";
    public static final int c = 3;
    public static final int d = 2;
    public static final int e = 0;

    public static e a(String str, int i) {
        if (a.equals(str)) {
            return new ok(i);
        }
        if (b.equals(str)) {
            return new ap(i);
        }
        if (i == 2) {
            return new ok(i);
        }
        if (i == 3) {
            return new ap(i);
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NATIVE, "EventsFormatterFactory failed to instantiate a formatter (type: " + str + ", adUnit: " + i + ")", 2);
        return null;
    }
}
