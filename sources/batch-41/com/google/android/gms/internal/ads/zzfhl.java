package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes6.dex */
public final class zzfhl {
    public static void zza(o5.i iVar, zzfhm zzfhmVar, zzfhb zzfhbVar) {
        zzg(iVar, zzfhmVar, zzfhbVar, false);
    }

    public static void zzb(o5.i iVar, zzfhm zzfhmVar, zzfhb zzfhbVar) {
        zzg(iVar, zzfhmVar, zzfhbVar, true);
    }

    public static int zzf(zzfco zzfcoVar) {
        int iZzg = com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzg(zzfcoVar) - 1;
        return (iZzg == 0 || iZzg == 1) ? 7 : 23;
    }

    public static void zzc(o5.i iVar, zzfhm zzfhmVar, zzfhb zzfhbVar) {
        if (((Boolean) zzbev.zzc.zze()).booleanValue()) {
            zzgdb.zzr(zzgcs.zzw(iVar), new zzfhk(zzfhmVar, zzfhbVar), zzcad.zzg);
        }
    }

    public static void zzd(o5.i iVar, zzfhb zzfhbVar) {
        if (((Boolean) zzbev.zzc.zze()).booleanValue()) {
            zzgdb.zzr(zzgcs.zzw(iVar), new zzfhi(zzfhbVar), zzcad.zzg);
        }
    }

    private static void zzg(o5.i iVar, zzfhm zzfhmVar, zzfhb zzfhbVar, boolean z) {
        if (((Boolean) zzbev.zzc.zze()).booleanValue()) {
            zzgdb.zzr(zzgcs.zzw(iVar), new zzfhj(zzfhmVar, zzfhbVar, z), zzcad.zzg);
        }
    }

    public static boolean zze(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzja), str);
    }
}
