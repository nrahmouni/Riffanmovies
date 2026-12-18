package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.collection.ArrayMap;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdgh implements zzcxf, com.google.android.gms.ads.internal.overlay.zzr, zzcwl {

    @Nullable
    @VisibleForTesting
    public zzecz zza;
    private final Context zzb;

    @Nullable
    private final zzcfe zzc;
    private final zzfbt zzd;
    private final VersionInfoParcel zze;
    private final zzecx zzf;

    public zzdgh(Context context, @Nullable zzcfe zzcfeVar, zzfbt zzfbtVar, VersionInfoParcel versionInfoParcel, zzecx zzecxVar) {
        this.zzb = context;
        this.zzc = zzcfeVar;
        this.zzd = zzfbtVar;
        this.zze = versionInfoParcel;
        this.zzf = zzecxVar;
    }

    public final void zzdH() {
    }

    public final void zzdk() {
    }

    public final void zzds() {
    }

    public final void zzdv() {
    }

    public final void zzdw(int i) {
        this.zza = null;
    }

    private final boolean zzg() {
        return ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfx)).booleanValue() && this.zzf.zzd();
    }

    public final void zzdt() {
        zzcfe zzcfeVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfA)).booleanValue() || (zzcfeVar = this.zzc) == null) {
            return;
        }
        if (this.zza != null || zzg()) {
            if (this.zza != null) {
                zzcfeVar.zzd("onSdkImpression", new ArrayMap());
            } else {
                this.zzf.zzb();
            }
        }
    }

    public final void zzt() {
        zzcfe zzcfeVar;
        zzecw zzecwVar;
        zzecv zzecvVar;
        zzfbt zzfbtVar = this.zzd;
        if (!zzfbtVar.zzT || (zzcfeVar = this.zzc) == null) {
            return;
        }
        if (com.google.android.gms.ads.internal.zzv.zzC().zzl(this.zzb)) {
            if (zzg()) {
                this.zzf.zzc();
                return;
            }
            VersionInfoParcel versionInfoParcel = this.zze;
            String str = versionInfoParcel.buddyApkVersion + "." + versionInfoParcel.clientJarVersion;
            zzfcr zzfcrVar = zzfbtVar.zzV;
            String strZza = zzfcrVar.zza();
            if (zzfcrVar.zzc() == 1) {
                zzecvVar = zzecv.zzc;
                zzecwVar = zzecw.zzb;
            } else {
                zzecwVar = zzfbtVar.zzY == 2 ? zzecw.zzd : zzecw.zza;
                zzecvVar = zzecv.zza;
            }
            zzecz zzeczVarZza = com.google.android.gms.ads.internal.zzv.zzC().zza(str, zzcfeVar.zzG(), "", "javascript", strZza, zzecwVar, zzecvVar, zzfbtVar.zzal);
            this.zza = zzeczVarZza;
            if (zzeczVarZza != null) {
                zzfld zzfldVarZza = zzeczVarZza.zza();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfw)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzv.zzC().zzj(zzfldVarZza, zzcfeVar.zzG());
                    Iterator it = zzcfeVar.zzV().iterator();
                    while (it.hasNext()) {
                        com.google.android.gms.ads.internal.zzv.zzC().zzg(zzfldVarZza, (View) it.next());
                    }
                } else {
                    com.google.android.gms.ads.internal.zzv.zzC().zzj(zzfldVarZza, zzcfeVar.zzF());
                }
                zzcfeVar.zzat(this.zza);
                com.google.android.gms.ads.internal.zzv.zzC().zzk(zzfldVarZza);
                zzcfeVar.zzd("onSdkLoaded", new ArrayMap());
            }
        }
    }

    public final void zzs() {
        zzcfe zzcfeVar;
        if (zzg()) {
            this.zzf.zzb();
        } else if (this.zza != null && (zzcfeVar = this.zzc) != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfA)).booleanValue()) {
                zzcfeVar.zzd("onSdkImpression", new ArrayMap());
            }
        }
    }
}
