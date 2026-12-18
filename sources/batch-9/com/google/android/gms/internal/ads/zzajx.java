package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class zzajx implements zzadt {
    private zzadw zza;
    private zzakf zzb;
    private boolean zzc;

    public final /* synthetic */ zzadt zzc() {
        return this;
    }

    public final void zze(zzadw zzadwVar) {
        this.zza = zzadwVar;
    }

    private final boolean zza(zzadu zzaduVar) throws IOException {
        zzajz zzajzVar = new zzajz();
        if (zzajzVar.zzb(zzaduVar, true) && (zzajzVar.zza & 2) == 2) {
            int iMin = Math.min(zzajzVar.zze, 8);
            zzen zzenVar = new zzen(iMin);
            zzaduVar.zzh(zzenVar.zzN(), 0, iMin);
            zzenVar.zzL(0);
            if (zzenVar.zza() >= 5 && zzenVar.zzm() == 127 && zzenVar.zzu() == 1179402563) {
                this.zzb = new zzajw();
            } else {
                zzenVar.zzL(0);
                try {
                    if (zzaff.zzd(1, zzenVar, true)) {
                        this.zzb = new zzakh();
                    } else {
                        zzenVar.zzL(0);
                        if (zzakb.zzd(zzenVar)) {
                            this.zzb = new zzakb();
                        }
                    }
                } catch (zzaz unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final int zzb(zzadu zzaduVar, zzaep zzaepVar) throws IOException {
        zzdd.zzb(this.zza);
        if (this.zzb == null) {
            if (!zza(zzaduVar)) {
                throw zzaz.zza("Failed to determine bitstream type", null);
            }
            zzaduVar.zzj();
        }
        if (!this.zzc) {
            zzaez zzaezVarZzw = this.zza.zzw(0, 1);
            this.zza.zzG();
            this.zzb.zzh(this.zza, zzaezVarZzw);
            this.zzc = true;
        }
        return this.zzb.zze(zzaduVar, zzaepVar);
    }

    public final void zzf(long j, long j2) {
        zzakf zzakfVar = this.zzb;
        if (zzakfVar != null) {
            zzakfVar.zzj(j, j2);
        }
    }

    public final /* synthetic */ List zzd() {
        return zzfyf.zzn();
    }

    public final boolean zzi(zzadu zzaduVar) throws IOException {
        try {
            return zza(zzaduVar);
        } catch (zzaz unused) {
            return false;
        }
    }
}
