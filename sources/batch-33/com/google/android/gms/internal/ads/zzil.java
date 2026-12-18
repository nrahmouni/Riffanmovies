package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzil implements zzlb {
    private final zzml zza;
    private final zzik zzb;

    @Nullable
    private zzma zzc;

    @Nullable
    private zzlb zzd;
    private boolean zze = true;
    private boolean zzf;

    public final zzbb zzc() {
        zzlb zzlbVar = this.zzd;
        return zzlbVar != null ? zzlbVar.zzc() : this.zza.zzc();
    }

    public final void zzd(zzma zzmaVar) {
        if (zzmaVar == this.zzc) {
            this.zzd = null;
            this.zzc = null;
            this.zze = true;
        }
    }

    public final void zzh() {
        this.zzf = true;
        this.zza.zzd();
    }

    public final void zzi() {
        this.zzf = false;
        this.zza.zze();
    }

    public final long zza() {
        if (this.zze) {
            return this.zza.zza();
        }
        zzlb zzlbVar = this.zzd;
        zzlbVar.getClass();
        return zzlbVar.zza();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060 */
    public final long zzb(boolean z) {
        zzml zzmlVar;
        zzbb zzbbVarZzc;
        zzma zzmaVar = this.zzc;
        if (zzmaVar == null || zzmaVar.zzW() || ((z && this.zzc.zzcU() != 2) || (!this.zzc.zzX() && (z || this.zzc.zzQ())))) {
            this.zze = true;
            if (this.zzf) {
                this.zza.zzd();
            }
        } else {
            zzlb zzlbVar = this.zzd;
            zzlbVar.getClass();
            long jZza = zzlbVar.zza();
            if (this.zze) {
                zzml zzmlVar2 = this.zza;
                if (jZza < zzmlVar2.zza()) {
                    zzmlVar2.zze();
                } else {
                    this.zze = false;
                    if (this.zzf) {
                        zzmlVar2.zzd();
                    }
                    zzmlVar = this.zza;
                    zzmlVar.zzb(jZza);
                    zzbbVarZzc = zzlbVar.zzc();
                    if (!zzbbVarZzc.equals(zzmlVar.zzc())) {
                        zzmlVar.zzg(zzbbVarZzc);
                        this.zzb.zzc(zzbbVarZzc);
                    }
                }
            } else {
                zzmlVar = this.zza;
                zzmlVar.zzb(jZza);
                zzbbVarZzc = zzlbVar.zzc();
                if (!zzbbVarZzc.equals(zzmlVar.zzc())) {
                    zzmlVar.zzg(zzbbVarZzc);
                    this.zzb.zzc(zzbbVarZzc);
                }
            }
        }
        return zza();
    }

    public final void zzf(long j) {
        this.zza.zzb(j);
    }

    public final void zzg(zzbb zzbbVar) {
        zzlb zzlbVar = this.zzd;
        if (zzlbVar != null) {
            zzlbVar.zzg(zzbbVar);
            zzbbVar = this.zzd.zzc();
        }
        this.zza.zzg(zzbbVar);
    }

    public final boolean zzj() {
        if (this.zze) {
            return false;
        }
        zzlb zzlbVar = this.zzd;
        zzlbVar.getClass();
        return zzlbVar.zzj();
    }

    public zzil(zzik zzikVar, zzdj zzdjVar) {
        this.zzb = zzikVar;
        this.zza = new zzml(zzdjVar);
    }

    public final void zze(zzma zzmaVar) throws zzin {
        zzlb zzlbVar;
        zzlb zzlbVarZzl = zzmaVar.zzl();
        if (zzlbVarZzl != null && zzlbVarZzl != (zzlbVar = this.zzd)) {
            if (zzlbVar == null) {
                this.zzd = zzlbVarZzl;
                this.zzc = zzmaVar;
                zzlbVarZzl.zzg(this.zza.zzc());
                return;
            }
            throw zzin.zzd(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }
}
