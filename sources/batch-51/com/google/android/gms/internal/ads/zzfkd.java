package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzfkd {
    private final zzdsc zza;
    private final String zzb;

    private final void zzq(@Nullable String str, String str2, long j, int i, int i2, @Nullable String str3, @Nullable zzfkl zzfklVar, String str4) {
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzb(str2, Long.toString(j));
        zzdsbVarZza.zzb("app", this.zzb);
        if (zzfklVar != null) {
            zzdsbVarZza.zzb("ad_unit_id", zzfklVar.zzb());
            zzdsbVarZza.zzb("ad_format", zzfklVar.zza());
            zzdsbVarZza.zzb("pid", zzfklVar.zzc());
        }
        zzdsbVarZza.zzb("action", str);
        if (str3 != null) {
            zzdsbVarZza.zzb("gqi", str3);
        }
        if (i >= 0) {
            zzdsbVarZza.zzb("max_ads", Integer.toString(i));
        }
        if (i2 >= 0) {
            zzdsbVarZza.zzb("cache_size", Integer.toString(i2));
        }
        zzdsbVarZza.zzb("pv", str4);
        zzdsbVarZza.zzj();
    }

    private final void zzr(String str, long j, @Nullable String str2, @Nullable String str3, AdFormat adFormat, int i, int i2, int i3, String str4) {
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzb("action", str);
        zzdsbVarZza.zzb("pat", Long.toString(j));
        zzdsbVarZza.zzb("app", this.zzb);
        zzdsbVarZza.zzb("ad_format", adFormat.name().toLowerCase(Locale.ENGLISH));
        zzdsbVarZza.zzb("max_ads", Integer.toString(i));
        zzdsbVarZza.zzb("cache_size", Integer.toString(i2));
        zzdsbVarZza.zzb("pas", Integer.toString(i3));
        zzdsbVarZza.zzb("pv", "2");
        zzdsbVarZza.zzb("ad_unit_id", str3);
        zzdsbVarZza.zzb("pid", str2);
        zzdsbVarZza.zzj();
    }

    public final void zza(int i, int i2, long j, zzfkl zzfklVar) {
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzb("action", "cache_resize");
        zzdsbVarZza.zzb("cs_ts", Long.toString(j));
        zzdsbVarZza.zzb("app", this.zzb);
        zzdsbVarZza.zzb("orig_ma", Integer.toString(i));
        zzdsbVarZza.zzb("max_ads", Integer.toString(i2));
        zzdsbVarZza.zzb("ad_format", zzfklVar.zza());
        zzdsbVarZza.zzb("ad_unit_id", zzfklVar.zzb());
        zzdsbVarZza.zzb("pid", zzfklVar.zzc());
        zzdsbVarZza.zzb("pv", "1");
        zzdsbVarZza.zzj();
    }

    public final void zzb(long j, String str, String str2, AdFormat adFormat, int i, int i2) {
        zzr("pd", j, str, str2, adFormat, i, i2, 1, "2");
    }

    public final void zzc(long j, AdFormat adFormat, int i) {
        zzr("pda", j, null, null, adFormat, -1, -1, i, "2");
    }

    public final void zzd(long j, String str, @Nullable String str2, AdFormat adFormat, int i, int i2) {
        zzr("pgc", j, str, str2, adFormat, i, i2, 1, "2");
    }

    public final void zze(AdFormat adFormat, long j, int i) {
        zzr("pgcs", j, null, null, adFormat, -1, -1, i, "2");
    }

    public final void zzf(int i, long j, String str, @Nullable String str2, AdFormat adFormat, int i2) {
        zzr("pnav", j, str, str2, adFormat, i2, i, 1, "2");
    }

    public final void zzg(long j, String str) {
        zzq("poll_ad", "ppacwe_ts", j, -1, -1, null, null, "2");
    }

    public final void zzh(int i, int i2, long j, @Nullable Long l, @Nullable String str, @Nullable zzfkl zzfklVar, String str2) {
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzb("plaac_ts", Long.toString(j));
        zzdsbVarZza.zzb("app", this.zzb);
        zzdsbVarZza.zzb("max_ads", Integer.toString(i));
        zzdsbVarZza.zzb("cache_size", Integer.toString(i2));
        zzdsbVarZza.zzb("action", "is_ad_available");
        if (zzfklVar != null) {
            zzdsbVarZza.zzb("ad_unit_id", zzfklVar.zzb());
            zzdsbVarZza.zzb("pid", zzfklVar.zzc());
            zzdsbVarZza.zzb("ad_format", zzfklVar.zza());
        }
        if (l != null) {
            zzdsbVarZza.zzb("plaay_ts", Long.toString(l.longValue()));
        }
        if (str != null) {
            zzdsbVarZza.zzb("gqi", str);
        }
        zzdsbVarZza.zzb("pv", str2);
        zzdsbVarZza.zzj();
    }

    public final void zzi(long j, @Nullable String str, zzfkl zzfklVar, int i, int i2, String str2) {
        zzq("paa", "pano_ts", j, i, i2, str, zzfklVar, str2);
    }

    public final void zzj(long j, zzfkl zzfklVar, int i, String str) {
        zzq("pae", "paeo_ts", j, i, 0, null, zzfklVar, str);
    }

    public final void zzk(long j, zzfkl zzfklVar, com.google.android.gms.ads.internal.client.zze zzeVar, int i, int i2, String str) {
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzb("action", "pftla");
        zzdsbVarZza.zzb("pftlat_ts", Long.toString(j));
        zzdsbVarZza.zzb("pftlaec", Integer.toString(zzeVar.zza));
        zzdsbVarZza.zzb("app", this.zzb);
        zzdsbVarZza.zzb("ad_format", zzfklVar.zza());
        zzdsbVarZza.zzb("max_ads", Integer.toString(i));
        zzdsbVarZza.zzb("cache_size", Integer.toString(i2));
        zzdsbVarZza.zzb("ad_unit_id", zzfklVar.zzb());
        zzdsbVarZza.zzb("pid", zzfklVar.zzc());
        zzdsbVarZza.zzb("pv", str);
        zzdsbVarZza.zzj();
    }

    public final void zzl(long j, zzfkl zzfklVar, int i, int i2, String str) {
        zzq("poll_ad", "ppac_ts", j, i, i2, null, zzfklVar, str);
    }

    public final void zzm(long j, int i, int i2, @Nullable String str, zzfkl zzfklVar, String str2) {
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzb("ppla_ts", Long.toString(j));
        zzdsbVarZza.zzb("app", this.zzb);
        zzdsbVarZza.zzb("ad_format", zzfklVar.zza());
        zzdsbVarZza.zzb("ad_unit_id", zzfklVar.zzb());
        zzdsbVarZza.zzb("pid", zzfklVar.zzc());
        zzdsbVarZza.zzb("max_ads", Integer.toString(i));
        zzdsbVarZza.zzb("cache_size", Integer.toString(i2));
        zzdsbVarZza.zzb("action", "poll_ad");
        if (str != null) {
            zzdsbVarZza.zzb("gqi", str);
        }
        zzdsbVarZza.zzb("pv", str2);
        zzdsbVarZza.zzj();
    }

    public final void zzn(long j, int i, int i2, String str, zzfkl zzfklVar, String str2) {
        zzq("poll_ad", "psvroc_ts", j, i, i2, str, zzfklVar, str2);
    }

    public final void zzo(Map map, long j, String str) {
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzb("action", "start_preload");
        zzdsbVarZza.zzb("sp_ts", Long.toString(j));
        zzdsbVarZza.zzb("app", this.zzb);
        zzdsbVarZza.zzb("pv", "1");
        for (AdFormat adFormat : map.keySet()) {
            String strValueOf = String.valueOf(adFormat.name().toLowerCase(Locale.ENGLISH));
            zzdsbVarZza.zzb(strValueOf.concat("_count"), Integer.toString(((Integer) map.get(adFormat)).intValue()));
        }
        zzdsbVarZza.zzj();
    }

    public final void zzp(int i, long j, zzfkl zzfklVar, String str) {
        zzdsb zzdsbVarZza = this.zza.zza();
        zzdsbVarZza.zzb("action", "start_preload");
        zzdsbVarZza.zzb("sp_ts", Long.toString(j));
        zzdsbVarZza.zzb("app", this.zzb);
        zzdsbVarZza.zzb("ad_format", zzfklVar.zza());
        zzdsbVarZza.zzb("ad_unit_id", zzfklVar.zzb());
        zzdsbVarZza.zzb("pid", zzfklVar.zzc());
        zzdsbVarZza.zzb("max_ads", Integer.toString(i));
        zzdsbVarZza.zzb("pv", str);
        zzdsbVarZza.zzj();
    }

    public zzfkd(zzdsc zzdscVar, Context context) {
        CharSequence applicationLabel;
        this.zza = zzdscVar;
        zzfrn zzfrnVar = com.google.android.gms.ads.internal.util.zzs.zza;
        try {
            applicationLabel = Wrappers.packageManager(context).getApplicationLabel(context.getPackageName());
        } catch (PackageManager.NameNotFoundException e) {
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzk("Failed to get application name", e);
            applicationLabel = "";
        }
        this.zzb = applicationLabel.toString();
    }
}
