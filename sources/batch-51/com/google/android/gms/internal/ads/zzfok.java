package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@ShowFirstParty
public final class zzfok {
    private final Context zza;
    private final Looper zzb;

    public zzfok(@NonNull Context context, @NonNull Looper looper) {
        this.zza = context;
        this.zzb = looper;
    }

    public final void zza(@NonNull String str) {
        zzfov zzfovVarZza = zzfoy.zza();
        Context context = this.zza;
        zzfovVarZza.zza(context.getPackageName());
        zzfovVarZza.zzc(2);
        zzfos zzfosVarZza = zzfou.zza();
        zzfosVarZza.zza(str);
        zzfosVarZza.zzb(2);
        zzfovVarZza.zzb(zzfosVarZza);
        new zzfol(context, this.zzb, (zzfoy) zzfovVarZza.zzbn()).zza();
    }
}
