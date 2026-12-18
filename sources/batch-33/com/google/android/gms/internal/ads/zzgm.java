package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzgm {

    @Nullable
    private Uri zza;
    private Map zzb;
    private long zzc;
    private final long zzd;
    private int zze;

    public /* synthetic */ zzgm(zzgo zzgoVar, zzgn zzgnVar) {
        this.zza = zzgoVar.zza;
        this.zzb = zzgoVar.zzd;
        this.zzc = zzgoVar.zze;
        this.zzd = zzgoVar.zzf;
        this.zze = zzgoVar.zzg;
    }

    public final zzgm zza(int i) {
        this.zze = 6;
        return this;
    }

    public final zzgm zzb(Map map) {
        this.zzb = map;
        return this;
    }

    public final zzgm zzc(long j) {
        this.zzc = j;
        return this;
    }

    public final zzgm zzd(Uri uri) {
        this.zza = uri;
        return this;
    }

    public final zzgo zze() {
        if (this.zza != null) {
            return new zzgo(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
        }
        throw new IllegalStateException("The uri must be set.");
    }

    public zzgm() {
        this.zzb = Collections.emptyMap();
        this.zzd = -1L;
    }
}
