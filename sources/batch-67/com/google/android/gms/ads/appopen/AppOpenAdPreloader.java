package com.google.android.gms.ads.appopen;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzeo;
import com.google.android.gms.ads.internal.client.zzey;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.preload.PreloadCallbackV2;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class AppOpenAdPreloader {
    private AppOpenAdPreloader() {
    }

    public static boolean start(@NonNull String str, @NonNull PreloadConfiguration preloadConfiguration) {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza == null) {
            return false;
        }
        return zzeoVarZza.zzi(str, preloadConfiguration);
    }

    public static boolean destroy(@NonNull String str) {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza == null) {
            return false;
        }
        return zzeoVarZza.zzg(str);
    }

    public static void destroyAll() {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza != null) {
            zzeoVarZza.zzf();
        }
    }

    @Nullable
    public static PreloadConfiguration getConfiguration(@NonNull String str) {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza == null) {
            return null;
        }
        return zzeoVarZza.zzd(str);
    }

    @NonNull
    public static Map<String, PreloadConfiguration> getConfigurations() {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza == null) {
            return new HashMap();
        }
        return zzeoVarZza.zze();
    }

    public static int getNumAdsAvailable(@NonNull String str) {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza == null) {
            return 0;
        }
        return zzeoVarZza.zzb(str);
    }

    public static boolean isAdAvailable(@NonNull String str) {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza == null) {
            return false;
        }
        return zzeoVarZza.zzh(str);
    }

    @Nullable
    public static AppOpenAd pollAd(@NonNull String str) {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza == null) {
            return null;
        }
        return zzeoVarZza.zza(str);
    }

    public static boolean start(@NonNull String str, @NonNull PreloadConfiguration preloadConfiguration, @NonNull PreloadCallbackV2 preloadCallbackV2) {
        zzeo zzeoVarZza = zza();
        if (zzeoVarZza == null) {
            return false;
        }
        return zzeoVarZza.zzj(str, preloadConfiguration, preloadCallbackV2);
    }

    @Nullable
    private static zzeo zza() {
        zzeo zzeoVar = (zzeo) zzey.zzf().zzg(AdFormat.APP_OPEN_AD);
        if (zzeoVar == null) {
            zzo.zzj("Failed to get a preloader. Call MobileAds.initialize() prior to calling preload APIs.");
        }
        return zzeoVar;
    }
}
