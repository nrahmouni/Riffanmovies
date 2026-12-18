package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzauk extends zzaui {
    public String zza;
    public long zzb;
    public String zzc;
    public String zzd;
    public String zze;

    public zzauk() {
        this.zza = "E";
        this.zzb = -1L;
        this.zzc = "E";
        this.zzd = "E";
        this.zze = "E";
    }

    @Override // com.google.android.gms.internal.ads.zzaui
    public final HashMap zzb() {
        HashMap map = new HashMap();
        map.put(0, this.zza);
        map.put(4, this.zze);
        map.put(3, this.zzd);
        map.put(2, this.zzc);
        map.put(1, Long.valueOf(this.zzb));
        return map;
    }

    public zzauk(String str) {
        String str2;
        String str3;
        String str4;
        this.zza = "E";
        this.zzb = -1L;
        this.zzc = "E";
        this.zzd = "E";
        this.zze = "E";
        HashMap mapZza = zzaui.zza(str);
        if (mapZza != null) {
            if (mapZza.get(0) == null) {
                str2 = "E";
            } else {
                str2 = (String) mapZza.get(0);
            }
            this.zza = str2;
            this.zzb = mapZza.get(1) != null ? ((Long) mapZza.get(1)).longValue() : -1L;
            if (mapZza.get(2) == null) {
                str3 = "E";
            } else {
                str3 = (String) mapZza.get(2);
            }
            this.zzc = str3;
            if (mapZza.get(3) == null) {
                str4 = "E";
            } else {
                str4 = (String) mapZza.get(3);
            }
            this.zzd = str4;
            this.zze = mapZza.get(4) != null ? (String) mapZza.get(4) : "E";
        }
    }
}
