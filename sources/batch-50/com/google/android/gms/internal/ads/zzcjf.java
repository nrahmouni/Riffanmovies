package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcjf implements zzfbm {
    private final zzcij zza;
    private Context zzb;
    private String zzc;

    public /* synthetic */ zzcjf(zzcij zzcijVar, zzcjn zzcjnVar) {
        this.zza = zzcijVar;
    }

    public final /* synthetic */ zzfbm zza(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    public final zzfbn zzc() {
        zzhgg.zzc(this.zzb, Context.class);
        return new zzcjg(this.zza, this.zzb, this.zzc);
    }

    public final /* bridge */ /* synthetic */ zzfbm zzb(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }
}
