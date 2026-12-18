package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.collection.SimpleArrayMap;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdix {
    public static final zzdix zza = new zzdix(new zzdiv());

    @Nullable
    private final zzbho zzb;

    @Nullable
    private final zzbhl zzc;

    @Nullable
    private final zzbib zzd;

    @Nullable
    private final zzbhy zze;

    @Nullable
    private final zzbmw zzf;
    private final SimpleArrayMap zzg;
    private final SimpleArrayMap zzh;

    @Nullable
    public final zzbhl zza() {
        return this.zzc;
    }

    @Nullable
    public final zzbho zzb() {
        return this.zzb;
    }

    @Nullable
    public final zzbhy zze() {
        return this.zze;
    }

    @Nullable
    public final zzbib zzf() {
        return this.zzd;
    }

    @Nullable
    public final zzbmw zzg() {
        return this.zzf;
    }

    @Nullable
    public final zzbhr zzc(String str) {
        return (zzbhr) this.zzh.get(str);
    }

    @Nullable
    public final zzbhu zzd(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return (zzbhu) this.zzg.get(str);
    }

    public final ArrayList zzh() {
        SimpleArrayMap simpleArrayMap = this.zzg;
        ArrayList arrayList = new ArrayList(simpleArrayMap.size());
        for (int i = 0; i < simpleArrayMap.size(); i++) {
            arrayList.add((String) simpleArrayMap.keyAt(i));
        }
        return arrayList;
    }

    public final ArrayList zzi() {
        ArrayList arrayList = new ArrayList();
        if (this.zzd != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.zzb != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.zzc != null) {
            arrayList.add(Integer.toString(2));
        }
        if (!this.zzg.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (this.zzf != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }

    private zzdix(zzdiv zzdivVar) {
        this.zzb = zzdivVar.zza;
        this.zzc = zzdivVar.zzb;
        this.zzd = zzdivVar.zzc;
        this.zzg = new SimpleArrayMap(zzdivVar.zzf);
        this.zzh = new SimpleArrayMap(zzdivVar.zzg);
        this.zze = zzdivVar.zzd;
        this.zzf = zzdivVar.zze;
    }
}
