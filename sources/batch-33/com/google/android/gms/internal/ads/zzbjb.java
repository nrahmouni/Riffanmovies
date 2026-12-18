package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final /* synthetic */ class zzbjb implements zzbkd {
    public final /* synthetic */ zzddw zza;
    public final /* synthetic */ zzcml zzb;

    public /* synthetic */ zzbjb(zzddw zzddwVar, zzcml zzcmlVar) {
        this.zza = zzddwVar;
        this.zzb = zzcmlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zza(Object obj, Map map) {
        zzcfe zzcfeVar = (zzcfe) obj;
        zzbkc.zzc(map, this.zza);
        final String str = (String) map.get("u");
        if (str == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("URL missing from click GMSG.");
            return;
        }
        final zzcml zzcmlVar = this.zzb;
        zzgcs zzgcsVarZzw = zzgcs.zzw(zzbkc.zza(zzcfeVar, str));
        zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzbje
            public final o5.i zza(Object obj2) {
                zzcml zzcmlVar2;
                String str2 = (String) obj2;
                zzbkd zzbkdVar = zzbkc.zza;
                return (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzkn)).booleanValue() && (zzcmlVar2 = zzcmlVar) != null && zzcml.zzj(str)) ? zzcmlVar2.zze(str2, com.google.android.gms.ads.internal.client.zzbb.zze()) : zzgdb.zzh(str2);
            }
        };
        zzgdm zzgdmVar = zzcad.zza;
        zzgdb.zzr((zzgcs) zzgdb.zzn(zzgcsVarZzw, zzgciVar, zzgdmVar), new zzbjr(zzcfeVar), zzgdmVar);
    }
}
