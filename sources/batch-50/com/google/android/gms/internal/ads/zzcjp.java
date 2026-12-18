package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcjp implements zzhfy {
    private final zzcjo zza;

    public zzcjp(zzcjo zzcjoVar) {
        this.zza = zzcjoVar;
    }

    public static com.google.android.gms.ads.internal.zza zzc(zzcjo zzcjoVar) {
        return new com.google.android.gms.ads.internal.zza(new zzccw(), new zzcbr());
    }

    public final com.google.android.gms.ads.internal.zza zza() {
        return zzc(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzhgn, com.google.android.gms.internal.ads.zzhgm
    public final /* synthetic */ Object zzb() {
        return zzc(this.zza);
    }
}
