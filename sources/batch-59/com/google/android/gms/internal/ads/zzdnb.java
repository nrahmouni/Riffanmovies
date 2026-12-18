package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdnb extends zzbig {

    @Nullable
    private final String zza;
    private final zzdih zzb;
    private final zzdim zzc;
    private final zzdsc zzd;

    public final String zzr() throws RemoteException {
        return this.zza;
    }

    public final void zzA() {
        this.zzb.zzH();
    }

    public final void zzB(Bundle bundle) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzng)).booleanValue()) {
            this.zzb.zzI(bundle);
        }
    }

    public final void zzC(Bundle bundle) throws RemoteException {
        this.zzb.zzM(bundle);
    }

    public final void zzD() {
        this.zzb.zzO();
    }

    public final void zzE(com.google.android.gms.ads.internal.client.zzdf zzdfVar) throws RemoteException {
        this.zzb.zzP(zzdfVar);
    }

    public final void zzG(zzbie zzbieVar) throws RemoteException {
        this.zzb.zzR(zzbieVar);
    }

    public final boolean zzH() {
        return this.zzb.zzW();
    }

    public final boolean zzI() throws RemoteException {
        zzdim zzdimVar = this.zzc;
        return (zzdimVar.zzH().isEmpty() || zzdimVar.zzk() == null) ? false : true;
    }

    public final boolean zzJ(Bundle bundle) throws RemoteException {
        return this.zzb.zzZ(bundle);
    }

    public final double zze() throws RemoteException {
        return this.zzc.zza();
    }

    public final Bundle zzf() throws RemoteException {
        return this.zzc.zzd();
    }

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzea zzg() throws RemoteException {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgR)).booleanValue()) {
            return this.zzb.zzl();
        }
        return null;
    }

    public final com.google.android.gms.ads.internal.client.zzed zzh() throws RemoteException {
        return this.zzc.zzj();
    }

    public final zzbgg zzi() throws RemoteException {
        return this.zzc.zzl();
    }

    public final zzbgk zzj() throws RemoteException {
        return this.zzb.zzc().zza();
    }

    public final zzbgn zzk() throws RemoteException {
        return this.zzc.zzn();
    }

    public final IObjectWrapper zzl() throws RemoteException {
        return this.zzc.zzv();
    }

    public final IObjectWrapper zzm() throws RemoteException {
        return ObjectWrapper.wrap(this.zzb);
    }

    public final String zzn() throws RemoteException {
        return this.zzc.zzx();
    }

    public final String zzo() throws RemoteException {
        return this.zzc.zzy();
    }

    public final String zzp() throws RemoteException {
        return this.zzc.zzz();
    }

    public final String zzq() throws RemoteException {
        return this.zzc.zzB();
    }

    public final String zzs() throws RemoteException {
        return this.zzc.zzD();
    }

    public final String zzt() throws RemoteException {
        return this.zzc.zzE();
    }

    public final List zzu() throws RemoteException {
        return this.zzc.zzG();
    }

    public final void zzw() throws RemoteException {
        this.zzb.zzA();
    }

    public final void zzx() throws RemoteException {
        this.zzb.zzb();
    }

    public final void zzy(@Nullable com.google.android.gms.ads.internal.client.zzdj zzdjVar) throws RemoteException {
        this.zzb.zzC(zzdjVar);
    }

    public final void zzz(Bundle bundle) throws RemoteException {
        this.zzb.zzG(bundle);
    }

    public zzdnb(@Nullable String str, zzdih zzdihVar, zzdim zzdimVar, zzdsc zzdscVar) {
        this.zza = str;
        this.zzb = zzdihVar;
        this.zzc = zzdimVar;
        this.zzd = zzdscVar;
    }

    public final void zzF(com.google.android.gms.ads.internal.client.zzdt zzdtVar) throws RemoteException {
        try {
            if (!zzdtVar.zzf()) {
                this.zzd.zze();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Error in making CSI ping for reporting paid event callback", e);
        }
        this.zzb.zzQ(zzdtVar);
    }

    public final List zzv() throws RemoteException {
        if (zzI()) {
            return this.zzc.zzH();
        }
        return Collections.emptyList();
    }
}
