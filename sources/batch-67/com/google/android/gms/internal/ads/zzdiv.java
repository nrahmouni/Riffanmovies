package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdiv {
    public zzbho zza;
    public zzbhl zzb;
    public zzbib zzc;
    public zzbhy zzd;
    public zzbmw zze;
    public final SimpleArrayMap zzf = new SimpleArrayMap();
    public final SimpleArrayMap zzg = new SimpleArrayMap();

    public final zzdiv zza(zzbhl zzbhlVar) {
        this.zzb = zzbhlVar;
        return this;
    }

    public final zzdiv zzb(zzbho zzbhoVar) {
        this.zza = zzbhoVar;
        return this;
    }

    public final zzdiv zzd(zzbmw zzbmwVar) {
        this.zze = zzbmwVar;
        return this;
    }

    public final zzdiv zze(zzbhy zzbhyVar) {
        this.zzd = zzbhyVar;
        return this;
    }

    public final zzdiv zzf(zzbib zzbibVar) {
        this.zzc = zzbibVar;
        return this;
    }

    public final zzdiv zzc(String str, zzbhu zzbhuVar, @Nullable zzbhr zzbhrVar) {
        this.zzf.put(str, zzbhuVar);
        if (zzbhrVar != null) {
            this.zzg.put(str, zzbhrVar);
        }
        return this;
    }

    public final zzdix zzg() {
        return new zzdix(this);
    }
}
