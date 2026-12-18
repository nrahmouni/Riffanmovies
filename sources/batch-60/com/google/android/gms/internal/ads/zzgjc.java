package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgjc extends zzgfn {
    private final zzgjh zza;
    private final zzgwt zzb;
    private final zzgws zzc;
    private final Integer zzd;

    private zzgjc(zzgjh zzgjhVar, zzgwt zzgwtVar, zzgws zzgwsVar, Integer num) {
        this.zza = zzgjhVar;
        this.zzb = zzgwtVar;
        this.zzc = zzgwsVar;
        this.zzd = num;
    }

    @Override // com.google.android.gms.internal.ads.zzgfn, com.google.android.gms.internal.ads.zzgen
    public final /* synthetic */ zzgfa zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgfn
    public final zzgws zzb() {
        return this.zzc;
    }

    public final zzgjh zzd() {
        return this.zza;
    }

    public final zzgwt zze() {
        return this.zzb;
    }

    public final Integer zzf() {
        return this.zzd;
    }

    public static zzgjc zzc(zzgjh zzgjhVar, zzgwt zzgwtVar, Integer num) throws GeneralSecurityException {
        zzgws zzgwsVarZzb;
        zzgjg zzgjgVarZzc = zzgjhVar.zzc();
        zzgjg zzgjgVar = zzgjg.zzb;
        if (zzgjgVarZzc != zzgjgVar && num == null) {
            throw new GeneralSecurityException("For given Variant " + zzgjhVar.zzc().toString() + " the value of idRequirement must be non-null");
        }
        if (zzgjhVar.zzc() == zzgjgVar && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzgwtVar.zza() == 32) {
            if (zzgjhVar.zzc() == zzgjgVar) {
                zzgwsVarZzb = zzgnn.zza;
            } else if (zzgjhVar.zzc() == zzgjg.zza) {
                zzgwsVarZzb = zzgnn.zzb(num.intValue());
            } else {
                throw new IllegalStateException("Unknown Variant: ".concat(zzgjhVar.zzc().toString()));
            }
            return new zzgjc(zzgjhVar, zzgwtVar, zzgwsVarZzb, num);
        }
        throw new GeneralSecurityException("XAesGcmKey key must be constructed with key of length 32 bytes, not " + zzgwtVar.zza());
    }
}
