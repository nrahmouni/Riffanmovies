package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzfpa;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
final class zzj implements zzfpa {
    public final /* synthetic */ zzk zza;

    public zzj(zzk zzkVar) {
        this.zza = zzkVar;
    }

    public final void zza(int i, long j) {
        this.zza.zzj.zzd(i, System.currentTimeMillis() - j);
    }

    public final void zzb(int i, long j, String str) {
        this.zza.zzj.zze(i, System.currentTimeMillis() - j, str);
    }
}
