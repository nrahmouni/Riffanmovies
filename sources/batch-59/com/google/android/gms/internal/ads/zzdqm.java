package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdqm implements zzhfy {
    private final zzhgh zza;

    public zzdqm(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar2;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setEmptySet;
        zzgdm zzgdmVarZzc = zzffm.zzc();
        zzdre zzdreVarZzb = ((zzdrf) this.zza).zzb();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfo)).booleanValue()) {
            setEmptySet = Collections.singleton(new zzddo(zzdreVarZzb, zzgdmVarZzc));
        } else {
            setEmptySet = Collections.emptySet();
        }
        zzhgg.zzb(setEmptySet);
        return setEmptySet;
    }
}
