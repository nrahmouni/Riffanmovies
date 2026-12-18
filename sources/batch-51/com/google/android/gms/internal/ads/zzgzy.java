package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgzy implements zzhba {
    private static final zzhae zza = new zzgzw();
    private final zzhae zzb;

    public zzgzy() {
        zzhae zzhaeVar = zza;
        int i = zzhaq.zza;
        zzgzx zzgzxVar = new zzgzx(zzgyo.zza(), zzhaeVar);
        Charset charset = zzgzi.zza;
        this.zzb = zzgzxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhba
    public final zzhaz zza(Class cls) {
        int i = zzhbb.zza;
        if (!zzgyv.class.isAssignableFrom(cls)) {
            int i2 = zzhaq.zza;
        }
        zzhad zzhadVarZzb = this.zzb.zzb(cls);
        if (zzhadVarZzb.zzb()) {
            int i3 = zzhaq.zza;
            return zzhak.zzc(zzhbb.zzm(), zzgyi.zza(), zzhadVarZzb.zza());
        }
        int i4 = zzhaq.zza;
        return zzhaj.zzm(cls, zzhadVarZzb, zzhan.zza(), zzgzu.zza(), zzhbb.zzm(), zzhadVarZzb.zzc() + (-1) != 1 ? zzgyi.zza() : null, zzhac.zza());
    }
}
