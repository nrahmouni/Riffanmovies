package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzhgj {
    private final List zza;
    private final List zzb;

    public final zzhgj zza(zzhgh zzhghVar) {
        this.zzb.add(zzhghVar);
        return this;
    }

    public final zzhgj zzb(zzhgh zzhghVar) {
        this.zza.add(zzhghVar);
        return this;
    }

    public final zzhgk zzc() {
        return new zzhgk(this.zza, this.zzb, null);
    }

    public /* synthetic */ zzhgj(int i, int i2, zzhgi zzhgiVar) {
        this.zza = zzhfv.zzc(i);
        this.zzb = zzhfv.zzc(i2);
    }
}
