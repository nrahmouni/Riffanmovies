package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgeq {
    public static final zzgfa zza(zzgfa zzgfaVar) throws GeneralSecurityException {
        return zzgfaVar != null ? zzgfaVar : zzgfc.zza(zzb(null).zzaV());
    }

    public static final zzgtt zzb(zzgfa zzgfaVar) {
        try {
            return ((zzgom) zzgnm.zzc().zze(null, zzgom.class)).zzc();
        } catch (GeneralSecurityException e) {
            throw new zzgow("Parsing parameters failed in getProto(). You probably want to call some Tink register function for ".concat("null"), e);
        }
    }
}
