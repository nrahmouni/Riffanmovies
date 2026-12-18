package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzghz extends zzgfn {
    private final zzgib zza;
    private final zzgws zzb;
    private final Integer zzc;

    private zzghz(zzgib zzgibVar, zzgws zzgwsVar, Integer num) {
        this.zza = zzgibVar;
        this.zzb = zzgwsVar;
        this.zzc = num;
    }

    @Override // com.google.android.gms.internal.ads.zzgfn, com.google.android.gms.internal.ads.zzgen
    public final /* synthetic */ zzgfa zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgfn
    public final zzgws zzb() {
        return this.zzb;
    }

    public final zzgib zzd() {
        return this.zza;
    }

    public final Integer zze() {
        return this.zzc;
    }

    public static zzghz zzc(zzgib zzgibVar, Integer num) throws GeneralSecurityException {
        zzgws zzgwsVarZzb;
        if (zzgibVar.zzb() == zzgia.zza) {
            if (num != null) {
                zzgwsVarZzb = zzgws.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
            } else {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
        } else if (zzgibVar.zzb() == zzgia.zzb) {
            if (num == null) {
                zzgwsVarZzb = zzgws.zzb(new byte[0]);
            } else {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
        } else {
            throw new GeneralSecurityException("Unknown Variant: ".concat(zzgibVar.zzb().toString()));
        }
        return new zzghz(zzgibVar, zzgwsVarZzb, num);
    }
}
