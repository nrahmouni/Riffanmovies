package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzeqa implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzeqa(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0030 */
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfyk zzfykVarZzn;
        zzeqy zzeqyVarZzb = ((zzera) this.zza).zzb();
        Context contextZza = ((zzchg) this.zzb).zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlE)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzr();
            if (com.google.android.gms.ads.internal.util.zzs.zzC(contextZza)) {
                zzfykVarZzn = zzfyk.zzo(zzeqyVarZzb);
            } else {
                zzfykVarZzn = zzfyk.zzn();
            }
        } else {
            zzfykVarZzn = zzfyk.zzn();
        }
        zzhgg.zzb(zzfykVarZzn);
        return zzfykVarZzn;
    }
}
