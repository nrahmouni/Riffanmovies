package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzbdc;
import com.google.android.gms.internal.ads.zzcad;
import com.google.android.gms.internal.ads.zzdrw;
import com.google.android.gms.internal.ads.zzdsh;
import com.google.android.gms.internal.ads.zzfcf;
import com.google.android.gms.internal.ads.zzfco;
import com.google.android.gms.internal.ads.zzfhr;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzaa {
    public static boolean zzf(zzfcf zzfcfVar) {
        return zzg(zzfcfVar.zza.zza) != 1;
    }

    public static int zzg(zzfco zzfcoVar) {
        if (zzfcoVar.zzr) {
            return 2;
        }
        com.google.android.gms.ads.internal.client.zzm zzmVar = zzfcoVar.zzd;
        com.google.android.gms.ads.internal.client.zzc zzcVar = zzmVar.zzs;
        if (zzcVar == null && zzmVar.zzx == null) {
            return 1;
        }
        if (zzcVar == null || zzmVar.zzx == null) {
            return zzcVar != null ? 3 : 4;
        }
        return 5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:39:0x007b */
    public static zzfhr zza(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle2 != null) {
            bundle = bundle2;
        }
        String string = bundle.getString("query_info_type");
        if (TextUtils.isEmpty(string)) {
            return zzfhr.zzb;
        }
        switch (string) {
            case "requester_type_0":
                return zzfhr.zza;
            case "requester_type_1":
                return zzfhr.zzc;
            case "requester_type_2":
                return zzfhr.zzd;
            case "requester_type_3":
                return zzfhr.zze;
            case "requester_type_4":
                return zzfhr.zzf;
            case "requester_type_5":
                return zzfhr.zzg;
            case "requester_type_6":
                return zzfhr.zzh;
            case "requester_type_7":
                return zzfhr.zzi;
            case "requester_type_8":
                return zzfhr.zzj;
            default:
                return zzfhr.zzb;
        }
    }

    @Nullable
    public static String zzc(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        Bundle bundle;
        return (zzmVar == null || (bundle = zzmVar.zzc) == null) ? "unspecified" : bundle.getString("query_info_type");
    }

    public static void zzd(zzdsh zzdshVar, @Nullable zzdrw zzdrwVar, String str, Pair... pairArr) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhb)).booleanValue()) {
            zzcad.zza.execute(new zzz(zzdshVar, null, str, pairArr));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:36:0x006c */
    public static String zzb(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return "unspecified";
        }
        switch (str) {
            case "requester_type_0":
                return "0";
            case "requester_type_1":
                return "1";
            case "requester_type_2":
                return "2";
            case "requester_type_3":
                return "3";
            case "requester_type_4":
                return "4";
            case "requester_type_5":
                return "5";
            case "requester_type_6":
                return "6";
            case "requester_type_7":
                return "7";
            case "requester_type_8":
                return "8";
            default:
                return str;
        }
    }

    @VisibleForTesting
    public static void zze(zzdsh zzdshVar, @Nullable zzdrw zzdrwVar, String str, Pair... pairArr) {
        ConcurrentHashMap concurrentHashMapZzc = zzdshVar.zzc();
        zzh(concurrentHashMapZzc, "action", str);
        for (Pair pair : pairArr) {
            zzh(concurrentHashMapZzc, (String) pair.first, (String) pair.second);
        }
        zzdshVar.zzg(concurrentHashMapZzc);
    }

    private static void zzh(Map map, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            map.put(str, str2);
        }
    }
}
