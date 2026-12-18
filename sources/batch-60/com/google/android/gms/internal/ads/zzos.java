package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzos {
    private final zzbj zza;
    private zzfyf zzb = zzfyf.zzn();
    private zzfyi zzc = zzfyi.zzd();

    @Nullable
    private zzvh zzd;
    private zzvh zze;
    private zzvh zzf;

    @Nullable
    public final zzvh zzb() {
        return this.zzd;
    }

    @Nullable
    public final zzvh zzd() {
        return this.zze;
    }

    @Nullable
    public final zzvh zze() {
        return this.zzf;
    }

    private final void zzk(zzfyh zzfyhVar, @Nullable zzvh zzvhVar, zzbl zzblVar) {
        if (zzvhVar == null) {
            return;
        }
        if (zzblVar.zza(zzvhVar.zza) != -1) {
            zzfyhVar.zza(zzvhVar, zzblVar);
            return;
        }
        zzbl zzblVar2 = (zzbl) this.zzc.get(zzvhVar);
        if (zzblVar2 != null) {
            zzfyhVar.zza(zzvhVar, zzblVar2);
        }
    }

    private final void zzl(zzbl zzblVar) {
        zzfyh zzfyhVar = new zzfyh();
        if (this.zzb.isEmpty()) {
            zzk(zzfyhVar, this.zze, zzblVar);
            if (!Objects.equals(this.zzf, this.zze)) {
                zzk(zzfyhVar, this.zzf, zzblVar);
            }
            if (!Objects.equals(this.zzd, this.zze) && !Objects.equals(this.zzd, this.zzf)) {
                zzk(zzfyhVar, this.zzd, zzblVar);
            }
        } else {
            for (int i = 0; i < this.zzb.size(); i++) {
                zzk(zzfyhVar, (zzvh) this.zzb.get(i), zzblVar);
            }
            if (!this.zzb.contains(this.zzd)) {
                zzk(zzfyhVar, this.zzd, zzblVar);
            }
        }
        this.zzc = zzfyhVar.zzc();
    }

    private static boolean zzm(zzvh zzvhVar, @Nullable Object obj, boolean z, int i, int i2, int i3) {
        if (!zzvhVar.zza.equals(obj)) {
            return false;
        }
        if (z) {
            if (zzvhVar.zzb != i || zzvhVar.zzc != i2) {
                return false;
            }
        } else if (zzvhVar.zzb != -1 || zzvhVar.zze != i3) {
            return false;
        }
        return true;
    }

    @Nullable
    public final zzbl zza(zzvh zzvhVar) {
        return (zzbl) this.zzc.get(zzvhVar);
    }

    @Nullable
    public final zzvh zzc() {
        Object next;
        Object obj;
        if (this.zzb.isEmpty()) {
            return null;
        }
        zzfyf zzfyfVar = this.zzb;
        if (!(zzfyfVar instanceof List)) {
            Iterator it = zzfyfVar.iterator();
            do {
                next = it.next();
            } while (it.hasNext());
            obj = next;
        } else {
            if (zzfyfVar.isEmpty()) {
                throw new NoSuchElementException();
            }
            obj = zzfyfVar.get(zzfyfVar.size() - 1);
        }
        return (zzvh) obj;
    }

    public final void zzg(zzbh zzbhVar) {
        this.zzd = zzj(zzbhVar, this.zzb, this.zze, this.zza);
    }

    public final void zzi(zzbh zzbhVar) {
        this.zzd = zzj(zzbhVar, this.zzb, this.zze, this.zza);
        zzl(zzbhVar.zzo());
    }

    public zzos(zzbj zzbjVar) {
        this.zza = zzbjVar;
    }

    @Nullable
    private static zzvh zzj(zzbh zzbhVar, zzfyf zzfyfVar, @Nullable zzvh zzvhVar, zzbj zzbjVar) {
        Object objZzf;
        int iZzc;
        zzbl zzblVarZzo = zzbhVar.zzo();
        int iZzf = zzbhVar.zzf();
        if (zzblVarZzo.zzo()) {
            objZzf = null;
        } else {
            objZzf = zzblVarZzo.zzf(iZzf);
        }
        if (!zzbhVar.zzx() && !zzblVarZzo.zzo()) {
            iZzc = zzblVarZzo.zzd(iZzf, zzbjVar, false).zzc(zzex.zzs(zzbhVar.zzl()));
        } else {
            iZzc = -1;
        }
        for (int i = 0; i < zzfyfVar.size(); i++) {
            zzvh zzvhVar2 = (zzvh) zzfyfVar.get(i);
            if (zzm(zzvhVar2, objZzf, zzbhVar.zzx(), zzbhVar.zzc(), zzbhVar.zzd(), iZzc)) {
                return zzvhVar2;
            }
        }
        if (zzfyfVar.isEmpty() && zzvhVar != null) {
            if (zzm(zzvhVar, objZzf, zzbhVar.zzx(), zzbhVar.zzc(), zzbhVar.zzd(), iZzc)) {
                return zzvhVar;
            }
        }
        return null;
    }

    public final void zzh(List list, @Nullable zzvh zzvhVar, zzbh zzbhVar) {
        this.zzb = zzfyf.zzl(list);
        if (!list.isEmpty()) {
            this.zze = (zzvh) list.get(0);
            zzvhVar.getClass();
            this.zzf = zzvhVar;
        }
        if (this.zzd == null) {
            this.zzd = zzj(zzbhVar, this.zzb, this.zze, this.zza);
        }
        zzl(zzbhVar.zzo());
    }
}
