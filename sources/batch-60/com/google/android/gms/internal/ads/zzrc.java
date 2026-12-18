package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzrc {

    @Nullable
    private final Context zza;
    private final zzpj zzb;
    private boolean zzc;
    private final zzra zzd;
    private final zzrb zze;

    @Nullable
    private zzre zzf;
    private zzqu zzg;

    @Deprecated
    public zzrc() {
        this.zza = null;
        this.zzb = zzpj.zza;
        this.zzd = zzra.zza;
        this.zze = zzrb.zza;
    }

    public zzrc(Context context) {
        this.zza = context;
        this.zzb = zzpj.zza;
        this.zzd = zzra.zza;
        this.zze = zzrb.zza;
    }

    public final zzro zzc() {
        zzdd.zzf(!this.zzc);
        this.zzc = true;
        if (this.zzf == null) {
            this.zzf = new zzre(new zzcn[0]);
        }
        if (this.zzg == null) {
            this.zzg = new zzqu(this.zza);
        }
        return new zzro(this, null);
    }
}
