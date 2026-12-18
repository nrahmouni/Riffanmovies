package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcow implements zzhfy {
    private final zzcou zza;

    public zzcow(zzcou zzcouVar) {
        this.zza = zzcouVar;
    }

    public final View zza() {
        return zzc(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzhgn, com.google.android.gms.internal.ads.zzhgm
    public final /* synthetic */ Object zzb() {
        return zzc(this.zza);
    }

    public static View zzc(zzcou zzcouVar) {
        View viewZza = zzcouVar.zza();
        zzhgg.zzb(viewZza);
        return viewZza;
    }
}
