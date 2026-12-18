package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgey {
    private static final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public static zzgex zza(String str) throws GeneralSecurityException {
        for (zzgex zzgexVar : zza) {
            if (zzgexVar.zza()) {
                return zzgexVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
