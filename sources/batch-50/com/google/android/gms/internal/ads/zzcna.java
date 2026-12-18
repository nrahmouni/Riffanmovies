package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
final class zzcna implements zzbkd {
    public final /* synthetic */ zzcnd zza;

    public zzcna(zzcnd zzcndVar) {
        this.zza = zzcndVar;
    }

    public final void zza(Object obj, Map map) {
        zzcnd zzcndVar = this.zza;
        if (zzcnd.zzg(zzcndVar, map)) {
            zzcndVar.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmz
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza.zzd.zzg();
                }
            });
        }
    }
}
