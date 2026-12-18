package com.google.android.gms.internal.ads;

import com.google.ads.mediation.unity.UnityMediationAdapter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdqr implements zzcyt, zzcxf, zzcvu, zzcwl, com.google.android.gms.ads.internal.client.zza, zzdbf {
    private final zzbca zza;
    private boolean zzb = false;

    public final synchronized void onAdClicked() {
        if (this.zzb) {
            this.zza.zzc(8);
        } else {
            this.zza.zzc(7);
            this.zzb = true;
        }
    }

    public final void zzdn(zzbvo zzbvoVar) {
    }

    public final void zzl(boolean z) {
        this.zza.zzc(true != z ? 1108 : 1107);
    }

    public final void zzn(boolean z) {
        this.zza.zzc(true != z ? 1106 : 1105);
    }

    public final synchronized void zzs() {
        this.zza.zzc(6);
    }

    public final void zzdD(com.google.android.gms.ads.internal.client.zze zzeVar) {
        switch (zzeVar.zza) {
            case 1:
                this.zza.zzc(UnityMediationAdapter.ERROR_INVALID_SERVER_PARAMETERS);
                break;
            case 2:
                this.zza.zzc(UnityMediationAdapter.ERROR_PLACEMENT_STATE_NO_FILL);
                break;
            case 3:
                this.zza.zzc(5);
                break;
            case 4:
                this.zza.zzc(UnityMediationAdapter.ERROR_PLACEMENT_STATE_DISABLED);
                break;
            case 5:
                this.zza.zzc(UnityMediationAdapter.ERROR_NULL_CONTEXT);
                break;
            case 6:
                this.zza.zzc(UnityMediationAdapter.ERROR_CONTEXT_NOT_ACTIVITY);
                break;
            case 7:
                this.zza.zzc(UnityMediationAdapter.ERROR_AD_NOT_READY);
                break;
            default:
                this.zza.zzc(4);
                break;
        }
    }

    public final void zzdo(final zzfcf zzfcfVar) {
        this.zza.zzb(new zzbbz() { // from class: com.google.android.gms.internal.ads.zzdqn
            public final void zza(zzbch$zzt.zza zzaVar) {
                zzbch$zza.zzb zzbVar = (zzbch$zza.zzb) zzaVar.zze().zzbc();
                zzbch$zzi.zza zzaVar2 = (zzbch$zzi.zza) zzaVar.zze().zzad().zzbc();
                zzaVar2.zzo(zzfcfVar.zzb.zzb.zzb);
                zzbVar.zzT(zzaVar2);
                zzaVar.zzG(zzbVar);
            }
        });
    }

    public final void zzh() {
        this.zza.zzc(1109);
    }

    public final void zzi(final zzbch$zzb zzbch_zzb) {
        zzbbz zzbbzVar = new zzbbz() { // from class: com.google.android.gms.internal.ads.zzdqq
            public final void zza(zzbch$zzt.zza zzaVar) {
                zzaVar.zzJ(zzbch_zzb);
            }
        };
        zzbca zzbcaVar = this.zza;
        zzbcaVar.zzb(zzbbzVar);
        zzbcaVar.zzc(1103);
    }

    public final void zzj(final zzbch$zzb zzbch_zzb) {
        zzbbz zzbbzVar = new zzbbz() { // from class: com.google.android.gms.internal.ads.zzdqo
            public final void zza(zzbch$zzt.zza zzaVar) {
                zzaVar.zzJ(zzbch_zzb);
            }
        };
        zzbca zzbcaVar = this.zza;
        zzbcaVar.zzb(zzbbzVar);
        zzbcaVar.zzc(1102);
    }

    public final void zzm(final zzbch$zzb zzbch_zzb) {
        zzbbz zzbbzVar = new zzbbz() { // from class: com.google.android.gms.internal.ads.zzdqp
            public final void zza(zzbch$zzt.zza zzaVar) {
                zzaVar.zzJ(zzbch_zzb);
            }
        };
        zzbca zzbcaVar = this.zza;
        zzbcaVar.zzb(zzbbzVar);
        zzbcaVar.zzc(1104);
    }

    public final void zzt() {
        this.zza.zzc(3);
    }

    public zzdqr(zzbca zzbcaVar, zzezo zzezoVar) {
        this.zza = zzbcaVar;
        zzbcaVar.zzc(2);
        if (zzezoVar != null) {
            zzbcaVar.zzc(1101);
        }
    }
}
