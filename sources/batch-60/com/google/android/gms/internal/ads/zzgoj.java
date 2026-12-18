package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgoj {
    private final Map zza;
    private final Map zzb;

    public static zzgog zza() {
        return new zzgog(null);
    }

    public final Object zzb(zzgen zzgenVar, Class cls) throws GeneralSecurityException {
        zzgoh zzgohVar = new zzgoh(zzgenVar.getClass(), cls, null);
        Map map = this.zza;
        if (map.containsKey(zzgohVar)) {
            return ((zzgoe) map.get(zzgohVar)).zza(zzgenVar);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + zzgohVar.toString() + " available, see https://developers.google.com/tink/faq/registration_errors");
    }

    public final Object zzc(zzgmm zzgmmVar, zzgmv zzgmvVar, Class cls) throws GeneralSecurityException {
        Map map = this.zzb;
        if (!map.containsKey(cls)) {
            throw new GeneralSecurityException("No wrapper found for ".concat(cls.toString()));
        }
        zzgok zzgokVar = (zzgok) map.get(cls);
        return zzgokVar.zze(zzgmmVar, zzgmvVar, new zzgof(this, zzgokVar));
    }

    public /* synthetic */ zzgoj(zzgog zzgogVar, zzgoi zzgoiVar) {
        this.zza = new HashMap(zzgogVar.zza);
        this.zzb = new HashMap(zzgogVar.zzb);
    }
}
