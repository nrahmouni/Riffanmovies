package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfep {
    private final HashMap zza = new HashMap();

    public final zzfeo zza(zzfef zzfefVar, Context context, zzfdx zzfdxVar, zzfev zzfevVar) {
        HashMap map = this.zza;
        zzfeo zzfeoVar = (zzfeo) map.get(zzfefVar);
        if (zzfeoVar != null) {
            return zzfeoVar;
        }
        zzfec zzfecVar = new zzfec(zzfei.zza(zzfefVar, context));
        zzfeo zzfeoVar2 = new zzfeo(zzfecVar, new zzfex(zzfecVar, zzfdxVar, zzfevVar));
        map.put(zzfefVar, zzfeoVar2);
        return zzfeoVar2;
    }
}
