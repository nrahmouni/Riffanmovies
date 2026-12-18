package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgla implements zzgeh {
    private final zzgeh zza;
    private final byte[] zzb;

    public static zzgeh zzc(zzgeh zzgehVar, zzgws zzgwsVar) {
        return new zzgla(zzgehVar, zzgwsVar.zzd());
    }

    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        if (bArr3.length == 0) {
            return this.zza.zza(bArr, bArr2);
        }
        if (zzgox.zzc(bArr3, bArr)) {
            return this.zza.zza(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("wrong prefix");
    }

    private zzgla(zzgeh zzgehVar, byte[] bArr) {
        this.zza = zzgehVar;
        int length = bArr.length;
        if (length != 0 && length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.zzb = bArr;
    }

    public static zzgeh zzb(zzgmr zzgmrVar) throws GeneralSecurityException {
        byte[] bArrZzd;
        zzgol zzgolVarZzb = zzgmrVar.zzb(zzgem.zza());
        zzgeh zzgehVar = (zzgeh) zzgmd.zzc().zza(zzgolVarZzb.zzg(), zzgeh.class).zzc(zzgolVarZzb.zze());
        zzgut zzgutVarZzc = zzgolVarZzb.zzc();
        int iOrdinal = zzgutVarZzc.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw new GeneralSecurityException("unknown output prefix type ".concat(String.valueOf(zzgutVarZzc)));
                    }
                    bArrZzd = zzgnn.zza(zzgmrVar.zzd().intValue()).zzd();
                } else {
                    bArrZzd = zzgnn.zza.zzd();
                }
            } else {
                bArrZzd = zzgnn.zza(zzgmrVar.zzd().intValue()).zzd();
            }
        } else {
            bArrZzd = zzgnn.zzb(zzgmrVar.zzd().intValue()).zzd();
        }
        return new zzgla(zzgehVar, bArrZzd);
    }
}
