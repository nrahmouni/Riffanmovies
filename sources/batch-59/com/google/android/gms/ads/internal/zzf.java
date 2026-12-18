package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.internal.client.zzbd;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbct;
import com.google.android.gms.internal.ads.zzbdc;
import com.google.android.gms.internal.ads.zzbok;
import com.google.android.gms.internal.ads.zzboo;
import com.google.android.gms.internal.ads.zzbor;
import com.google.android.gms.internal.ads.zzbou;
import com.google.android.gms.internal.ads.zzbzk;
import com.google.android.gms.internal.ads.zzcad;
import com.google.android.gms.internal.ads.zzcag;
import com.google.android.gms.internal.ads.zzdsb;
import com.google.android.gms.internal.ads.zzdsc;
import com.google.android.gms.internal.ads.zzfha;
import com.google.android.gms.internal.ads.zzfhb;
import com.google.android.gms.internal.ads.zzfhp;
import com.google.android.gms.internal.ads.zzgci;
import com.google.android.gms.internal.ads.zzgdb;
import com.google.android.gms.internal.ads.zzgdm;
import o5.i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzf {
    private Context zza;
    private long zzb = 0L;

    public final void zzc(Context context, VersionInfoParcel versionInfoParcel, String str, @Nullable Runnable runnable, zzfhp zzfhpVar, @Nullable zzdsc zzdscVar, @Nullable Long l, boolean z) {
        zzd(context, versionInfoParcel, true, null, str, null, runnable, zzfhpVar, zzdscVar, l, z);
    }

    @VisibleForTesting
    public final void zzd(Context context, VersionInfoParcel versionInfoParcel, boolean z, @Nullable zzbzk zzbzkVar, String str, @Nullable String str2, @Nullable Runnable runnable, final zzfhp zzfhpVar, @Nullable final zzdsc zzdscVar, @Nullable final Long l, boolean z2) {
        PackageInfo packageInfo;
        if (zzv.zzD().elapsedRealtime() - this.zzb < 5000) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Not retrying to fetch app settings");
            return;
        }
        this.zzb = zzv.zzD().elapsedRealtime();
        if (zzbzkVar != null && !TextUtils.isEmpty(zzbzkVar.zzc())) {
            if (zzv.zzD().currentTimeMillis() - zzbzkVar.zza() <= ((Long) zzbd.zzc().zzb(zzbdc.zzer)).longValue() && zzbzkVar.zzi()) {
                return;
            }
        }
        if (context == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Context not provided to fetch application settings");
            return;
        }
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("App settings could not be fetched. Required parameters missing");
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        this.zza = applicationContext;
        final zzfhb zzfhbVarZza = zzfha.zza(context, 4);
        zzfhbVarZza.zzi();
        zzbou zzbouVarZza = zzv.zzg().zza(this.zza, versionInfoParcel, zzfhpVar);
        zzboo zzbooVar = zzbor.zza;
        zzbok zzbokVarZza = zzbouVarZza.zza("google.afma.config.fetchAppSettings", zzbooVar, zzbooVar);
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("app_id", str);
            } else if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("ad_unit_id", str2);
            }
            jSONObject.put("is_init", z);
            jSONObject.put("pn", context.getPackageName());
            zzbct zzbctVar = zzbdc.zza;
            jSONObject.put("experiment_ids", TextUtils.join(",", zzbd.zza().zza()));
            jSONObject.put("js", versionInfoParcel.afmaVersion);
            if (((Boolean) zzbd.zzc().zzb(zzbdc.zzjL)).booleanValue()) {
                jSONObject.put("inspector_enabled", z2);
            }
            try {
                ApplicationInfo applicationInfo = this.zza.getApplicationInfo();
                if (applicationInfo != null && (packageInfo = Wrappers.packageManager(context).getPackageInfo(applicationInfo.packageName, 0)) != null) {
                    jSONObject.put("version", packageInfo.versionCode);
                }
            } catch (PackageManager.NameNotFoundException unused) {
                com.google.android.gms.ads.internal.util.zze.zza("Error fetching PackageInfo.");
            }
            i iVarZzb = zzbokVarZza.zzb(jSONObject);
            zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.ads.internal.zzd
                public final i zza(Object obj) {
                    return zzf.zza(this.zza, l, zzdscVar, zzfhbVarZza, zzfhpVar, (JSONObject) obj);
                }
            };
            zzgdm zzgdmVar = zzcad.zzg;
            i iVarZzn = zzgdb.zzn(iVarZzb, zzgciVar, zzgdmVar);
            if (runnable != null) {
                iVarZzb.addListener(runnable, zzgdmVar);
            }
            if (l != null) {
                iVarZzb.addListener(new Runnable() { // from class: com.google.android.gms.ads.internal.zze
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzf zzfVar = this.zza;
                        zzf.zzf(zzdscVar, "cld_r", zzv.zzD().elapsedRealtime() - l.longValue());
                    }
                }, zzgdmVar);
            }
            if (((Boolean) zzbd.zzc().zzb(zzbdc.zzhU)).booleanValue()) {
                zzcag.zzb(iVarZzn, "ConfigLoader.maybeFetchNewAppSettings");
            } else {
                zzcag.zza(iVarZzn, "ConfigLoader.maybeFetchNewAppSettings");
            }
        } catch (Exception e) {
            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("Error requesting application settings", e);
            zzfhbVarZza.zzh(e);
            zzfhbVarZza.zzg(false);
            zzfhpVar.zzc(zzfhbVarZza.zzm());
        }
    }

    public static /* synthetic */ i zza(zzf zzfVar, Long l, zzdsc zzdscVar, zzfhb zzfhbVar, zzfhp zzfhpVar, JSONObject jSONObject) throws JSONException {
        boolean zOptBoolean = jSONObject.optBoolean("isSuccessful", false);
        if (zOptBoolean) {
            zzv.zzp().zzi().zzs(jSONObject.getString("appSettingsJson"));
            if (l != null) {
                zzf(zzdscVar, "cld_s", zzv.zzD().elapsedRealtime() - l.longValue());
            }
        }
        String strOptString = jSONObject.optString("errorMessage", "");
        if (!TextUtils.isEmpty(strOptString)) {
            zzfhbVar.zzc(strOptString);
        }
        zzfhbVar.zzg(zOptBoolean);
        zzfhpVar.zzc(zzfhbVar.zzm());
        return zzgdb.zzh(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzf(zzdsc zzdscVar, String str, long j) {
        if (zzdscVar != null) {
            if (((Boolean) zzbd.zzc().zzb(zzbdc.zzmR)).booleanValue()) {
                zzdsb zzdsbVarZza = zzdscVar.zza();
                zzdsbVarZza.zzb("action", "lat_init");
                zzdsbVarZza.zzb(str, Long.toString(j));
                zzdsbVarZza.zzj();
            }
        }
    }

    public final void zze(Context context, VersionInfoParcel versionInfoParcel, String str, zzbzk zzbzkVar, zzfhp zzfhpVar, boolean z) {
        zzd(context, versionInfoParcel, false, zzbzkVar, zzbzkVar != null ? zzbzkVar.zzb() : null, str, null, zzfhpVar, null, null, z);
    }
}
