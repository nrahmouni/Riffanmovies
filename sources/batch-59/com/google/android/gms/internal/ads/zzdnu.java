package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdnu extends zzdne implements zzddw {
    private zzddw zza;

    public final synchronized void zzdf() {
        zzddw zzddwVar = this.zza;
        if (zzddwVar != null) {
            zzddwVar.zzdf();
        }
    }

    public final synchronized void zzi(com.google.android.gms.ads.internal.client.zza zzaVar, zzbit zzbitVar, com.google.android.gms.ads.internal.overlay.zzr zzrVar, zzbiv zzbivVar, com.google.android.gms.ads.internal.overlay.zzad zzadVar, zzddw zzddwVar) {
        super.zzh(zzaVar, zzbitVar, zzrVar, zzbivVar, zzadVar);
        this.zza = zzddwVar;
    }

    public final synchronized void zzu() {
        zzddw zzddwVar = this.zza;
        if (zzddwVar != null) {
            zzddwVar.zzu();
        }
    }
}
