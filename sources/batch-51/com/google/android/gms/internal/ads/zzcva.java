package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcva {
    private final Context zza;
    private final zzfco zzb;
    private final Bundle zzc;

    @Nullable
    private final zzfcg zzd;

    @Nullable
    private final zzcur zze;

    @Nullable
    private final zzedj zzf;
    private final int zzg;

    public /* synthetic */ zzcva(zzcuy zzcuyVar, zzcuz zzcuzVar) {
        this.zza = zzcuyVar.zza;
        this.zzb = zzcuyVar.zzb;
        this.zzc = zzcuyVar.zzc;
        this.zzd = zzcuyVar.zzd;
        this.zze = zzcuyVar.zze;
        this.zzf = zzcuyVar.zzf;
        this.zzg = zzcuyVar.zzg;
    }

    public final int zza() {
        return this.zzg;
    }

    public final Context zzb(Context context) {
        return this.zza;
    }

    @Nullable
    public final Bundle zzc() {
        return this.zzc;
    }

    @Nullable
    public final zzcur zzd() {
        return this.zze;
    }

    @Nullable
    public final zzfcg zzg() {
        return this.zzd;
    }

    public final zzfco zzh() {
        return this.zzb;
    }

    public final zzcuy zze() {
        zzcuy zzcuyVar = new zzcuy();
        zzcuyVar.zzf(this.zza);
        zzcuyVar.zzk(this.zzb);
        zzcuyVar.zzg(this.zzc);
        zzcuyVar.zzh(this.zze);
        zzcuyVar.zze(this.zzf);
        return zzcuyVar;
    }

    public final zzedj zzf(String str) {
        zzedj zzedjVar = this.zzf;
        return zzedjVar != null ? zzedjVar : new zzedj(str);
    }
}
