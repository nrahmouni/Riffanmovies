package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Surface;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzabh implements zzacn {
    public final /* synthetic */ zzabn zza;
    private zzfyf zzb;

    @Nullable
    private zzz zzc;
    private long zzd;
    private long zze;

    public final boolean zzB() {
        return false;
    }

    public final boolean zzC() {
        return false;
    }

    public final Surface zzb() {
        zzdd.zzf(false);
        throw null;
    }

    public final void zzl(int i, zzz zzzVar, long j, int i2, List list) {
        zzdd.zzf(false);
        this.zzb = zzfyf.zzl(list);
        this.zzc = zzzVar;
        zzabn zzabnVar = this.zza;
        zzabn.zzg(zzabnVar, -9223372036854775807L);
        zza(zzzVar);
        long j2 = this.zze;
        long j3 = -4611686018427387904L;
        if (zzabn.zzw(zzabnVar)) {
            if (j2 != -9223372036854775807L) {
                j3 = j2 + 1;
            }
        } else if (j2 != -9223372036854775807L) {
            return;
        }
        zzabn.zzd(zzabnVar).zzd(j3, new zzabl(j + this.zzd, i2, j3));
    }

    public final void zzm() {
    }

    public final void zzp(long j) {
        this.zzd = j;
    }

    public final void zzr(zzack zzackVar, Executor executor) {
    }

    public final boolean zzz(long j, zzacl zzaclVar) {
        zzdd.zzf(false);
        if (zzabn.zzz(this.zza)) {
            throw null;
        }
        return false;
    }

    public zzabh(zzabn zzabnVar, Context context, int i) {
        this.zza = zzabnVar;
        zzex.zzL(context);
        this.zzb = zzfyf.zzn();
        this.zze = -9223372036854775807L;
    }

    public final boolean zzA(zzz zzzVar) throws zzacm {
        return zzabn.zzy(this.zza, zzzVar, 0);
    }

    public final boolean zzD(boolean z) {
        return zzabn.zzx(this.zza, false);
    }

    public final void zzh() {
        zzabn zzabnVar = this.zza;
        if (zzabn.zzd(zzabnVar).zza() == 0) {
            zzabn.zzi(zzabnVar);
            return;
        }
        zzet zzetVar = new zzet(10);
        boolean z = true;
        while (zzabn.zzd(zzabnVar).zza() > 0) {
            zzabl zzablVar = (zzabl) zzabn.zzd(zzabnVar).zzb();
            zzablVar.getClass();
            if (z) {
                int i = zzablVar.zzb;
                if (i == 0 || i == 1) {
                    zzablVar = new zzabl(zzablVar.zza, 0, zzablVar.zzc);
                } else {
                    zzabn.zzi(zzabnVar);
                }
            }
            zzetVar.zzd(zzablVar.zzc, zzablVar);
            z = false;
        }
        zzabn.zzh(zzabnVar, zzetVar);
    }

    public final void zzi() {
        this.zza.zzq();
    }

    public final void zzk(boolean z) {
        zzabn zzabnVar = this.zza;
        if (zzabn.zzw(zzabnVar)) {
            zzabn.zzk(zzabnVar, z);
        }
    }

    public final void zzn() {
        this.zza.zzr();
    }

    public final void zzo(long j, long j2) throws zzacm {
        zzabn.zzl(this.zza, j + this.zzd, j2);
    }

    public final void zzq(int i) {
        zzabn.zzm(this.zza, i);
    }

    public final void zzs(Surface surface, zzeo zzeoVar) {
        this.zza.zzs(surface, zzeoVar);
    }

    public final void zzt(@FloatRange(from = 0.0d, fromInclusive = false) float f) {
        zzabn.zzn(this.zza, f);
    }

    public final void zzu(List list) {
        if (this.zzb.equals(list)) {
            return;
        }
        this.zzb = zzfyf.zzl(list);
        zzz zzzVar = this.zzc;
        if (zzzVar != null) {
            zza(zzzVar);
        }
    }

    public final void zzv(zzabo zzaboVar) {
        zzabn.zzo(this.zza, zzaboVar);
    }

    public final void zzw() {
        zzabn zzabnVar = this.zza;
        zzabn.zzg(zzabnVar, this.zze);
        if (zzabn.zzb(zzabnVar) >= zzabn.zza(zzabnVar)) {
            zzabn.zzp(zzabnVar);
        }
    }

    public final void zzx() {
        zzabn zzabnVar = this.zza;
        if (zzabn.zzw(zzabnVar)) {
            zzabnVar.zzu();
        }
    }

    public final void zzy() {
        zzabn zzabnVar = this.zza;
        if (zzabn.zzw(zzabnVar)) {
            zzabnVar.zzv();
        }
    }

    private static final void zza(zzz zzzVar) {
        zzx zzxVarZzb = zzzVar.zzb();
        zzxVarZzb.zzF(zzabn.zzc(zzzVar.zzE));
        zzxVarZzb.zzan();
        throw null;
    }

    public final void zzj(boolean z) {
        this.zze = -9223372036854775807L;
        zzabn.zzj(this.zza, z);
    }
}
