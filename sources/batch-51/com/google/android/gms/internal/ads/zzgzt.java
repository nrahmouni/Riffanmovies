package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzgzt {
    public static final List zza(Object obj, long j) {
        int i;
        zzgzh zzgzhVar = (zzgzh) zzhbs.zzh(obj, j);
        if (!zzgzhVar.zzc()) {
            int size = zzgzhVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size + size;
            }
            zzgzh zzgzhVarZzf = zzgzhVar.zzf(i);
            zzhbs.zzv(obj, j, zzgzhVarZzf);
            return zzgzhVarZzf;
        }
        return zzgzhVar;
    }
}
