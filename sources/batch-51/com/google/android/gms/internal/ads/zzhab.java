package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzhab {
    public static final boolean zza(Object obj) {
        return !((zzhaa) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzhaa zzhaaVarZzb = (zzhaa) obj;
        zzhaa zzhaaVar = (zzhaa) obj2;
        if (!zzhaaVar.isEmpty()) {
            if (!zzhaaVarZzb.zze()) {
                zzhaaVarZzb = zzhaaVarZzb.zzb();
            }
            zzhaaVarZzb.zzd(zzhaaVar);
        }
        return zzhaaVarZzb;
    }
}
