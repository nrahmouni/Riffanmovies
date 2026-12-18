package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzbyo {
    @VisibleForTesting
    public static Uri zza(String str, String str2, String str3) {
        int iIndexOf = str.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = str.indexOf("?adurl");
        }
        if (iIndexOf == -1) {
            return Uri.parse(str).buildUpon().appendQueryParameter(str2, str3).build();
        }
        int i = iIndexOf + 1;
        return Uri.parse(str.substring(0, i) + str2 + "=" + str3 + "&" + str.substring(i));
    }

    public static String zzc(String str, Context context, boolean z, Map map) {
        String strZzb;
        if ((((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaD)).booleanValue() && !z) || !com.google.android.gms.ads.internal.zzv.zzo().zzp(context) || TextUtils.isEmpty(str) || (strZzb = com.google.android.gms.ads.internal.zzv.zzo().zzb(context)) == null) {
            return str;
        }
        String str2 = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaw);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzav)).booleanValue() && str.contains(str2)) {
            if (com.google.android.gms.ads.internal.zzv.zzr().zzj(str)) {
                com.google.android.gms.ads.internal.zzv.zzo().zzj(context, strZzb, (Map) map.get("_ac"));
                return zzd(str, context).replace(str2, strZzb);
            }
            if (!com.google.android.gms.ads.internal.zzv.zzr().zzk(str)) {
                return str;
            }
            com.google.android.gms.ads.internal.zzv.zzo().zzk(context, strZzb, (Map) map.get("_ai"));
            return zzd(str, context).replace(str2, strZzb);
        }
        if (str.contains("fbs_aeid")) {
            return str;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzau)).booleanValue()) {
            return str;
        }
        if (com.google.android.gms.ads.internal.zzv.zzr().zzj(str)) {
            com.google.android.gms.ads.internal.zzv.zzo().zzj(context, strZzb, (Map) map.get("_ac"));
            return zza(zzd(str, context), "fbs_aeid", strZzb).toString();
        }
        if (!com.google.android.gms.ads.internal.zzv.zzr().zzk(str)) {
            return str;
        }
        com.google.android.gms.ads.internal.zzv.zzo().zzk(context, strZzb, (Map) map.get("_ai"));
        return zza(zzd(str, context), "fbs_aeid", strZzb).toString();
    }

    public static String zzb(Uri uri, Context context, Map map) {
        if (!com.google.android.gms.ads.internal.zzv.zzo().zzp(context)) {
            return uri.toString();
        }
        String strZzb = com.google.android.gms.ads.internal.zzv.zzo().zzb(context);
        if (strZzb == null) {
            return uri.toString();
        }
        String str = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzaw);
        String string = uri.toString();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzav)).booleanValue() && string.contains(str)) {
            com.google.android.gms.ads.internal.zzv.zzo().zzj(context, strZzb, (Map) map.get("_ac"));
            return zzd(string, context).replace(str, strZzb);
        }
        if (TextUtils.isEmpty(uri.getQueryParameter("fbs_aeid"))) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzau)).booleanValue()) {
                String string2 = zza(zzd(string, context), "fbs_aeid", strZzb).toString();
                com.google.android.gms.ads.internal.zzv.zzo().zzj(context, strZzb, (Map) map.get("_ac"));
                return string2;
            }
            return string;
        }
        return string;
    }

    private static String zzd(String str, Context context) {
        String strZze = com.google.android.gms.ads.internal.zzv.zzo().zze(context);
        String strZzc = com.google.android.gms.ads.internal.zzv.zzo().zzc(context);
        if (!str.contains("gmp_app_id") && !TextUtils.isEmpty(strZze)) {
            str = zza(str, "gmp_app_id", strZze).toString();
        }
        if (!str.contains("fbs_aiid") && !TextUtils.isEmpty(strZzc)) {
            return zza(str, "fbs_aiid", strZzc).toString();
        }
        return str;
    }
}
