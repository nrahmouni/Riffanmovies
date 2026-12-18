package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
abstract class zzhfu implements zzhfy {
    private final Map zza;

    public final Map zza() {
        return this.zza;
    }

    public zzhfu(Map map) {
        this.zza = Collections.unmodifiableMap(map);
    }
}
