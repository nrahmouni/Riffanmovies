package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzcdm implements zzbkd {
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcdl zzcdoVar;
        zzcdd zzcddVarZza;
        zzcbz zzcbzVar = (zzcbz) obj;
        if (com.google.android.gms.ads.internal.util.client.zzo.zzm(3)) {
            JSONObject jSONObject = new JSONObject(map);
            jSONObject.remove("google.afma.Notify_dt");
            com.google.android.gms.ads.internal.util.client.zzo.zze("Precache GMSG: ".concat(jSONObject.toString()));
        }
        zzcde zzcdeVarZzA = com.google.android.gms.ads.internal.zzv.zzA();
        if (map.containsKey("abort")) {
            if (zzcdeVarZzA.zzd(zzcbzVar)) {
                return;
            }
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache abort but no precache task running.");
            return;
        }
        String str = (String) map.get("src");
        Integer numZzb = zzb(map, "periodicReportIntervalMs");
        Integer numZzb2 = zzb(map, "exoPlayerRenderingIntervalMs");
        Integer numZzb3 = zzb(map, "exoPlayerIdleIntervalMs");
        zzcby zzcbyVar = new zzcby((String) map.get("flags"));
        boolean z = zzcbyVar.zzk;
        if (str != null) {
            String[] strArr = {str};
            String str2 = (String) map.get("demuxed");
            if (str2 != null) {
                try {
                    JSONArray jSONArray = new JSONArray(str2);
                    String[] strArr2 = new String[jSONArray.length()];
                    for (int i = 0; i < jSONArray.length(); i++) {
                        strArr2[i] = jSONArray.getString(i);
                    }
                    strArr = strArr2;
                } catch (JSONException unused) {
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Malformed demuxed URL list for precache: ".concat(str2));
                    strArr = null;
                }
            }
            if (strArr == null) {
                strArr = new String[]{str};
            }
            if (z) {
                Iterator it = zzcdeVarZzA.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        zzcddVarZza = null;
                        break;
                    }
                    zzcdd zzcddVar = (zzcdd) it.next();
                    if (zzcddVar.zza == zzcbzVar && str.equals(zzcddVar.zze())) {
                        zzcddVarZza = zzcddVar;
                        break;
                    }
                }
            } else {
                zzcddVarZza = zzcdeVarZzA.zza(zzcbzVar);
            }
            if (zzcddVarZza != null) {
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache task is already running.");
                return;
            }
            if (zzcbzVar.zzj() == null) {
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache requires a dependency provider.");
                return;
            }
            Integer numZzb4 = zzb(map, "player");
            if (numZzb4 == null) {
                numZzb4 = 0;
            }
            if (numZzb != null) {
                zzcbzVar.zzA(numZzb.intValue());
            }
            if (numZzb2 != null) {
                zzcbzVar.zzy(numZzb2.intValue());
            }
            if (numZzb3 != null) {
                zzcbzVar.zzx(numZzb3.intValue());
            }
            int iIntValue = numZzb4.intValue();
            zzccw zzccwVar = zzcbzVar.zzj().zzb;
            if (iIntValue > 0) {
                int i2 = zzcbyVar.zzg;
                int iZzu = zzcbq.zzu();
                if (iZzu < i2) {
                    zzcdoVar = new zzcdu(zzcbzVar, zzcbyVar);
                } else {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzo)).booleanValue()) {
                        iZzu = zzcdr.zzi();
                    }
                    zzcdoVar = iZzu < zzcbyVar.zzb ? new zzcdr(zzcbzVar, zzcbyVar) : new zzcdp(zzcbzVar);
                }
            } else {
                zzcdoVar = new zzcdo(zzcbzVar);
            }
            new zzcdd(zzcbzVar, zzcdoVar, str, strArr).zzb();
        } else {
            zzcdd zzcddVarZza2 = zzcdeVarZzA.zza(zzcbzVar);
            if (zzcddVarZza2 == null) {
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Precache must specify a source.");
                return;
            }
            zzcdoVar = zzcddVarZza2.zzb;
        }
        Integer numZzb5 = zzb(map, "minBufferMs");
        if (numZzb5 != null) {
            zzcdoVar.zzs(numZzb5.intValue());
        }
        Integer numZzb6 = zzb(map, "maxBufferMs");
        if (numZzb6 != null) {
            zzcdoVar.zzr(numZzb6.intValue());
        }
        Integer numZzb7 = zzb(map, "bufferForPlaybackMs");
        if (numZzb7 != null) {
            zzcdoVar.zzp(numZzb7.intValue());
        }
        Integer numZzb8 = zzb(map, "bufferForPlaybackAfterRebufferMs");
        if (numZzb8 != null) {
            zzcdoVar.zzq(numZzb8.intValue());
        }
    }

    @Nullable
    private static final Integer zzb(Map map, String str) {
        if (!map.containsKey(str)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt((String) map.get(str)));
        } catch (NumberFormatException unused) {
            String str2 = "Precache invalid numeric parameter '" + str + "': " + ((String) map.get(str));
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(str2);
            return null;
        }
    }
}
