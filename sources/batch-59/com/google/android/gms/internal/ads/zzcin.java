package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzcin implements zzewt {
    private final zzcij zza;
    private Context zzb;
    private String zzc;

    public /* synthetic */ zzcin(zzcij zzcijVar, zzcjn zzcjnVar) {
        this.zza = zzcijVar;
    }

    public final zzewu zzc() {
        zzhgg.zzc(this.zzb, Context.class);
        zzhgg.zzc(this.zzc, String.class);
        return new zzcio(this.zza, this.zzb, this.zzc);
    }

    public final /* bridge */ /* synthetic */ zzewt zza(String str) {
        str.getClass();
        this.zzc = str;
        return this;
    }

    public final /* bridge */ /* synthetic */ zzewt zzb(Context context) {
        context.getClass();
        this.zzb = context;
        return this;
    }
}
