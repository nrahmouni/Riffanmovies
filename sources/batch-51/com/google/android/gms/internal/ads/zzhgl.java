package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhgl implements zzhgh {
    private static final Object zza = new Object();
    private volatile zzhgh zzb;
    private volatile Object zzc = zza;

    private zzhgl(zzhgh zzhghVar) {
        this.zzb = zzhghVar;
    }

    public static zzhgh zza(zzhgh zzhghVar) {
        return ((zzhghVar instanceof zzhgl) || (zzhghVar instanceof zzhfx)) ? zzhghVar : new zzhgl(zzhghVar);
    }

    public final Object zzb() {
        Object obj = this.zzc;
        if (obj != zza) {
            return obj;
        }
        zzhgh zzhghVar = this.zzb;
        if (zzhghVar == null) {
            return this.zzc;
        }
        Object objZzb = zzhghVar.zzb();
        this.zzc = objZzb;
        this.zzb = null;
        return objZzb;
    }
}
