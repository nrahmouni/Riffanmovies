package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzaaw implements zzacl {
    public final /* synthetic */ zztf zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ zzaba zzd;

    public zzaaw(zzaba zzabaVar, zztf zztfVar, int i, long j) {
        this.zza = zztfVar;
        this.zzb = i;
        this.zzc = j;
        this.zzd = zzabaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzacl
    public final void zza(long j) {
        this.zzd.zzaj(this.zza, this.zzb, this.zzc, j);
    }

    @Override // com.google.android.gms.internal.ads.zzacl
    public final void zzb() {
        this.zzd.zzap(this.zza, this.zzb, this.zzc);
    }
}
