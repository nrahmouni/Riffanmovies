package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public class zzdey {
    private final zzdgg zza;

    @Nullable
    private final zzcfe zzb;

    public zzdey(zzdgg zzdggVar, @Nullable zzcfe zzcfeVar) {
        this.zza = zzdggVar;
        this.zzb = zzcfeVar;
    }

    @Nullable
    public final View zza() {
        zzcfe zzcfeVar = this.zzb;
        if (zzcfeVar == null) {
            return null;
        }
        return zzcfeVar.zzG();
    }

    @Nullable
    public final View zzb() {
        zzcfe zzcfeVar = this.zzb;
        if (zzcfeVar != null) {
            return zzcfeVar.zzG();
        }
        return null;
    }

    @Nullable
    public final zzcfe zzc() {
        return this.zzb;
    }

    public final zzdgg zze() {
        return this.zza;
    }

    public final zzddo zzd(Executor executor) {
        final zzcfe zzcfeVar = this.zzb;
        return new zzddo(new zzdal() { // from class: com.google.android.gms.internal.ads.zzdex
            @Override // com.google.android.gms.internal.ads.zzdal
            public final void zza() {
                com.google.android.gms.ads.internal.overlay.zzm zzmVarZzL;
                zzcfe zzcfeVar2 = zzcfeVar;
                if (zzcfeVar2 == null || (zzmVarZzL = zzcfeVar2.zzL()) == null) {
                    return;
                }
                zzmVarZzL.zzb();
            }
        }, executor);
    }

    public Set zzf(zzcum zzcumVar) {
        return Collections.singleton(new zzddo(zzcumVar, zzcad.zzg));
    }

    public Set zzg(zzcum zzcumVar) {
        return Collections.singleton(new zzddo(zzcumVar, zzcad.zzg));
    }
}
