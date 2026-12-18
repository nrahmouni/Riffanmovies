package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdaf implements AppEventListener, OnAdMetadataChangedListener, zzcvr, com.google.android.gms.ads.internal.client.zza, zzcyd, zzcwl, zzcxq, com.google.android.gms.ads.internal.overlay.zzr, zzcwh, zzddw {
    private final zzdac zza = new zzdac(this, null);
    private zzekq zzb;
    private zzeku zzc;
    private zzexr zzd;
    private zzfaw zze;

    public final zzdac zzi() {
        return this.zza;
    }

    private static void zzn(Object obj, zzdad zzdadVar) {
        if (obj != null) {
            zzdadVar.zza(obj);
        }
    }

    public final void onAdClicked() {
        zzn(this.zzb, new zzcyv());
        zzn(this.zzc, new zzcyw());
    }

    public final void onAdMetadataChanged() {
        zzn(this.zze, new zzczb());
    }

    public final void onAppEvent(String str, String str2) {
        zzn(this.zzb, new zzczh(str, str2));
    }

    public final void zza() {
        zzn(this.zzb, new zzdad() { // from class: com.google.android.gms.internal.ads.zzdaa
            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzekq) obj).zza();
            }
        });
        zzn(this.zze, new zzdad() { // from class: com.google.android.gms.internal.ads.zzdab
            @Override // com.google.android.gms.internal.ads.zzdad
            public final void zza(Object obj) {
                ((zzfaw) obj).zza();
            }
        });
    }

    public final void zzb() {
        zzn(this.zzb, new zzczt());
        zzn(this.zze, new zzczu());
    }

    public final void zzc() {
        zzn(this.zzb, new zzczc());
        zzn(this.zze, new zzczd());
    }

    public final void zzdH() {
        zzn(this.zzd, new zzczo());
    }

    @Override // com.google.android.gms.internal.ads.zzddw
    public final void zzdf() {
        zzn(this.zzb, new zzczq());
        zzn(this.zzc, new zzczv());
        zzn(this.zze, new zzczw());
        zzn(this.zzd, new zzczx());
    }

    public final void zzdk() {
        zzn(this.zzd, new zzcza());
    }

    public final void zzds() {
        zzn(this.zzd, new zzczn());
    }

    public final void zzdt() {
        zzn(this.zzd, new zzczj());
    }

    public final void zzdu(zzbwa zzbwaVar, String str, String str2) {
        zzn(this.zzb, new zzcze(zzbwaVar, str, str2));
        zzn(this.zze, new zzczg(zzbwaVar, str, str2));
    }

    public final void zzdv() {
        zzn(this.zzd, new zzczp());
    }

    public final void zzdw(int i) {
        zzn(this.zzd, new zzczr(i));
    }

    public final void zze() {
        zzn(this.zzb, new zzcyu());
        zzn(this.zze, new zzczf());
    }

    public final void zzf() {
        zzn(this.zzb, new zzcyx());
        zzn(this.zze, new zzcyy());
    }

    public final void zzg() {
        zzn(this.zzd, new zzczs());
    }

    public final void zzh(com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzn(this.zzb, new zzczk(zztVar));
        zzn(this.zze, new zzczl(zztVar));
        zzn(this.zzd, new zzczm(zztVar));
    }

    public final void zzr(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzn(this.zze, new zzczy(zzeVar));
        zzn(this.zzb, new zzczz(zzeVar));
    }

    public final void zzs() {
        zzn(this.zzb, new zzcyz());
    }

    @Override // com.google.android.gms.internal.ads.zzddw
    public final void zzu() {
        zzn(this.zzb, new zzczi());
    }
}
