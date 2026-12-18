package com.google.android.gms.ads.rewarded;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.client.zzey;
import com.google.android.gms.ads.internal.client.zzfc;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.ads.preload.PreloadCallbackV2;
import com.google.android.gms.ads.preload.PreloadConfiguration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class RewardedAdPreloader {
    private RewardedAdPreloader() {
    }

    public static boolean start(@NonNull String str, @NonNull PreloadConfiguration preloadConfiguration) {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza == null) {
            return false;
        }
        return zzfcVarZza.zzi(str, preloadConfiguration);
    }

    public static boolean destroy(@NonNull String str) {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza == null) {
            return false;
        }
        return zzfcVarZza.zzg(str);
    }

    public static void destroyAll() {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza != null) {
            zzfcVarZza.zzf();
        }
    }

    @Nullable
    public static PreloadConfiguration getConfiguration(@NonNull String str) {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza == null) {
            return null;
        }
        return zzfcVarZza.zzd(str);
    }

    @NonNull
    public static Map<String, PreloadConfiguration> getConfigurations() {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza == null) {
            return new HashMap();
        }
        return zzfcVarZza.zze();
    }

    public static int getNumAdsAvailable(@NonNull String str) {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza == null) {
            return 0;
        }
        return zzfcVarZza.zzb(str);
    }

    public static boolean isAdAvailable(@NonNull String str) {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza == null) {
            return false;
        }
        return zzfcVarZza.zzh(str);
    }

    @Nullable
    public static RewardedAd pollAd(@NonNull String str) {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza == null) {
            return null;
        }
        return zzfcVarZza.zza(str);
    }

    public static boolean start(@NonNull String str, @NonNull PreloadConfiguration preloadConfiguration, @NonNull PreloadCallbackV2 preloadCallbackV2) {
        zzfc zzfcVarZza = zza();
        if (zzfcVarZza == null) {
            return false;
        }
        return zzfcVarZza.zzj(str, preloadConfiguration, preloadCallbackV2);
    }

    @Nullable
    private static zzfc zza() {
        zzfc zzfcVar = (zzfc) zzey.zzf().zzg(AdFormat.REWARDED);
        if (zzfcVar == null) {
            zzo.zzl("Failed to get a preloader. Call MobileAds.initialize() prior to calling preload APIs.", null);
        }
        return zzfcVar;
    }
}
