package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzejw extends com.google.android.gms.ads.internal.client.zzbw implements zzcyi {
    private final Context zza;
    private final zzeyf zzb;
    private final String zzc;
    private final zzekq zzd;
    private com.google.android.gms.ads.internal.client.zzr zze;
    private final zzfcm zzf;
    private final VersionInfoParcel zzg;
    private final zzdsc zzh;

    @Nullable
    private zzcon zzi;

    private final synchronized void zzf(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        zzfcm zzfcmVar = this.zzf;
        zzfcmVar.zzs(zzrVar);
        zzfcmVar.zzy(this.zze.zzn);
    }

    private final synchronized boolean zzh(com.google.android.gms.ads.internal.client.zzm zzmVar) throws RemoteException {
        if (zzm()) {
            Preconditions.checkMainThread("loadAd must be called on the main UI thread.");
        }
        com.google.android.gms.ads.internal.zzv.zzr();
        Context context = this.zza;
        if (!com.google.android.gms.ads.internal.util.zzs.zzI(context) || zzmVar.zzs != null) {
            zzfdl.zza(context, zzmVar.zzf);
            return this.zzb.zzb(zzmVar, this.zzc, null, new zzejv(this));
        }
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzg("Failed to load the ad because app ID is missing.");
        zzekq zzekqVar = this.zzd;
        if (zzekqVar != null) {
            zzekqVar.zzdD(zzfdp.zzd(4, null, null));
        }
        return false;
    }

    public final synchronized void zzA() {
        Preconditions.checkMainThread("recordManualImpression must be called on the main UI thread.");
        zzcon zzconVar = this.zzi;
        if (zzconVar != null) {
            zzconVar.zzh();
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037 */
    public final synchronized void zzB() {
        if (((Boolean) zzbfa.zzh.zze()).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlq)).booleanValue()) {
                if (this.zzg.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlw)).intValue()) {
                    Preconditions.checkMainThread("resume must be called on the main UI thread.");
                }
            } else {
                Preconditions.checkMainThread("resume must be called on the main UI thread.");
            }
        } else {
            Preconditions.checkMainThread("resume must be called on the main UI thread.");
        }
        zzcon zzconVar = this.zzi;
        if (zzconVar != null) {
            zzconVar.zzm().zzc(null);
        }
    }

    public final synchronized void zzF(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        Preconditions.checkMainThread("setAdSize must be called on the main UI thread.");
        this.zzf.zzs(zzrVar);
        this.zze = zzrVar;
        zzcon zzconVar = this.zzi;
        if (zzconVar != null) {
            zzconVar.zzi(this.zzb.zzc(), zzrVar);
        }
    }

    public final void zzH(zzbax zzbaxVar) {
    }

    public final void zzI(com.google.android.gms.ads.internal.client.zzx zzxVar) {
    }

    public final void zzJ(com.google.android.gms.ads.internal.client.zzcv zzcvVar) {
    }

    public final void zzK(com.google.android.gms.ads.internal.client.zzeh zzehVar) {
    }

    public final void zzL(boolean z) {
    }

    public final void zzM(zzbtx zzbtxVar) {
    }

    public final synchronized void zzN(boolean z) {
        if (zzm()) {
            Preconditions.checkMainThread("setManualImpressionsEnabled must be called from the main thread.");
        }
        this.zzf.zzB(z);
    }

    public final synchronized void zzO(zzbdx zzbdxVar) {
        Preconditions.checkMainThread("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.zzb.zzp(zzbdxVar);
    }

    public final void zzQ(zzbua zzbuaVar, String str) {
    }

    public final void zzR(String str) {
    }

    public final void zzS(zzbwg zzbwgVar) {
    }

    public final void zzT(String str) {
    }

    public final synchronized void zzU(com.google.android.gms.ads.internal.client.zzgc zzgcVar) {
        if (zzm()) {
            Preconditions.checkMainThread("setVideoOptions must be called on the main UI thread.");
        }
        this.zzf.zzI(zzgcVar);
    }

    public final void zzW(IObjectWrapper iObjectWrapper) {
    }

    public final void zzX() {
    }

    public final synchronized boolean zzY() {
        zzcon zzconVar;
        zzconVar = this.zzi;
        return zzconVar != null && zzconVar.zzr();
    }

    public final synchronized boolean zzZ() {
        return this.zzb.zza();
    }

    public final synchronized void zza() {
        if (!this.zzb.zzs()) {
            this.zzb.zzl();
            return;
        }
        zzfcm zzfcmVar = this.zzf;
        com.google.android.gms.ads.internal.client.zzr zzrVarZzh = zzfcmVar.zzh();
        if (this.zzi != null && zzfcmVar.zzT()) {
            zzrVarZzh = zzfcu.zza(this.zza, Collections.singletonList(this.zzi.zzg()));
        }
        zzf(zzrVarZzh);
        zzfcmVar.zzx(true);
        try {
            zzh(zzfcmVar.zzf());
        } catch (RemoteException unused) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to refresh the banner ad.");
        }
        this.zzf.zzx(false);
    }

    public final boolean zzaa() {
        return false;
    }

    public final synchronized boolean zzab(com.google.android.gms.ads.internal.client.zzm zzmVar) throws RemoteException {
        zzf(this.zze);
        return zzh(zzmVar);
    }

    public final synchronized void zzac(com.google.android.gms.ads.internal.client.zzcs zzcsVar) {
        Preconditions.checkMainThread("setCorrelationIdProvider must be called on the main UI thread");
        this.zzf.zzV(zzcsVar);
    }

    public final synchronized void zzb() throws ExecutionException, InterruptedException {
        zzeyf zzeyfVar = this.zzb;
        if (zzeyfVar.zzs()) {
            zzeyfVar.zzq();
        } else {
            zzeyfVar.zzm();
        }
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzr zzg() {
        Preconditions.checkMainThread("getAdSize must be called on the main UI thread.");
        zzcon zzconVar = this.zzi;
        if (zzconVar != null) {
            return zzfcu.zza(this.zza, Collections.singletonList(zzconVar.zzf()));
        }
        return this.zzf.zzh();
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzea zzk() {
        zzcon zzconVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgR)).booleanValue() && (zzconVar = this.zzi) != null) {
            return zzconVar.zzl();
        }
        return null;
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzed zzl() {
        Preconditions.checkMainThread("getVideoController must be called from the main thread.");
        zzcon zzconVar = this.zzi;
        if (zzconVar == null) {
            return null;
        }
        return zzconVar.zze();
    }

    public final synchronized String zzr() {
        return this.zzc;
    }

    @Nullable
    public final synchronized String zzs() {
        zzcon zzconVar = this.zzi;
        if (zzconVar == null || zzconVar.zzl() == null) {
            return null;
        }
        return zzconVar.zzl().zzg();
    }

    @Nullable
    public final synchronized String zzt() {
        zzcon zzconVar = this.zzi;
        if (zzconVar == null || zzconVar.zzl() == null) {
            return null;
        }
        return zzconVar.zzl().zzg();
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037 */
    public final synchronized void zzx() {
        if (((Boolean) zzbfa.zze.zze()).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlr)).booleanValue()) {
                if (this.zzg.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlw)).intValue()) {
                    Preconditions.checkMainThread("destroy must be called on the main UI thread.");
                }
            } else {
                Preconditions.checkMainThread("destroy must be called on the main UI thread.");
            }
        } else {
            Preconditions.checkMainThread("destroy must be called on the main UI thread.");
        }
        zzcon zzconVar = this.zzi;
        if (zzconVar != null) {
            zzconVar.zzb();
        }
    }

    public final void zzy(com.google.android.gms.ads.internal.client.zzm zzmVar, com.google.android.gms.ads.internal.client.zzbn zzbnVar) {
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0037 */
    public final synchronized void zzz() {
        if (((Boolean) zzbfa.zzg.zze()).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzls)).booleanValue()) {
                if (this.zzg.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlw)).intValue()) {
                    Preconditions.checkMainThread("pause must be called on the main UI thread.");
                }
            } else {
                Preconditions.checkMainThread("pause must be called on the main UI thread.");
            }
        } else {
            Preconditions.checkMainThread("pause must be called on the main UI thread.");
        }
        zzcon zzconVar = this.zzi;
        if (zzconVar != null) {
            zzconVar.zzm().zzb(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024 */
    private final boolean zzm() {
        boolean z;
        if (((Boolean) zzbfa.zzf.zze()).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlu)).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return this.zzg.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlv)).intValue() || !z;
    }

    public final void zzE(com.google.android.gms.ads.internal.client.zzcb zzcbVar) {
        Preconditions.checkMainThread("setAdMetadataListener must be called on the main UI thread.");
    }

    public final Bundle zzd() {
        Preconditions.checkMainThread("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    public final com.google.android.gms.ads.internal.client.zzbk zzi() {
        return this.zzd.zzg();
    }

    public final com.google.android.gms.ads.internal.client.zzco zzj() {
        return this.zzd.zzi();
    }

    public zzejw(Context context, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, zzeyf zzeyfVar, zzekq zzekqVar, VersionInfoParcel versionInfoParcel, zzdsc zzdscVar) {
        this.zza = context;
        this.zzb = zzeyfVar;
        this.zze = zzrVar;
        this.zzc = str;
        this.zzd = zzekqVar;
        this.zzf = zzeyfVar.zzf();
        this.zzg = versionInfoParcel;
        this.zzh = zzdscVar;
        zzeyfVar.zzo(this);
    }

    public final void zzC(com.google.android.gms.ads.internal.client.zzbh zzbhVar) {
        if (zzm()) {
            Preconditions.checkMainThread("setAdListener must be called on the main UI thread.");
        }
        this.zzb.zzn(zzbhVar);
    }

    public final void zzD(com.google.android.gms.ads.internal.client.zzbk zzbkVar) {
        if (zzm()) {
            Preconditions.checkMainThread("setAdListener must be called on the main UI thread.");
        }
        this.zzd.zzj(zzbkVar);
    }

    public final void zzG(com.google.android.gms.ads.internal.client.zzco zzcoVar) {
        if (zzm()) {
            Preconditions.checkMainThread("setAppEventListener must be called on the main UI thread.");
        }
        this.zzd.zzm(zzcoVar);
    }

    public final void zzP(com.google.android.gms.ads.internal.client.zzdt zzdtVar) {
        if (zzm()) {
            Preconditions.checkMainThread("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!zzdtVar.zzf()) {
                this.zzh.zze();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Error in making CSI ping for reporting paid event callback", e);
        }
        this.zzd.zzl(zzdtVar);
    }

    public final IObjectWrapper zzn() {
        if (zzm()) {
            Preconditions.checkMainThread("getAdFrame must be called on the main UI thread.");
        }
        return ObjectWrapper.wrap(this.zzb.zzc());
    }
}
