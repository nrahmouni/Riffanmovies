package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhgc extends zzhfu {
    public static zzhgb zzc(int i) {
        return new zzhgb(i, null);
    }

    static {
        zzhfz.zza(Collections.emptyMap());
    }

    public /* synthetic */ zzhgc(Map map, zzhga zzhgaVar) {
        super(map);
    }

    /* JADX INFO: renamed from: zzd, reason: from bridge method before code generation */
    public final Map zzb() {
        LinkedHashMap linkedHashMapZzb = zzhfv.zzb(zza().size());
        for (Map.Entry entry : zza().entrySet()) {
            linkedHashMapZzb.put(entry.getKey(), ((zzhgh) entry.getValue()).zzb());
        }
        return Collections.unmodifiableMap(linkedHashMapZzb);
    }
}
