package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.wrappers.Wrappers;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbda implements SharedPreferences.OnSharedPreferenceChangeListener {
    private Context zzg;
    private final Object zzb = new Object();
    private final ConditionVariable zzc = new ConditionVariable();
    private volatile boolean zzd = false;

    @VisibleForTesting
    public volatile boolean zza = false;

    @Nullable
    private SharedPreferences zze = null;
    private Bundle zzf = new Bundle();
    private JSONObject zzh = new JSONObject();
    private boolean zzi = false;
    private boolean zzj = false;

    public final boolean zze() {
        return this.zzj;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    private final void zzg(final SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.zzh = new JSONObject((String) zzbde.zza(new zzfvw() { // from class: com.google.android.gms.internal.ads.zzbcx
                    public final Object zza() {
                        return sharedPreferences.getString("flag_configuration", "{}");
                    }
                }));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            zzg(sharedPreferences);
        }
    }

    public final Object zzb(final zzbct zzbctVar) {
        if (!this.zzc.block(5000L)) {
            synchronized (this.zzb) {
                if (!this.zza) {
                    throw new IllegalStateException("Flags.initialize() was not called!");
                }
            }
        }
        if (!this.zzd || this.zze == null || this.zzj) {
            synchronized (this.zzb) {
                if (this.zzd && this.zze != null && !this.zzj) {
                }
                return zzbctVar.zzl();
            }
        }
        if (zzbctVar.zze() != 2) {
            return (zzbctVar.zze() == 1 && this.zzh.has(zzbctVar.zzm())) ? zzbctVar.zza(this.zzh) : zzbde.zza(new zzfvw() { // from class: com.google.android.gms.internal.ads.zzbcy
                public final Object zza() {
                    return zzbctVar.zzc(this.zza.zze);
                }
            });
        }
        Bundle bundle = this.zzf;
        return bundle == null ? zzbctVar.zzl() : zzbctVar.zzb(bundle);
    }

    public final Object zzc(zzbct zzbctVar) {
        return (this.zzd || this.zza) ? zzb(zzbctVar) : zzbctVar.zzl();
    }

    public final void zzd(Context context) {
        SharedPreferences sharedPreferencesZza;
        final SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        if (this.zzd) {
            return;
        }
        synchronized (this.zzb) {
            if (this.zzd) {
                return;
            }
            if (!this.zza) {
                this.zza = true;
            }
            this.zzi = TextUtils.equals(context.getPackageName(), "com.google.android.gms");
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.zzg = context;
            try {
                this.zzf = Wrappers.packageManager(context).getApplicationInfo(this.zzg.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            }
            try {
                Context context2 = this.zzg;
                Context remoteContext = GooglePlayServicesUtilLight.getRemoteContext(context2);
                if (remoteContext != null || context2 == null || (remoteContext = context2.getApplicationContext()) != null) {
                    context2 = remoteContext;
                }
                if (context2 != null) {
                    com.google.android.gms.ads.internal.client.zzbd.zzb();
                    sharedPreferencesZza = zzbcv.zza(context2);
                } else {
                    sharedPreferencesZza = null;
                }
                if (sharedPreferencesZza != null) {
                    zzbft.zzc(new zzbcz(this, sharedPreferencesZza));
                }
                if (!this.zzi) {
                    zzbem zzbemVar = zzbeu.zzd;
                    if (((Long) zzbemVar.zze()).longValue() > 0 && zzbcm.zza(this.zzg) >= ((Long) zzbemVar.zze()).longValue()) {
                        this.zzj = true;
                        this.zzd = true;
                        this.zza = false;
                        this.zzc.open();
                        return;
                    }
                }
                if (!this.zzi) {
                    zzbem zzbemVar2 = zzbeu.zzf;
                    if (((Long) zzbemVar2.zze()).longValue() > 0 && zzbcm.zzb(this.zzg) >= ((Long) zzbemVar2.zze()).longValue()) {
                        this.zzj = true;
                        this.zzd = true;
                        this.zza = false;
                        this.zzc.open();
                        return;
                    }
                }
                Context context3 = this.zzg;
                if (((Boolean) zzbfc.zzg.zze()).booleanValue()) {
                    context2 = this.zzg;
                } else if (((Boolean) zzbfc.zzh.zze()).booleanValue() && (sharedPreferences = context3.getSharedPreferences("admob", 0)) != null) {
                    try {
                        if (new JSONObject((String) zzbde.zza(new zzfvw() { // from class: com.google.android.gms.internal.ads.zzbcw
                            public final Object zza() {
                                return sharedPreferences.getString("app_settings_json", "{}");
                            }
                        })).optBoolean("local_flags_enabled")) {
                            context2 = this.zzg;
                        }
                    } catch (JSONException unused2) {
                    }
                }
                if (context2 == null) {
                    this.zza = false;
                    this.zzc.open();
                    return;
                }
                com.google.android.gms.ads.internal.client.zzbd.zzb();
                this.zze = zzbcv.zza(context2);
                if (!((Boolean) zzbfc.zza.zze()).booleanValue() && (sharedPreferences2 = this.zze) != null) {
                    sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                }
                zzg(this.zze);
                this.zzd = true;
                this.zza = false;
                this.zzc.open();
            } catch (Throwable th) {
                this.zza = false;
                this.zzc.open();
                throw th;
            }
        }
    }
}
