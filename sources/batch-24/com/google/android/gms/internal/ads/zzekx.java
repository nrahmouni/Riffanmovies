package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzekx implements zzelf {
    public final /* synthetic */ zzeky zza;

    public zzekx(zzeky zzekyVar) {
        this.zza = zzekyVar;
    }

    public final void zza() {
        zzeky zzekyVar = this.zza;
        synchronized (zzekyVar) {
            zzekyVar.zzj = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzeky zzekyVar = this.zza;
        zzdeu zzdeuVar = (zzdeu) obj;
        synchronized (zzekyVar) {
            zzekyVar.zzj = zzdeuVar;
            zzekyVar.zzj.zzk();
        }
    }
}
