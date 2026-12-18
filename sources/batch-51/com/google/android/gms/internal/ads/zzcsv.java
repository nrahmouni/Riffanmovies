package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcsv implements com.google.android.gms.ads.internal.client.zza {
    private final zzcsz zza;
    private final zzfco zzb;

    public zzcsv(zzcsz zzcszVar, zzfco zzfcoVar) {
        this.zza = zzcszVar;
        this.zzb = zzfcoVar;
    }

    public final void onAdClicked() {
        this.zza.zzc(this.zzb.zzf);
    }
}
