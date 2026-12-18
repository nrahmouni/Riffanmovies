package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class zzexb implements zzelg {
    public final zzcgz zza;
    private final Context zzb;
    private final Executor zzc;
    private final zzexr zzd;
    private final zzezk zze;
    private final VersionInfoParcel zzf;
    private final ViewGroup zzg;
    private final zzfhp zzh;
    private final zzfcm zzi;
    private o5.i zzj;

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized zzcuw zzm(zzezi zzeziVar) {
        zzewz zzewzVar = (zzewz) zzeziVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzit)).booleanValue()) {
            zzcok zzcokVar = new zzcok(this.zzg);
            zzcuy zzcuyVar = new zzcuy();
            zzcuyVar.zzf(this.zzb);
            zzcuyVar.zzk(zzewzVar.zza);
            zzcva zzcvaVarZzl = zzcuyVar.zzl();
            zzdbn zzdbnVar = new zzdbn();
            zzexr zzexrVar = this.zzd;
            Executor executor = this.zzc;
            zzdbnVar.zzc(zzexrVar, executor);
            zzdbnVar.zzl(zzexrVar, executor);
            return zze(zzcokVar, zzcvaVarZzl, zzdbnVar.zzn());
        }
        zzexr zzexrVarZzi = zzexr.zzi(this.zzd);
        zzdbn zzdbnVar2 = new zzdbn();
        Executor executor2 = this.zzc;
        zzdbnVar2.zzb(zzexrVarZzi, executor2);
        zzdbnVar2.zzg(zzexrVarZzi, executor2);
        zzdbnVar2.zzh(zzexrVarZzi, executor2);
        zzdbnVar2.zzi(zzexrVarZzi, executor2);
        zzdbnVar2.zzc(zzexrVarZzi, executor2);
        zzdbnVar2.zzl(zzexrVarZzi, executor2);
        zzdbnVar2.zzm(zzexrVarZzi);
        zzcok zzcokVar2 = new zzcok(this.zzg);
        zzcuy zzcuyVar2 = new zzcuy();
        zzcuyVar2.zzf(this.zzb);
        zzcuyVar2.zzk(zzewzVar.zza);
        return zze(zzcokVar2, zzcuyVar2.zzl(), zzdbnVar2.zzn());
    }

    public final synchronized boolean zzb(com.google.android.gms.ads.internal.client.zzm zzmVar, String str, zzele zzeleVar, zzelf zzelfVar) throws RemoteException {
        zzfhm zzfhmVar;
        zzcnx zzcnxVar;
        if (!zzmVar.zzb()) {
            boolean z = ((Boolean) zzbfa.zzd.zze()).booleanValue() && ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlu)).booleanValue();
            if (this.zzf.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlv)).intValue() || !z) {
                Preconditions.checkMainThread("loadAd must be called on the main UI thread.");
            }
        }
        if (str == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Ad unit ID should not be null for app open ad.");
            this.zzc.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzewv
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzd.zzdD(zzfdp.zzd(6, null, null));
                }
            });
            return false;
        }
        if (this.zzj != null) {
            return false;
        }
        if (!((Boolean) zzbev.zzc.zze()).booleanValue() || (zzcnxVar = (zzcnx) this.zze.zzd()) == null) {
            zzfhmVar = null;
        } else {
            zzfhm zzfhmVarZzg = zzcnxVar.zzg();
            zzfhmVarZzg.zzi(7);
            zzfhmVarZzg.zzb(zzmVar.zzp);
            zzfhmVarZzg.zzf(zzmVar.zzm);
            zzfhmVar = zzfhmVarZzg;
        }
        Context context = this.zzb;
        boolean z2 = zzmVar.zzf;
        zzfdl.zza(context, z2);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjg)).booleanValue() && z2) {
            this.zza.zzk().zzo(true);
        }
        Bundle bundleZza = zzdrm.zza(new Pair[]{new Pair(zzdrk.zza.zza(), Long.valueOf(zzmVar.zzz)), new Pair(zzdrk.zzb.zza(), Long.valueOf(com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis()))});
        zzfcm zzfcmVar = this.zzi;
        zzfcmVar.zzt(str);
        zzfcmVar.zzs(com.google.android.gms.ads.internal.client.zzr.zzb());
        zzfcmVar.zzH(zzmVar);
        zzfcmVar.zzA(bundleZza);
        zzfco zzfcoVarZzJ = zzfcmVar.zzJ();
        zzfhb zzfhbVarZzb = zzfha.zzb(context, zzfhl.zzf(zzfcoVarZzJ), 7, zzmVar);
        zzewz zzewzVar = new zzewz(null);
        zzewzVar.zza = zzfcoVarZzJ;
        o5.i iVarZzc = this.zze.zzc(new zzezl(zzewzVar, null), new zzezj() { // from class: com.google.android.gms.internal.ads.zzeww
            public final zzcuw zza(zzezi zzeziVar) {
                return this.zza.zzm(zzeziVar);
            }
        }, null);
        this.zzj = iVarZzc;
        zzgdb.zzr(iVarZzc, new zzewy(this, zzelfVar, zzfhmVar, zzfhbVarZzb, zzewzVar), this.zzc);
        return true;
    }

    public abstract zzcuw zze(zzcok zzcokVar, zzcva zzcvaVar, zzdbp zzdbpVar);

    public final boolean zza() {
        o5.i iVar = this.zzj;
        return (iVar == null || iVar.isDone()) ? false : true;
    }

    public final void zzl(com.google.android.gms.ads.internal.client.zzx zzxVar) {
        this.zzi.zzu(zzxVar);
    }

    public zzexb(Context context, Executor executor, zzcgz zzcgzVar, zzezk zzezkVar, zzexr zzexrVar, zzfcm zzfcmVar, VersionInfoParcel versionInfoParcel) {
        this.zzb = context;
        this.zzc = executor;
        this.zza = zzcgzVar;
        this.zze = zzezkVar;
        this.zzd = zzexrVar;
        this.zzi = zzfcmVar;
        this.zzf = versionInfoParcel;
        this.zzg = new FrameLayout(context);
        this.zzh = zzcgzVar.zzy();
    }
}
