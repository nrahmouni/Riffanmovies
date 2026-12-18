package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhfz implements zzhfy, zzhfs {
    private static final zzhfz zza = new zzhfz(null);
    private final Object zzb;

    private zzhfz(Object obj) {
        this.zzb = obj;
    }

    @Override // com.google.android.gms.internal.ads.zzhfs
    public final Object zzb() {
        return this.zzb;
    }

    public static zzhfy zza(Object obj) {
        zzhgg.zza(obj, "instance cannot be null");
        return new zzhfz(obj);
    }

    public static zzhfy zzc(Object obj) {
        return obj == null ? zza : new zzhfz(obj);
    }
}
