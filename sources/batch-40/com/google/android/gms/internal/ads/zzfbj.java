package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfbj implements zzelf {
    public final /* synthetic */ zzfbk zza;

    public zzfbj(zzfbk zzfbkVar) {
        this.zza = zzfbkVar;
    }

    public final void zza() {
        zzfbk zzfbkVar = this.zza;
        synchronized (zzfbkVar) {
            zzfbkVar.zzi = null;
        }
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzfbk zzfbkVar = this.zza;
        zzdog zzdogVar = (zzdog) obj;
        synchronized (zzfbkVar) {
            zzfbkVar.zzi = zzdogVar;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzdN)).booleanValue()) {
                zzdogVar.zzd().zza = zzfbkVar.zzd;
            }
            zzfbkVar.zzi.zzk();
        }
    }
}
