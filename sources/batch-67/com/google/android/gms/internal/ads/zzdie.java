package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
final class zzdie implements zzazb {
    public final /* synthetic */ String zza;
    public final /* synthetic */ zzdih zzb;

    public zzdie(zzdih zzdihVar, String str) {
        this.zza = str;
        this.zzb = zzdihVar;
    }

    public final void zzdr(zzaza zzazaVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzbT)).booleanValue()) {
            synchronized (this) {
                if (zzazaVar.zzj) {
                    zzdih zzdihVar = this.zzb;
                    if (zzdihVar.zzo != null) {
                        zzdihVar.zzz.put(this.zza, Boolean.TRUE);
                        if (zzdihVar.zzo == null) {
                            return;
                        } else {
                            zzdihVar.zzB(zzdihVar.zzo.zzf(), zzdihVar.zzo.zzl(), zzdihVar.zzo.zzm(), true);
                        }
                    }
                }
                return;
            }
        }
        if (zzazaVar.zzj) {
            zzdih zzdihVar2 = this.zzb;
            if (zzdihVar2.zzo != null) {
                zzdihVar2.zzz.put(this.zza, Boolean.TRUE);
                if (zzdihVar2.zzo == null) {
                    return;
                }
                zzdihVar2.zzB(zzdihVar2.zzo.zzf(), zzdihVar2.zzo.zzl(), zzdihVar2.zzo.zzm(), true);
            }
        }
    }
}
