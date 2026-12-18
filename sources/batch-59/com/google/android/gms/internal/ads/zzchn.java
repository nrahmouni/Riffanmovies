package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzchn implements zzhfy {
    private final zzhgh zza;

    public zzchn(zzhgh zzhghVar, zzhgh zzhghVar2) {
        this.zza = zzhghVar;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbN)).booleanValue() ? Collections.singleton(new zzddo((zzdui) this.zza.zzb(), zzffm.zzc())) : Collections.emptySet();
        zzhgg.zzb(setSingleton);
        return setSingleton;
    }
}
