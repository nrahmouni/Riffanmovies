package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdgv implements zzhfy {
    private final zzhgh zza;

    public zzdgv(zzhgh zzhghVar) {
        this.zza = zzhghVar;
    }

    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = ((zzdgs) this.zza).zza().zze() != null ? Collections.singleton("banner") : Collections.emptySet();
        zzhgg.zzb(setSingleton);
        return setSingleton;
    }
}
