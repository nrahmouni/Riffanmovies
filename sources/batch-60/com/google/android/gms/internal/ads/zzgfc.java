package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgfc {
    public static byte[] zzb(zzgfa zzgfaVar) throws GeneralSecurityException {
        return ((zzgom) zzgnm.zzc().zze(zzgfaVar, zzgom.class)).zzc().zzaV();
    }

    public static zzgfa zza(byte[] bArr) throws GeneralSecurityException {
        try {
            zzgtt zzgttVarZzf = zzgtt.zzf(bArr, zzgyf.zza());
            zzgnm zzgnmVarZzc = zzgnm.zzc();
            zzgom zzgomVarZza = zzgom.zza(zzgttVarZzf);
            if (!zzgnmVarZzc.zzk(zzgomVarZza)) {
                return new zzgms(zzgomVarZza);
            }
            return zzgnmVarZzc.zzb(zzgomVarZza);
        } catch (IOException e) {
            throw new GeneralSecurityException("Failed to parse proto", e);
        }
    }
}
