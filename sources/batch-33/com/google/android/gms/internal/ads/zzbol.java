package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes5.dex */
public final class zzbol {
    private final Object zza = new Object();
    private final Object zzb = new Object();
    private zzbou zzc;
    private zzbou zzd;

    public final zzbou zza(Context context, VersionInfoParcel versionInfoParcel, @Nullable zzfhp zzfhpVar) {
        zzbou zzbouVar;
        String str;
        synchronized (this.zza) {
            if (this.zzc == null) {
                if (((Boolean) zzbfi.zzf.zze()).booleanValue()) {
                    str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zza);
                } else {
                    str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzb);
                }
                this.zzc = new zzbou(zzc(context), versionInfoParcel, str, zzfhpVar);
            }
            zzbouVar = this.zzc;
        }
        return zzbouVar;
    }

    public final zzbou zzb(Context context, VersionInfoParcel versionInfoParcel, zzfhp zzfhpVar) {
        zzbou zzbouVar;
        synchronized (this.zzb) {
            if (this.zzd == null) {
                this.zzd = new zzbou(zzc(context), versionInfoParcel, (String) zzbfm.zza.zze(), zzfhpVar);
            }
            zzbouVar = this.zzd;
        }
        return zzbouVar;
    }

    private static final Context zzc(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            return context;
        }
        return applicationContext;
    }
}
