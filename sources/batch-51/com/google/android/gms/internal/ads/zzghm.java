package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzghm extends zzgfn {
    private final zzghr zza;
    private final zzgwt zzb;
    private final zzgws zzc;
    private final Integer zzd;

    private zzghm(zzghr zzghrVar, zzgwt zzgwtVar, zzgws zzgwsVar, Integer num) {
        this.zza = zzghrVar;
        this.zzb = zzgwtVar;
        this.zzc = zzgwsVar;
        this.zzd = num;
    }

    public final /* synthetic */ zzgfa zza() {
        return this.zza;
    }

    public final zzgws zzb() {
        return this.zzc;
    }

    public final zzghr zzd() {
        return this.zza;
    }

    public final zzgwt zze() {
        return this.zzb;
    }

    public final Integer zzf() {
        return this.zzd;
    }

    public static zzghm zzc(zzghq zzghqVar, zzgwt zzgwtVar, Integer num) throws GeneralSecurityException {
        zzgws zzgwsVarZzb;
        zzghq zzghqVar2 = zzghq.zzc;
        if (zzghqVar != zzghqVar2 && num == null) {
            throw new GeneralSecurityException("For given Variant " + zzghqVar.toString() + " the value of idRequirement must be non-null");
        }
        if (zzghqVar == zzghqVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzgwtVar.zza() != 32) {
            throw new GeneralSecurityException("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + zzgwtVar.zza());
        }
        zzghr zzghrVarZzc = zzghr.zzc(zzghqVar);
        if (zzghrVarZzc.zzb() == zzghqVar2) {
            zzgwsVarZzb = zzgnn.zza;
        } else if (zzghrVarZzc.zzb() == zzghq.zzb) {
            zzgwsVarZzb = zzgnn.zza(num.intValue());
        } else {
            if (zzghrVarZzc.zzb() != zzghq.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzghrVarZzc.zzb().toString()));
            }
            zzgwsVarZzb = zzgnn.zzb(num.intValue());
        }
        return new zzghm(zzghrVarZzc, zzgwtVar, zzgwsVarZzb, num);
    }
}
