package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdti {
    private final zzblc zza;

    public zzdti(zzblc zzblcVar) {
        this.zza = zzblcVar;
    }

    public final void zza() throws RemoteException {
        zzs(new zzdtg("initialize", null));
    }

    public final void zzb(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("interstitial", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onAdClicked";
        this.zza.zzb(zzdtg.zza(zzdtgVar));
    }

    public final void zzc(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("interstitial", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onAdClosed";
        zzs(zzdtgVar);
    }

    public final void zzd(long j, int i) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("interstitial", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onAdFailedToLoad";
        zzdtgVar.zzd = Integer.valueOf(i);
        zzs(zzdtgVar);
    }

    public final void zze(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("interstitial", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onAdLoaded";
        zzs(zzdtgVar);
    }

    public final void zzf(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("interstitial", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdtgVar);
    }

    public final void zzg(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("interstitial", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onAdOpened";
        zzs(zzdtgVar);
    }

    public final void zzh(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("creation", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "nativeObjectCreated";
        zzs(zzdtgVar);
    }

    public final void zzi(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("creation", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "nativeObjectNotCreated";
        zzs(zzdtgVar);
    }

    public final void zzj(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onAdClicked";
        zzs(zzdtgVar);
    }

    public final void zzk(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onRewardedAdClosed";
        zzs(zzdtgVar);
    }

    public final void zzl(long j, zzbwq zzbwqVar) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onUserEarnedReward";
        zzdtgVar.zze = zzbwqVar.zzf();
        zzdtgVar.zzf = Integer.valueOf(zzbwqVar.zze());
        zzs(zzdtgVar);
    }

    public final void zzm(long j, int i) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onRewardedAdFailedToLoad";
        zzdtgVar.zzd = Integer.valueOf(i);
        zzs(zzdtgVar);
    }

    public final void zzn(long j, int i) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onRewardedAdFailedToShow";
        zzdtgVar.zzd = Integer.valueOf(i);
        zzs(zzdtgVar);
    }

    public final void zzo(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onAdImpression";
        zzs(zzdtgVar);
    }

    public final void zzp(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onRewardedAdLoaded";
        zzs(zzdtgVar);
    }

    public final void zzq(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onNativeAdObjectNotAvailable";
        zzs(zzdtgVar);
    }

    public final void zzr(long j) throws RemoteException {
        zzdtg zzdtgVar = new zzdtg("rewarded", null);
        zzdtgVar.zza = Long.valueOf(j);
        zzdtgVar.zzc = "onRewardedAdOpened";
        zzs(zzdtgVar);
    }

    private final void zzs(zzdtg zzdtgVar) throws RemoteException {
        String strZza = zzdtg.zza(zzdtgVar);
        String strConcat = "Dispatching AFMA event on publisher webview: ".concat(strZza);
        int i = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
        this.zza.zzb(strZza);
    }
}
