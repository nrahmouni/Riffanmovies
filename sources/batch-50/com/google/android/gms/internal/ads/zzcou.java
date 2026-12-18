package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class zzcou {
    private final zzcqt zza;
    private final View zzb;
    private final zzfbu zzc;

    @Nullable
    private final zzcfe zzd;

    public zzcou(View view, @Nullable zzcfe zzcfeVar, zzcqt zzcqtVar, zzfbu zzfbuVar) {
        this.zzb = view;
        this.zzd = zzcfeVar;
        this.zza = zzcqtVar;
        this.zzc = zzfbuVar;
    }

    public final View zza() {
        return this.zzb;
    }

    @Nullable
    public final zzcfe zzb() {
        return this.zzd;
    }

    public final zzcqt zzc() {
        return this.zza;
    }

    public final zzfbu zze() {
        return this.zzc;
    }

    public zzcxd zzd(Set set) {
        return new zzcxd(set);
    }
}
