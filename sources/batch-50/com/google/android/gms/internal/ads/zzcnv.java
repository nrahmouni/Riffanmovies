package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcnv {
    private final zzdsc zza;
    private final zzfcf zzb;

    public zzcnv(zzdsc zzdscVar, zzfcf zzfcfVar) {
        this.zza = zzdscVar;
        this.zzb = zzfcfVar;
    }

    public final void zza(long j, int i) {
        String str;
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzd(this.zzb.zzb.zzb);
        zzdsbVarZza.zzb("action", "ad_closed");
        zzdsbVarZza.zzb("show_time", String.valueOf(j));
        zzdsbVarZza.zzb("ad_format", "app_open_ad");
        int i2 = i - 1;
        if (i2 == 0) {
            str = "h";
        } else if (i2 == 1) {
            str = "bb";
        } else if (i2 == 2) {
            str = "cc";
        } else if (i2 != 3) {
            str = i2 != 4 ? "u" : "ac";
        } else {
            str = "cb";
        }
        zzdsbVarZza.zzb("acr", str);
        zzdsbVarZza.zzj();
    }
}
