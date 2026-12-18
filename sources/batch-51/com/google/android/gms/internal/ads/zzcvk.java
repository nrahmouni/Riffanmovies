package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes7.dex */
public final class zzcvk extends com.google.android.gms.ads.internal.client.zzdz {
    private final String zza;

    @Nullable
    private final String zzb;
    private final String zzc;

    @Nullable
    private final String zzd;
    private final List zze;
    private final long zzf;
    private final String zzg;

    @Nullable
    private final zzedj zzh;
    private final Bundle zzi;
    private final double zzj;

    public final double zzc() {
        return this.zzj;
    }

    public final long zzd() {
        return this.zzf;
    }

    public final Bundle zze() {
        return this.zzi;
    }

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzv zzf() {
        zzedj zzedjVar = this.zzh;
        if (zzedjVar != null) {
            return zzedjVar.zza();
        }
        return null;
    }

    public final String zzg() {
        return this.zza;
    }

    public final String zzh() {
        return this.zzc;
    }

    @Nullable
    public final String zzi() {
        return this.zzb;
    }

    public final List zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzg;
    }

    @Nullable
    public final String zzl() {
        return this.zzd;
    }

    public zzcvk(@Nullable zzfbt zzfbtVar, String str, zzedj zzedjVar, @Nullable zzfbw zzfbwVar, String str2) {
        String str3;
        String str4;
        double d;
        String str5;
        String string = null;
        if (zzfbtVar == null) {
            str3 = null;
        } else {
            str3 = zzfbtVar.zzab;
        }
        this.zzb = str3;
        this.zzc = str2;
        if (zzfbwVar == null) {
            str4 = null;
        } else {
            str4 = zzfbwVar.zzb;
        }
        this.zzd = str4;
        if (("com.google.android.gms.ads.mediation.customevent.CustomEventAdapter".equals(str) || "com.google.ads.mediation.customevent.CustomEventAdapter".equals(str)) && zzfbtVar != null) {
            try {
                string = zzfbtVar.zzv.getString("class_name");
            } catch (JSONException unused) {
            }
        }
        this.zza = string != null ? string : str;
        this.zze = zzedjVar.zzc();
        this.zzh = zzedjVar;
        if (zzfbtVar == null) {
            d = 0.0d;
        } else {
            d = zzfbtVar.zzaz;
        }
        this.zzj = d;
        this.zzf = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis() / 1000;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgT)).booleanValue() && zzfbwVar != null) {
            this.zzi = zzfbwVar.zzk;
        } else {
            this.zzi = new Bundle();
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzjx)).booleanValue() && zzfbwVar != null && !TextUtils.isEmpty(zzfbwVar.zzi)) {
            str5 = zzfbwVar.zzi;
        } else {
            str5 = "";
        }
        this.zzg = str5;
    }
}
