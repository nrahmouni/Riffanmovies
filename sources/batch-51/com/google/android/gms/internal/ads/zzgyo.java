package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgyo implements zzhae {
    private static final zzgyo zza = new zzgyo();

    private zzgyo() {
    }

    public static zzgyo zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhae
    public final zzhad zzb(Class cls) {
        if (!zzgyv.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzhad) zzgyv.zzbh(cls.asSubclass(zzgyv.class)).zzbO();
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhae
    public final boolean zzc(Class cls) {
        return zzgyv.class.isAssignableFrom(cls);
    }
}
