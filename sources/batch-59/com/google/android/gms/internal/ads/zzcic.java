package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcic implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;

    public zzcic(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
    }

    /* JADX INFO: renamed from: zza, reason: from bridge method before code generation */
    public final zzbvi zzb() {
        Context contextZza = ((zzchg) this.zza).zza();
        zzfhp zzfhpVar = (zzfhp) this.zzb.zzb();
        zzbou zzbouVarZzb = com.google.android.gms.ads.internal.zzv.zzg().zzb(contextZza, VersionInfoParcel.forPackage(), zzfhpVar);
        zzboo zzbooVar = zzbor.zza;
        zzbouVarZzb.zza("google.afma.request.getAdDictionary", zzbooVar, zzbooVar);
        return new zzbvk(contextZza, com.google.android.gms.ads.internal.zzv.zzg().zzb(contextZza, VersionInfoParcel.forPackage(), zzfhpVar).zza("google.afma.sdkConstants.getSdkConstants", zzbooVar, zzbooVar), VersionInfoParcel.forPackage());
    }
}
