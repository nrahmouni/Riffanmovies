package com.google.android.gms.internal.ads;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public class zzhft {
    public final LinkedHashMap zza;

    public final zzhft zza(Object obj, zzhgh zzhghVar) {
        zzhgg.zza(obj, "key");
        zzhgg.zza(zzhghVar, "provider");
        this.zza.put(obj, zzhghVar);
        return this;
    }

    public zzhft(int i) {
        this.zza = zzhfv.zzb(i);
    }
}
