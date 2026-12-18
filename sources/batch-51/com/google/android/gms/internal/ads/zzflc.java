package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzflc {
    private boolean zza;

    public final boolean zzb() {
        return this.zza;
    }

    public final void zza(Context context) {
        zzfmz.zzc(context, "Application Context cannot be null");
        if (this.zza) {
            return;
        }
        this.zza = true;
        zzfmh.zzb().zzd(context);
        zzfly.zza().zzd(context);
        zzfmu.zzb(context);
        zzfmv.zzd(context);
        zzfmy.zza(context);
        zzfme.zzb().zzc(context);
        zzflx.zza().zzd(context);
        zzfmj.zza().zze(context);
    }
}
