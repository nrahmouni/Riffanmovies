package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public abstract class zzht extends zzbl {
    private final int zzb;
    private final zzxc zzc;

    private final int zzw(int i, boolean z) {
        if (z) {
            return this.zzc.zzd(i);
        }
        if (i >= this.zzb - 1) {
            return -1;
        }
        return i + 1;
    }

    private final int zzx(int i, boolean z) {
        if (z) {
            return this.zzc.zze(i);
        }
        if (i <= 0) {
            return -1;
        }
        return i - 1;
    }

    public final zzbj zzn(Object obj, zzbj zzbjVar) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        int iZzp = zzp(obj2);
        int iZzt = zzt(iZzp);
        zzu(iZzp).zzn(obj3, zzbjVar);
        zzbjVar.zzc += iZzt;
        zzbjVar.zzb = obj;
        return zzbjVar;
    }

    public abstract int zzp(Object obj);

    public abstract int zzq(int i);

    public abstract int zzr(int i);

    public abstract int zzs(int i);

    public abstract int zzt(int i);

    public abstract zzbl zzu(int i);

    public abstract Object zzv(int i);

    public final int zza(Object obj) {
        int iZza;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            int iZzp = zzp(obj2);
            if (iZzp != -1 && (iZza = zzu(iZzp).zza(obj3)) != -1) {
                return zzs(iZzp) + iZza;
            }
        }
        return -1;
    }

    public final int zzg(boolean z) {
        if (this.zzb != 0) {
            int iZza = z ? this.zzc.zza() : 0;
            while (zzu(iZza).zzo()) {
                iZza = zzw(iZza, z);
                if (iZza == -1) {
                }
            }
            return zzt(iZza) + zzu(iZza).zzg(z);
        }
        return -1;
    }

    public final int zzh(boolean z) {
        int i = this.zzb;
        if (i != 0) {
            int iZzb = z ? this.zzc.zzb() : i - 1;
            while (zzu(iZzb).zzo()) {
                iZzb = zzx(iZzb, z);
                if (iZzb == -1) {
                }
            }
            return zzt(iZzb) + zzu(iZzb).zzh(z);
        }
        return -1;
    }

    public zzht(boolean z, zzxc zzxcVar) {
        this.zzc = zzxcVar;
        this.zzb = zzxcVar.zzc();
    }

    public final zzbj zzd(int i, zzbj zzbjVar, boolean z) {
        int iZzq = zzq(i);
        int iZzt = zzt(iZzq);
        zzu(iZzq).zzd(i - zzs(iZzq), zzbjVar, z);
        zzbjVar.zzc += iZzt;
        if (z) {
            Object objZzv = zzv(iZzq);
            Object obj = zzbjVar.zzb;
            obj.getClass();
            zzbjVar.zzb = Pair.create(objZzv, obj);
        }
        return zzbjVar;
    }

    public final zzbk zze(int i, zzbk zzbkVar, long j) {
        int iZzr = zzr(i);
        int iZzt = zzt(iZzr);
        int iZzs = zzs(iZzr);
        zzu(iZzr).zze(i - iZzt, zzbkVar, j);
        Object objZzv = zzv(iZzr);
        if (!zzbk.zza.equals(zzbkVar.zzb)) {
            objZzv = Pair.create(objZzv, zzbkVar.zzb);
        }
        zzbkVar.zzb = objZzv;
        zzbkVar.zzn += iZzs;
        zzbkVar.zzo += iZzs;
        return zzbkVar;
    }

    public final Object zzf(int i) {
        int iZzq = zzq(i);
        return Pair.create(zzv(iZzq), zzu(iZzq).zzf(i - zzs(iZzq)));
    }

    public final int zzj(int i, int i2, boolean z) {
        int i3;
        int iZzr = zzr(i);
        int iZzt = zzt(iZzr);
        zzbl zzblVarZzu = zzu(iZzr);
        int i4 = i - iZzt;
        if (i2 == 2) {
            i3 = 0;
        } else {
            i3 = i2;
        }
        int iZzj = zzblVarZzu.zzj(i4, i3, z);
        if (iZzj != -1) {
            return iZzt + iZzj;
        }
        int iZzw = zzw(iZzr, z);
        while (iZzw != -1 && zzu(iZzw).zzo()) {
            iZzw = zzw(iZzw, z);
        }
        if (iZzw != -1) {
            return zzt(iZzw) + zzu(iZzw).zzg(z);
        }
        if (i2 != 2) {
            return -1;
        }
        return zzg(z);
    }

    public final int zzk(int i, int i2, boolean z) {
        int iZzr = zzr(i);
        int iZzt = zzt(iZzr);
        int iZzk = zzu(iZzr).zzk(i - iZzt, 0, false);
        if (iZzk != -1) {
            return iZzt + iZzk;
        }
        int iZzx = zzx(iZzr, false);
        while (iZzx != -1 && zzu(iZzx).zzo()) {
            iZzx = zzx(iZzx, false);
        }
        if (iZzx == -1) {
            return -1;
        }
        return zzt(iZzx) + zzu(iZzx).zzh(false);
    }
}
