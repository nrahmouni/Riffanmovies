package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzgih extends zzgfn {
    private final zzgim zza;
    private final zzgws zzb;
    private final Integer zzc;

    private zzgih(zzgim zzgimVar, zzgws zzgwsVar, Integer num) {
        this.zza = zzgimVar;
        this.zzb = zzgwsVar;
        this.zzc = num;
    }

    public final /* synthetic */ zzgfa zza() {
        return this.zza;
    }

    public final zzgws zzb() {
        return this.zzb;
    }

    public final zzgim zzd() {
        return this.zza;
    }

    public final Integer zze() {
        return this.zzc;
    }

    public static zzgih zzc(zzgim zzgimVar, Integer num) throws GeneralSecurityException {
        zzgws zzgwsVarZzb;
        if (zzgimVar.zzc() == zzgik.zzb) {
            if (num == null) {
                zzgwsVarZzb = zzgnn.zza;
            } else {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
        } else if (zzgimVar.zzc() == zzgik.zza) {
            if (num != null) {
                zzgwsVarZzb = zzgnn.zzb(num.intValue());
            } else {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
        } else {
            throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(zzgimVar.zzc())));
        }
        return new zzgih(zzgimVar, zzgwsVarZzb, num);
    }
}
