package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgys implements zzgyj {
    public final int zza;
    public final zzhby zzb;
    public final boolean zzc;
    public final boolean zzd;

    public zzgys(zzgza zzgzaVar, int i, zzhby zzhbyVar, boolean z, boolean z2) {
        this.zza = i;
        this.zzb = zzhbyVar;
        this.zzc = z;
        this.zzd = z2;
    }

    @Override // com.google.android.gms.internal.ads.zzgyj
    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgyj
    public final zzhby zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgyj
    public final boolean zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgyj
    public final boolean zze() {
        return this.zzc;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.zza - ((zzgys) obj).zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgyj
    public final zzhbz zzc() {
        return this.zzb.zza();
    }
}
