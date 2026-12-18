package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzbfl {
    public static final zzbem zza = zzbem.zzb("gads:dynamite_load:fail:sample_rate", 10000L);
    public static final zzbem zzb = zzbem.zzd("gads:report_dynamite_crash_in_background_thread", false);
    public static final zzbem zzc = new zzbem("gads:public_beta:traffic_multiplier", "1.0", 4);
    public static final zzbem zzd = new zzbem("gads:sdk_crash_report_class_prefix", "com.google.", 4);
    public static final zzbem zze;
    public static final zzbem zzf;

    static {
        zzbem.zzd("gads:sdk_crash_report_enabled", false);
        zze = zzbem.zzd("gads:sdk_crash_report_full_stacktrace", false);
        zzf = zzbem.zza("gads:trapped_exception_sample_rate", 0.01d);
    }
}
