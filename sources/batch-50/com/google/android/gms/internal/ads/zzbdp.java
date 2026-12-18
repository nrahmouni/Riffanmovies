package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
@Deprecated
public final class zzbdp {
    private final Map zza = new HashMap();
    private final zzbdr zzb;

    public final zzbdr zza() {
        return this.zzb;
    }

    public final void zzb(String str, @Nullable zzbdo zzbdoVar) {
        this.zza.put(str, zzbdoVar);
    }

    public final void zzc(String str, String str2, long j) {
        Map map = this.zza;
        zzbdo zzbdoVar = (zzbdo) map.get(str2);
        String[] strArr = {str};
        if (zzbdoVar != null) {
            this.zzb.zze(zzbdoVar, j, strArr);
        }
        map.put(str, new zzbdo(j, null, null));
    }

    public zzbdp(zzbdr zzbdrVar) {
        this.zzb = zzbdrVar;
    }
}
