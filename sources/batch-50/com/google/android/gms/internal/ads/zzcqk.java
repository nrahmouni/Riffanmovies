package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcqk implements zzcxf, zzazb, zzdaq {
    private final zzfbt zza;
    private final zzcwj zzb;
    private final zzcxo zzc;
    private final zzcyf zzf;
    private final AtomicBoolean zzd = new AtomicBoolean();
    private final AtomicBoolean zze = new AtomicBoolean();
    private final AtomicBoolean zzg = new AtomicBoolean();

    public final void zzdp() {
    }

    @Override // com.google.android.gms.internal.ads.zzcxf
    public final synchronized void zzt() {
        int i = this.zza.zze;
        if (i == 1 || i == 4) {
            return;
        }
        zzd();
    }

    private final void zzd() {
        if (this.zzd.compareAndSet(false, true)) {
            this.zzb.zza();
        }
    }

    public final void zzdq() {
        if (this.zza.zze == 4) {
            zzd();
        }
    }

    public final void zzdr(zzaza zzazaVar) {
        int i = this.zza.zze;
        if (i == 1) {
            if (zzazaVar.zzj) {
                zzd();
            }
        } else if (i == 4 && zzazaVar.zzj && this.zzg.compareAndSet(false, true)) {
            this.zzf.zza();
        }
        if (zzazaVar.zzj && this.zze.compareAndSet(false, true)) {
            this.zzc.zza();
        }
    }

    public zzcqk(zzfbt zzfbtVar, zzcwj zzcwjVar, zzcxo zzcxoVar, zzcyf zzcyfVar) {
        this.zza = zzfbtVar;
        this.zzb = zzcwjVar;
        this.zzc = zzcxoVar;
        this.zzf = zzcyfVar;
    }
}
