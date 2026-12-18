package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdma {
    private final Executor zza;
    private final zzdlv zzb;
    private final zzdrw zzc;

    public zzdma(Executor executor, zzdlv zzdlvVar, zzdrw zzdrwVar) {
        this.zza = executor;
        this.zzb = zzdlvVar;
        this.zzc = zzdrwVar;
    }

    public final o5.i zza(JSONObject jSONObject, String str) {
        o5.i iVarZzh;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray == null) {
            return zzgdb.zzh(Collections.emptyList());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcv)).booleanValue()) {
            this.zzc.zza().putLong(zzdrk.zzaj.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject == null) {
                iVarZzh = zzgdb.zzh(null);
            } else {
                final String strOptString = jSONObjectOptJSONObject.optString("name");
                if (strOptString == null) {
                    iVarZzh = zzgdb.zzh(null);
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("type");
                    iVarZzh = "string".equals(strOptString2) ? zzgdb.zzh(new zzdlz(strOptString, jSONObjectOptJSONObject.optString("string_value"))) : "image".equals(strOptString2) ? zzgdb.zzm(this.zzb.zze(jSONObjectOptJSONObject, "image_value", null), new zzfut() { // from class: com.google.android.gms.internal.ads.zzdlx
                        public final Object apply(Object obj) {
                            return new zzdlz(strOptString, (zzbga) obj);
                        }
                    }, this.zza) : zzgdb.zzh(null);
                }
            }
            arrayList.add(iVarZzh);
        }
        return zzgdb.zzm(zzgdb.zzd(arrayList), new zzfut() { // from class: com.google.android.gms.internal.ads.zzdly
            public final Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (zzdlz zzdlzVar : (List) obj) {
                    if (zzdlzVar != null) {
                        arrayList2.add(zzdlzVar);
                    }
                }
                return arrayList2;
            }
        }, this.zza);
    }
}
