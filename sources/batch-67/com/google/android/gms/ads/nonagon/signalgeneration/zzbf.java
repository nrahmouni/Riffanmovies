package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzddo;
import com.google.android.gms.internal.ads.zzffm;
import com.google.android.gms.internal.ads.zzgdm;
import com.google.android.gms.internal.ads.zzhfy;
import com.google.android.gms.internal.ads.zzhgh;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzbf implements zzhfy {
    private final zzhgh zza;
    private final zzhgh zzb;
    private final zzhgh zzc;

    public zzbf(zzhgh zzhghVar, zzhgh zzhghVar2, zzhgh zzhghVar3, zzhgh zzhghVar4) {
        this.zza = zzhghVar;
        this.zzb = zzhghVar2;
        this.zzc = zzhghVar4;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Object obj = (zzw) this.zza.zzb();
        zzbm zzbmVar = (zzbm) this.zzb.zzb();
        zzgdm zzgdmVarZzc = zzffm.zzc();
        if (((Integer) this.zzc.zzb()).intValue() == 2) {
            obj = zzbmVar;
        }
        return new zzddo(obj, zzgdmVarZzc);
    }
}
