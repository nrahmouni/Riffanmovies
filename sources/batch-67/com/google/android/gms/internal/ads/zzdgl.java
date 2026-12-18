package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdgl implements zzcvr, zzddb {
    private final zzbyi zza;
    private final Context zzb;
    private final zzbym zzc;

    @Nullable
    private final View zzd;
    private String zze;
    private final zzbch.zza.zza zzf;

    public zzdgl(zzbyi zzbyiVar, Context context, zzbym zzbymVar, @Nullable View view, zzbch.zza.zza zzaVar) {
        this.zza = zzbyiVar;
        this.zzb = context;
        this.zzc = zzbymVar;
        this.zzd = view;
        this.zzf = zzaVar;
    }

    public final void zzb() {
    }

    public final void zze() {
    }

    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzddb
    public final void zzi() {
    }

    public final void zza() {
        this.zza.zzb(false);
    }

    public final void zzc() {
        View view = this.zzd;
        if (view != null && this.zze != null) {
            this.zzc.zzo(view.getContext(), this.zze);
        }
        this.zza.zzb(true);
    }

    public final void zzdu(zzbwa zzbwaVar, String str, String str2) {
        zzbym zzbymVar = this.zzc;
        Context context = this.zzb;
        if (zzbymVar.zzp(context)) {
            try {
                zzbymVar.zzl(context, zzbymVar.zzb(context), this.zza.zza(), zzbwaVar.zzc(), zzbwaVar.zzb());
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzk("Remote Exception to get reward item.", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddb
    public final void zzj() {
        zzbch.zza.zza zzaVar = this.zzf;
        if (zzaVar == zzbch.zza.zza.zzk) {
            return;
        }
        String strZzd = this.zzc.zzd(this.zzb);
        this.zze = strZzd;
        this.zze = String.valueOf(strZzd).concat(zzaVar == zzbch.zza.zza.zzh ? "/Rewarded" : "/Interstitial");
    }
}
