package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzzy extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public zzzy(Throwable th) {
        String strConcat;
        String simpleName = th.getClass().getSimpleName();
        if (th.getMessage() != null) {
            strConcat = ": ".concat(String.valueOf(th.getMessage()));
        } else {
            strConcat = "";
        }
        super("Unexpected " + simpleName + strConcat, th);
    }
}
