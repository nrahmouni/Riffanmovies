package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzctg implements zzcyt, zzdei {
    private zzbvi zza;
    private final Context zzc;
    private final zzfhp zzd;
    private final VersionInfoParcel zze;
    private final Executor zzf;
    private boolean zzg = false;
    private boolean zzh = false;
    private final AtomicBoolean zzb = new AtomicBoolean();

    public final void zzdo(zzfcf zzfcfVar) {
    }

    public static /* synthetic */ void zzc(zzctg zzctgVar) {
        zzbcm.zze(zzctgVar.zzc);
        zzctgVar.zzh = true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a */
    public final void zzd() {
        zzbvi zzbviVar;
        zzbou zzbouVarZza;
        if (!this.zzb.getAndSet(true)) {
            int i = 3;
            if (((Boolean) zzbfc.zzj.zze()).booleanValue()) {
                i = 2;
            } else if (!((Boolean) zzbfc.zzk.zze()).booleanValue()) {
                if (((Boolean) zzbfc.zzi.zze()).booleanValue()) {
                    try {
                        String strOptString = new JSONObject(com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzc()).optString("local_flag_write");
                        if (TextUtils.equals(strOptString, "client")) {
                            i = 2;
                        } else if (!TextUtils.equals(strOptString, "service")) {
                            i = 1;
                        }
                    } catch (JSONException unused) {
                    }
                } else {
                    i = 1;
                }
            }
            int i2 = i - 1;
            if (i2 == 1) {
                zzbouVarZza = com.google.android.gms.ads.internal.zzv.zzg().zza(this.zzc, VersionInfoParcel.forPackage(), this.zzd);
                zzboo zzbooVar = zzbor.zza;
                this.zza = new zzbvk(this.zzc, zzbouVarZza.zza("google.afma.sdkConstants.getSdkConstants", zzbooVar, zzbooVar), this.zze);
                this.zzg = true;
            } else if (i2 == 2) {
                zzbouVarZza = com.google.android.gms.ads.internal.zzv.zzg().zzb(this.zzc, VersionInfoParcel.forPackage(), this.zzd);
                zzboo zzbooVar2 = zzbor.zza;
                this.zza = new zzbvk(this.zzc, zzbouVarZza.zza("google.afma.sdkConstants.getSdkConstants", zzbooVar2, zzbooVar2), this.zze);
                this.zzg = true;
            }
        }
        if (this.zzg && (zzbviVar = this.zza) != null) {
            o5.i iVarZza = zzbviVar.zza();
            if (!this.zzh && ((Boolean) zzbeu.zzi.zze()).booleanValue()) {
                iVarZza.addListener(new Runnable() { // from class: com.google.android.gms.internal.ads.zzctf
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzctg.zzc(this.zza);
                    }
                }, this.zzf);
            }
            zzcag.zza(iVarZza, "persistFlagsClient");
        }
    }

    public zzctg(Context context, zzfhp zzfhpVar, VersionInfoParcel versionInfoParcel, Executor executor) {
        this.zzc = context;
        this.zzd = zzfhpVar;
        this.zze = versionInfoParcel;
        this.zzf = executor;
    }

    public final void zzdn(zzbvo zzbvoVar) {
        zzd();
    }

    public final void zze(@Nullable com.google.android.gms.ads.nonagon.signalgeneration.zzbk zzbkVar) {
        zzd();
    }

    public final void zzf(@Nullable String str) {
        zzd();
    }
}
