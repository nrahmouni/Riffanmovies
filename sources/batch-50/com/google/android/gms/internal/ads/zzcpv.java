package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcpv implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzcpv(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3) {
        this.zza = zzhghVar2;
        this.zzb = zzhghVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzhgn, com.google.android.gms.internal.ads.zzhgm
    public final /* synthetic */ Object zzb() {
        boolean zBooleanValue = Boolean.valueOf(zzcpt.zza()).booleanValue();
        zzegl zzeglVarZza = ((zzegm) this.zza).zza();
        zzeil zzeilVarZza = ((zzeim) this.zzb).zza();
        if (true != zBooleanValue) {
            return zzeilVarZza;
        }
        return zzeglVarZza;
    }
}
