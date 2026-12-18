package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzfs {
    public final zzfyf zza;
    public final zzfl zzb;

    @Nullable
    public final zzfn zzc;

    @Nullable
    public final zzfr zzd;

    public zzfs(zzfj zzfjVar, @Nullable List list, zzfl zzflVar, @Nullable zzfn zzfnVar, @Nullable zzfr zzfrVar) {
        zzfyf zzfyfVarZzn;
        if (list != null) {
            zzfyfVarZzn = zzfyf.zzl(list);
        } else {
            zzfyfVarZzn = zzfyf.zzn();
        }
        this.zza = zzfyfVarZzn;
        this.zzb = zzflVar;
        this.zzc = zzfnVar;
        this.zzd = zzfrVar;
    }
}
