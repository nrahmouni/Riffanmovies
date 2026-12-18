package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdrb implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;

    public zzdrb(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
        this.zzc = zzhghVar4;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setEmptySet;
        final String strZza = ((zzewg) this.zza).zza();
        Context contextZza = ((zzchg) this.zzb).zza();
        zzgdm zzgdmVarZzc = zzffm.zzc();
        Map mapZzd = ((zzhgc) this.zzc).zzd();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfo)).booleanValue()) {
            zzbca zzbcaVar = new zzbca(new zzbcg(contextZza));
            zzbcaVar.zzb(new zzbbz() { // from class: com.google.android.gms.internal.ads.zzdrc
                public final void zza(zzbch$zzt.zza zzaVar) {
                    zzaVar.zzO(strZza);
                }
            });
            setEmptySet = Collections.singleton(new zzddo(new zzdre(zzbcaVar, mapZzd), zzgdmVarZzc));
        } else {
            setEmptySet = Collections.emptySet();
        }
        zzhgg.zzb(setEmptySet);
        return setEmptySet;
    }
}
