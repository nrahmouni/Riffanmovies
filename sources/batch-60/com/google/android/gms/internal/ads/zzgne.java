package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgne {
    private static final zzgne zza = new zzgne();
    private final Map zzb = new HashMap();

    public static zzgne zza() {
        return zza;
    }

    public final synchronized void zzb(zzgnd zzgndVar, Class cls) throws GeneralSecurityException {
        Map map = this.zzb;
        zzgnd zzgndVar2 = (zzgnd) map.get(cls);
        if (zzgndVar2 != null && !zzgndVar2.equals(zzgndVar)) {
            throw new GeneralSecurityException("Different key creator for parameters class already inserted");
        }
        map.put(cls, zzgndVar);
    }
}
