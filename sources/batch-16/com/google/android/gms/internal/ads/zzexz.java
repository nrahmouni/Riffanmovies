package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final class zzexz extends com.google.android.gms.ads.internal.client.zzbw implements com.google.android.gms.ads.internal.overlay.zzr, zzbao {

    @Nullable
    public zzcoh zza;
    private final zzcgz zzb;
    private final Context zzc;
    private final String zze;
    private final zzext zzf;
    private final zzexr zzg;
    private final VersionInfoParcel zzh;
    private final zzdsc zzi;

    @Nullable
    private zzcnu zzk;
    private AtomicBoolean zzd = new AtomicBoolean();
    private long zzj = -1L;

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzq(int i) {
        if (this.zzd.compareAndSet(false, true)) {
            this.zzg.zzj();
            zzcnu zzcnuVar = this.zzk;
            if (zzcnuVar != null) {
                com.google.android.gms.ads.internal.zzv.zzb().zze(zzcnuVar);
            }
            if (this.zza != null) {
                long jElapsedRealtime = -1;
                if (this.zzj != -1) {
                    jElapsedRealtime = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - this.zzj;
                }
                this.zza.zze(jElapsedRealtime, i);
            }
            zzx();
        }
    }

    public final synchronized void zzA() {
    }

    public final synchronized void zzB() {
        Preconditions.checkMainThread("resume must be called on the main UI thread.");
    }

    public final void zzC(com.google.android.gms.ads.internal.client.zzbh zzbhVar) {
    }

    public final void zzD(com.google.android.gms.ads.internal.client.zzbk zzbkVar) {
    }

    public final void zzE(com.google.android.gms.ads.internal.client.zzcb zzcbVar) {
    }

    public final synchronized void zzF(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        Preconditions.checkMainThread("setAdSize must be called on the main UI thread.");
    }

    public final void zzG(com.google.android.gms.ads.internal.client.zzco zzcoVar) {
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
    }

    public final synchronized void zzO(zzbdx zzbdxVar) {
    }

    public final void zzP(com.google.android.gms.ads.internal.client.zzdt zzdtVar) {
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
    }

    public final void zzW(IObjectWrapper iObjectWrapper) {
    }

    public final synchronized void zzX() {
    }

    public final synchronized boolean zzY() {
        return false;
    }

    public final synchronized boolean zzZ() {
        return this.zzf.zza();
    }

    public final void zza() {
        zzq(3);
    }

    public final boolean zzaa() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b */
    public final synchronized boolean zzab(com.google.android.gms.ads.internal.client.zzm zzmVar) throws RemoteException {
        boolean z;
        if (!zzmVar.zzb()) {
            if (((Boolean) zzbfa.zzd.zze()).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlu)).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (this.zzh.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzlv)).intValue() || !z) {
                Preconditions.checkMainThread("loadAd must be called on the main UI thread.");
            }
        }
        com.google.android.gms.ads.internal.zzv.zzr();
        if (com.google.android.gms.ads.internal.util.zzs.zzI(this.zzc) && zzmVar.zzs == null) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Failed to load the ad because app ID is missing.");
            this.zzg.zzdD(zzfdp.zzd(4, null, null));
            return false;
        }
        if (zzZ()) {
            return false;
        }
        this.zzd = new AtomicBoolean();
        return this.zzf.zzb(zzmVar, this.zze, new zzexx(this), new zzexy(this));
    }

    public final synchronized void zzac(com.google.android.gms.ads.internal.client.zzcs zzcsVar) {
    }

    public final void zzdH() {
    }

    public final void zzdk() {
    }

    public final void zzds() {
    }

    public final synchronized void zzdt() {
        if (this.zza != null) {
            this.zzj = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
            int iZza = this.zza.zza();
            if (iZza > 0) {
                zzcnu zzcnuVar = new zzcnu(this.zzb.zzB(), com.google.android.gms.ads.internal.zzv.zzD());
                this.zzk = zzcnuVar;
                zzcnuVar.zzd(iZza, new Runnable() { // from class: com.google.android.gms.internal.ads.zzexw
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzexz zzexzVar = this.zza;
                        zzexzVar.zzb.zzA().execute(new zzexv(zzexzVar));
                    }
                });
            }
        }
    }

    public final synchronized void zzdv() {
        zzcoh zzcohVar = this.zza;
        if (zzcohVar != null) {
            zzcohVar.zze(com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - this.zzj, 1);
        }
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzr zzg() {
        return null;
    }

    public final com.google.android.gms.ads.internal.client.zzbk zzi() {
        return null;
    }

    public final com.google.android.gms.ads.internal.client.zzco zzj() {
        return null;
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzea zzk() {
        return null;
    }

    public final synchronized com.google.android.gms.ads.internal.client.zzed zzl() {
        return null;
    }

    public final IObjectWrapper zzn() {
        return null;
    }

    public final synchronized String zzr() {
        return this.zze;
    }

    public final synchronized String zzs() {
        return null;
    }

    public final synchronized String zzt() {
        return null;
    }

    public final synchronized void zzx() {
        Preconditions.checkMainThread("destroy must be called on the main UI thread.");
        zzcoh zzcohVar = this.zza;
        if (zzcohVar != null) {
            zzcohVar.zzb();
        }
    }

    public final void zzy(com.google.android.gms.ads.internal.client.zzm zzmVar, com.google.android.gms.ads.internal.client.zzbn zzbnVar) {
    }

    public final synchronized void zzz() {
        Preconditions.checkMainThread("pause must be called on the main UI thread.");
    }

    public final void zzH(zzbax zzbaxVar) {
        this.zzg.zzo(zzbaxVar);
    }

    public final void zzI(com.google.android.gms.ads.internal.client.zzx zzxVar) {
        this.zzf.zzl(zzxVar);
    }

    public final Bundle zzd() {
        return new Bundle();
    }

    public final void zzdw(int i) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            zzq(2);
            return;
        }
        if (i2 == 1) {
            zzq(4);
        } else if (i2 != 2) {
            zzq(6);
        } else {
            zzq(3);
        }
    }

    public zzexz(zzcgz zzcgzVar, Context context, String str, zzext zzextVar, zzexr zzexrVar, VersionInfoParcel versionInfoParcel, zzdsc zzdscVar) {
        this.zzb = zzcgzVar;
        this.zzc = context;
        this.zze = str;
        this.zzf = zzextVar;
        this.zzg = zzexrVar;
        this.zzh = versionInfoParcel;
        this.zzi = zzdscVar;
        zzexrVar.zzm(this);
    }
}
