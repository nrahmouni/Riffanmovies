package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcoh extends zzcqv {

    @Nullable
    private final zzcfe zzc;
    private final int zzd;
    private final Context zze;
    private final zzcnv zzf;
    private final zzdgg zzg;
    private final zzdda zzh;
    private final zzcwe zzi;
    private final boolean zzj;
    private final zzbzu zzk;
    private boolean zzl;

    public final int zza() {
        return this.zzd;
    }

    public final void zzc(zzbao zzbaoVar) {
        zzcfe zzcfeVar = this.zzc;
        if (zzcfeVar != null) {
            zzcfeVar.zzak(zzbaoVar);
        }
    }

    public final void zzd(Activity activity, zzbbb zzbbbVar, boolean z) throws RemoteException {
        zzcfe zzcfeVar;
        zzfbt zzfbtVarZzD;
        Context context = activity;
        if (activity == null) {
            context = this.zze;
        }
        boolean z2 = this.zzj;
        if (z2) {
            this.zzh.zzb();
        }
        com.google.android.gms.ads.internal.zzv.zzr();
        zzdgg zzdggVar = this.zzg;
        if (!com.google.android.gms.ads.internal.util.zzs.zzO(zzdggVar.zza())) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaO)).booleanValue()) {
                com.google.android.gms.ads.internal.zzv.zzr();
                if (com.google.android.gms.ads.internal.util.zzs.zzH(context)) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Interstitials that show when your app is in the background are a violation of AdMob policies and may lead to blocked ad serving. To learn more, visit https://goo.gle/admob-interstitial-policies");
                    this.zzi.zzd();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaP)).booleanValue()) {
                        new zzfok(context.getApplicationContext(), com.google.android.gms.ads.internal.zzv.zzv().zzb()).zza(this.zza.zzb.zzb.zzb);
                        return;
                    }
                    return;
                }
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzmf)).booleanValue() && (zzcfeVar = this.zzc) != null && (zzfbtVarZzD = zzcfeVar.zzD()) != null && zzfbtVarZzD.zzar && zzfbtVarZzD.zzas != this.zzk.zzb()) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("The app open consent form has been shown.");
            this.zzi.zzc(zzfdp.zzd(12, "The consent form has already been shown.", null));
            return;
        }
        if (this.zzl) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("App open interstitial ad is already visible.");
            this.zzi.zzc(zzfdp.zzd(10, null, null));
        }
        if (this.zzl) {
            return;
        }
        try {
            zzdggVar.zzb(z, context, this.zzi);
            if (z2) {
                this.zzh.zza();
            }
            this.zzl = true;
        } catch (zzdgf e) {
            this.zzi.zze(e);
        }
    }

    public final void zze(long j, int i) {
        this.zzf.zza(j, i);
    }

    public zzcoh(zzcqu zzcquVar, Context context, @Nullable zzcfe zzcfeVar, int i, zzcnv zzcnvVar, zzdgg zzdggVar, zzdda zzddaVar, zzcwe zzcweVar, zzbzu zzbzuVar) {
        super(zzcquVar);
        this.zzl = false;
        this.zzc = zzcfeVar;
        this.zze = context;
        this.zzd = i;
        this.zzf = zzcnvVar;
        this.zzg = zzdggVar;
        this.zzh = zzddaVar;
        this.zzi = zzcweVar;
        this.zzj = ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfF)).booleanValue();
        this.zzk = zzbzuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcqv
    public final void zzb() {
        super.zzb();
        zzcfe zzcfeVar = this.zzc;
        if (zzcfeVar != null) {
            zzcfeVar.destroy();
        }
    }
}
