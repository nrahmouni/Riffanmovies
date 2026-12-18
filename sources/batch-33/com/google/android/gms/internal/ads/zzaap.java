package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzaap {
    public final /* synthetic */ zzaar zza;
    private zzz zzb;

    public /* synthetic */ zzaap(zzaar zzaarVar, zzaaq zzaaqVar) {
        this.zza = zzaarVar;
    }

    public final void zza(final zzcd zzcdVar) {
        zzx zzxVar = new zzx();
        zzxVar.zzam(zzcdVar.zzb);
        zzxVar.zzQ(zzcdVar.zzc);
        zzxVar.zzah("video/raw");
        this.zzb = zzxVar.zzan();
        this.zza.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaao
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza.zzg.zzd(zzcdVar);
            }
        });
    }

    public final void zzb(long j, long j2, boolean z) {
        if (z) {
            zzaar zzaarVar = this.zza;
            if (zzaarVar.zzd != null) {
                zzaarVar.zzh.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaam
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zza.zzg.zza();
                    }
                });
            }
        }
        zzz zzzVarZzan = this.zzb;
        if (zzzVarZzan == null) {
            zzzVarZzan = new zzx().zzan();
        }
        zzz zzzVar = zzzVarZzan;
        zzaar zzaarVar2 = this.zza;
        zzaarVar2.zzi.zzcT(j2, j, zzzVar, null);
        ((zzacl) zzaarVar2.zzc.remove()).zza(j);
    }
}
