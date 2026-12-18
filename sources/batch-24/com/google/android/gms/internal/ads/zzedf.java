package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzedf implements zzede {

    @VisibleForTesting
    public final zzede zza;
    private final zzfut zzb;

    public zzedf(zzede zzedeVar, zzfut zzfutVar) {
        this.zza = zzedeVar;
        this.zzb = zzfutVar;
    }

    @Override // com.google.android.gms.internal.ads.zzede
    public final o5.i zza(zzfcf zzfcfVar, zzfbt zzfbtVar) {
        return zzgdb.zzm(this.zza.zza(zzfcfVar, zzfbtVar), this.zzb, zzcad.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzede
    public final boolean zzb(zzfcf zzfcfVar, zzfbt zzfbtVar) {
        return this.zza.zzb(zzfcfVar, zzfbtVar);
    }
}
