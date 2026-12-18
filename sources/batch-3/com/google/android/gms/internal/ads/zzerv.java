package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class zzerv implements zzett {
    public final zzfbs zza;

    public zzerv(zzfbs zzfbsVar) {
        this.zza = zzfbsVar;
    }

    public final /* synthetic */ void zza(Object obj) {
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcut zzcutVar = (zzcut) obj;
        zzfbs zzfbsVar = this.zza;
        if (zzfbsVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmh)).booleanValue()) {
                return;
            }
            Bundle bundle = zzcutVar.zza;
            bundle.putBoolean("render_in_browser", zzfbsVar.zzd());
            bundle.putBoolean("disable_ml", zzfbsVar.zzc());
        }
    }
}
