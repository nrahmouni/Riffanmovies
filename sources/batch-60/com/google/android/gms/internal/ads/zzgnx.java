package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzgnx {
    private final Map zza = new HashMap();

    public final zzgoa zzb() {
        return new zzgoa(this.zza, null);
    }

    public final zzgnx zza(zzgws zzgwsVar, Object obj) throws GeneralSecurityException {
        List list;
        if (zzgwsVar.zza() != 0 && zzgwsVar.zza() != 5) {
            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
        }
        Map map = this.zza;
        if (map.containsKey(zzgwsVar)) {
            list = (List) map.get(zzgwsVar);
        } else {
            ArrayList arrayList = new ArrayList();
            map.put(zzgwsVar, arrayList);
            list = arrayList;
        }
        list.add(obj);
        return this;
    }
}
