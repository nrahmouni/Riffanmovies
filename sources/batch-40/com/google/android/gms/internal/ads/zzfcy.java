package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
final class zzfcy implements zzgcx {
    public final /* synthetic */ zzcfe zza;
    public final /* synthetic */ zzcml zzb;
    public final /* synthetic */ zzfjq zzc;
    public final /* synthetic */ zzebs zzd;

    public zzfcy(zzcfe zzcfeVar, zzcml zzcmlVar, zzfjq zzfjqVar, zzebs zzebsVar) {
        this.zza = zzcfeVar;
        this.zzb = zzcmlVar;
        this.zzc = zzfjqVar;
        this.zzd = zzebsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgcx
    public final void zza(Throwable th) {
    }

    @Override // com.google.android.gms.internal.ads.zzgcx
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcml zzcmlVar;
        String str = (String) obj;
        zzcfe zzcfeVar = this.zza;
        zzfbt zzfbtVarZzD = zzcfeVar.zzD();
        if (zzfbtVarZzD != null && !zzfbtVarZzD.zzai) {
            com.google.android.gms.ads.internal.util.client.zzv zzvVar = zzfbtVarZzD.zzax;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkn)).booleanValue() && (zzcmlVar = this.zzb) != null && zzcml.zzj(str)) {
                zzcmlVar.zzi(str, this.zzc, com.google.android.gms.ads.internal.client.zzbb.zze(), zzvVar);
                return;
            } else {
                this.zzc.zzd(str, zzvVar, null, null);
                return;
            }
        }
        zzfbw zzfbwVarZzR = zzcfeVar.zzR();
        if (zzfbwVarZzR == null) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingClickGmsgHandler");
            return;
        }
        long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
        boolean zZzA = com.google.android.gms.ads.internal.zzv.zzp().zzA(zzcfeVar.getContext());
        boolean z = false;
        boolean z2 = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgs)).booleanValue() && zzfbtVarZzD != null && zzfbtVarZzD.zzS;
        if (zzfbtVarZzD != null && zzfbtVarZzD.zzad != null) {
            z = true;
        }
        this.zzd.zzd(new zzebu(jCurrentTimeMillis, zzfbwVarZzR.zzb, str, (zZzA || z2 || z) ? 2 : 1));
    }
}
