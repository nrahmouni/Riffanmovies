package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfez {
    private final long zza;
    private long zzc;
    private final zzfey zzb = new zzfey();
    private int zzd = 0;
    private int zze = 0;
    private int zzf = 0;

    public final int zza() {
        return this.zzd;
    }

    public final long zzb() {
        return this.zza;
    }

    public final long zzc() {
        return this.zzc;
    }

    public final void zzg() {
        this.zzf++;
        this.zzb.zzb++;
    }

    public final void zzh() {
        this.zze++;
        this.zzb.zza = true;
    }

    public final zzfey zzd() {
        zzfey zzfeyVar = this.zzb;
        zzfey zzfeyVarClone = zzfeyVar.clone();
        zzfeyVar.zza = false;
        zzfeyVar.zzb = 0;
        return zzfeyVarClone;
    }

    public final String zze() {
        return "Created: " + this.zza + " Last accessed: " + this.zzc + " Accesses: " + this.zzd + "\nEntries retrieved: Valid: " + this.zze + " Stale: " + this.zzf;
    }

    public zzfez() {
        long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
        this.zza = jCurrentTimeMillis;
        this.zzc = jCurrentTimeMillis;
    }

    public final void zzf() {
        this.zzc = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
        this.zzd++;
    }
}
