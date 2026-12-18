package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.admanager.AppEventListener;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdtb implements AppEventListener, zzcyt, com.google.android.gms.ads.internal.client.zza, zzcvr, zzcwl, zzcwm, zzcxf, zzcvu, zzfgt {
    private final List zza;
    private final zzdsp zzb;
    private long zzc;

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final void onAppEvent(String str, String str2) {
        zzg(AppEventListener.class, "onAppEvent", str, str2);
    }

    public final void zzd(zzfgm zzfgmVar, String str) {
        zzg(zzfgl.class, "onTaskSucceeded", str);
    }

    public final void zzdD(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzg(zzcvu.class, "onAdFailedToLoad", Integer.valueOf(zzeVar.zza), zzeVar.zzb, zzeVar.zzc);
    }

    public final void zzdE(zzfgm zzfgmVar, String str) {
        zzg(zzfgl.class, "onTaskCreated", str);
    }

    public final void zzdF(zzfgm zzfgmVar, String str, Throwable th) {
        zzg(zzfgl.class, "onTaskFailed", str, th.getClass().getSimpleName());
    }

    public final void zzdG(zzfgm zzfgmVar, String str) {
        zzg(zzfgl.class, "onTaskStarted", str);
    }

    public final void zzdj(Context context) {
        zzg(zzcwm.class, "onDestroy", context);
    }

    public final void zzdl(Context context) {
        zzg(zzcwm.class, "onPause", context);
    }

    public final void zzdm(Context context) {
        zzg(zzcwm.class, "onResume", context);
    }

    public final void zzdo(zzfcf zzfcfVar) {
    }

    public final void zzdu(zzbwa zzbwaVar, String str, String str2) {
        zzg(zzcvr.class, "onRewarded", zzbwaVar, str, str2);
    }

    public final void onAdClicked() {
        zzg(com.google.android.gms.ads.internal.client.zza.class, "onAdClicked", new Object[0]);
    }

    public final void zza() {
        zzg(zzcvr.class, "onAdClosed", new Object[0]);
    }

    public final void zzb() {
        zzg(zzcvr.class, "onAdLeftApplication", new Object[0]);
    }

    public final void zzc() {
        zzg(zzcvr.class, "onAdOpened", new Object[0]);
    }

    public final void zze() {
        zzg(zzcvr.class, "onRewardedVideoCompleted", new Object[0]);
    }

    public final void zzf() {
        zzg(zzcvr.class, "onRewardedVideoStarted", new Object[0]);
    }

    public final void zzs() {
        zzg(zzcwl.class, "onAdImpression", new Object[0]);
    }

    public zzdtb(zzdsp zzdspVar, zzcgz zzcgzVar) {
        this.zzb = zzdspVar;
        this.zza = Collections.singletonList(zzcgzVar);
    }

    private final void zzg(Class cls, String str, Object... objArr) {
        this.zzb.zza(this.zza, "Event-".concat(cls.getSimpleName()), str, objArr);
    }

    public final void zzdn(zzbvo zzbvoVar) {
        this.zzc = com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime();
        zzg(zzcyt.class, "onAdRequest", new Object[0]);
    }

    public final void zzt() {
        com.google.android.gms.ads.internal.util.zze.zza("Ad Request Latency : " + (com.google.android.gms.ads.internal.zzv.zzD().elapsedRealtime() - this.zzc));
        zzg(zzcxf.class, "onAdLoaded", new Object[0]);
    }
}
