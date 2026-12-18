package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzfsh extends zzfst {
    private String zza;
    private String zzb;

    public final zzfst zza(String str) {
        this.zzb = str;
        return this;
    }

    public final zzfst zzb(String str) {
        this.zza = str;
        return this;
    }

    public final zzfsu zzc() {
        return new zzfsj(this.zza, this.zzb, null);
    }
}
