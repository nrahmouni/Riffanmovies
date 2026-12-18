package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhfw implements zzhfy {
    private zzhgh zza;

    public static void zza(zzhgh zzhghVar, zzhgh zzhghVar2) {
        zzhfw zzhfwVar = (zzhfw) zzhghVar;
        if (zzhfwVar.zza != null) {
            throw new IllegalStateException();
        }
        zzhfwVar.zza = zzhghVar2;
    }

    public final Object zzb() {
        zzhgh zzhghVar = this.zza;
        if (zzhghVar != null) {
            return zzhghVar.zzb();
        }
        throw new IllegalStateException();
    }
}
