package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcdp extends zzcdl {
    @Override // com.google.android.gms.internal.ads.zzcdl
    public final void zzf() {
    }

    public zzcdp(zzcbz zzcbzVar) {
        super(zzcbzVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcdl
    public final boolean zzt(String str) {
        String strZzk = com.google.android.gms.ads.internal.util.client.zzf.zzk(str);
        zzcbz zzcbzVar = (zzcbz) this.zzc.get();
        if (zzcbzVar != null && strZzk != null) {
            zzcbzVar.zzt(strZzk, this);
        }
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzj("VideoStreamNoopCache is doing nothing.");
        zzg(str, strZzk, "noop", "Noop cache is a noop.");
        return false;
    }
}
