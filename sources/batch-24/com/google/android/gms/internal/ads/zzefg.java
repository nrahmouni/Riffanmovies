package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzefg implements zzedk {
    private final Context zza;
    private final zzdfy zzb;
    private final VersionInfoParcel zzc;
    private final Executor zzd;

    public zzefg(Context context, VersionInfoParcel versionInfoParcel, zzdfy zzdfyVar, Executor executor) {
        this.zza = context;
        this.zzc = versionInfoParcel;
        this.zzb = zzdfyVar;
        this.zzd = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzedk
    public final /* bridge */ /* synthetic */ Object zza(zzfcf zzfcfVar, zzfbt zzfbtVar, zzedh zzedhVar) throws zzegx, zzfcv {
        zzdev zzdevVarZzd = this.zzb.zzd(new zzcrl(zzfcfVar, zzfbtVar, zzedhVar.zza), new zzdey(new zzeff(this, zzedhVar, zzfbtVar), null));
        zzdevVarZzd.zzd().zzo(new zzcmb((zzfdm) zzedhVar.zzb), this.zzd);
        ((zzeev) zzedhVar.zzc).zzc(zzdevVarZzd.zzk());
        return zzdevVarZzd.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzedk
    public final void zzb(zzfcf zzfcfVar, zzfbt zzfbtVar, zzedh zzedhVar) throws zzfcv {
        zzfdm zzfdmVar = (zzfdm) zzedhVar.zzb;
        zzfco zzfcoVar = zzfcfVar.zza.zza;
        String string = zzfbtVar.zzv.toString();
        String strZzm = com.google.android.gms.ads.internal.util.zzbs.zzm(zzfbtVar.zzs);
        zzfdmVar.zzo(this.zza, zzfcoVar.zzd, string, strZzm, (zzbpu) zzedhVar.zzc);
    }
}
