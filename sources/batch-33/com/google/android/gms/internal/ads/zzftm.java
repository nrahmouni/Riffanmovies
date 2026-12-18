package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
final class zzftm extends zzfsf {
    public final /* synthetic */ zzftn zza;
    private final zzfts zzb;

    public zzftm(zzftn zzftnVar, zzfts zzftsVar) {
        this.zza = zzftnVar;
        this.zzb = zzftsVar;
    }

    public final void zzb(Bundle bundle) {
        int i = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        zzftq zzftqVarZzc = zzftr.zzc();
        zzftqVarZzc.zzb(i);
        if (string != null) {
            zzftqVarZzc.zza(string);
        }
        this.zzb.zza(zzftqVarZzc.zzc());
        if (i == 8157) {
            this.zza.zzd();
        }
    }
}
