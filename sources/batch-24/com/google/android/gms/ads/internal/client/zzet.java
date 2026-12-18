package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.preload.PreloadCallback;
import com.google.android.gms.ads.preload.PreloadConfiguration;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
final class zzet extends zzcd {
    public final /* synthetic */ PreloadCallback zza;

    public zzet(zzey zzeyVar, PreloadCallback preloadCallback) {
        this.zza = preloadCallback;
    }

    public final void zze(zzfv zzfvVar) {
        PreloadConfiguration preloadConfigurationZzh = com.google.android.gms.ads.internal.util.client.zzf.zzh(zzfvVar);
        if (preloadConfigurationZzh != null) {
            this.zza.onAdsAvailable(preloadConfigurationZzh);
        }
    }

    public final void zzf(zzfv zzfvVar) {
        PreloadConfiguration preloadConfigurationZzh = com.google.android.gms.ads.internal.util.client.zzf.zzh(zzfvVar);
        if (preloadConfigurationZzh != null) {
            this.zza.onAdsExhausted(preloadConfigurationZzh);
        }
    }
}
