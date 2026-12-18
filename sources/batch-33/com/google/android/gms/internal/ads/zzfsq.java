package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzfsq extends zzftt {
    private String zza;
    private String zzb;

    @Override // com.google.android.gms.internal.ads.zzftt
    public final zzftt zza(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzftt
    public final zzftt zzb(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzftt
    public final zzftu zzc() {
        return new zzfss(this.zza, this.zzb, null);
    }
}
