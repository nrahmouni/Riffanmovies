package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes9.dex */
public final class zzdlg {
    private final zzgdm zza;
    private final zzdlv zzb;
    private final zzdma zzc;
    private final zzdrw zzd;

    public zzdlg(zzgdm zzgdmVar, zzdlv zzdlvVar, zzdma zzdmaVar, zzdrw zzdrwVar) {
        this.zza = zzgdmVar;
        this.zzb = zzdlvVar;
        this.zzc = zzdmaVar;
        this.zzd = zzdrwVar;
    }

    public static /* synthetic */ zzdim zza(zzdlg zzdlgVar, o5.i iVar, o5.i iVar2, o5.i iVar3, o5.i iVar4, o5.i iVar5, JSONObject jSONObject, o5.i iVar6, o5.i iVar7, o5.i iVar8, o5.i iVar9, o5.i iVar10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcq)).booleanValue()) {
            zzdlgVar.zzd.zza().putLong(zzdrk.zzA.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        zzdim zzdimVar = (zzdim) iVar.get();
        zzdimVar.zzP((List) iVar2.get());
        zzdimVar.zzM((zzbgn) iVar3.get());
        zzdimVar.zzQ((zzbgn) iVar4.get());
        zzdimVar.zzJ((zzbgg) iVar5.get());
        zzdimVar.zzS(zzdlv.zzl(jSONObject));
        zzdimVar.zzL(zzdlv.zzk(jSONObject));
        zzcfe zzcfeVar = (zzcfe) iVar6.get();
        if (zzcfeVar != null) {
            zzdimVar.zzad(zzcfeVar);
            zzdimVar.zzac(zzcfeVar.zzF());
            zzdimVar.zzab(zzcfeVar.zzq());
        }
        zzdimVar.zzd().putAll((Bundle) iVar7.get());
        zzcfe zzcfeVar2 = (zzcfe) iVar8.get();
        if (zzcfeVar2 != null) {
            zzdimVar.zzO(zzcfeVar2);
            zzdimVar.zzae(zzcfeVar2.zzF());
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfB)).booleanValue() || zzf(jSONObject)) {
            zzcfe zzcfeVar3 = (zzcfe) iVar9.get();
            if (zzcfeVar3 != null) {
                zzdimVar.zzT(zzcfeVar3);
            }
        } else {
            zzdimVar.zzU(iVar9);
            zzdimVar.zzX(new zzcai());
        }
        for (zzdlz zzdlzVar : (List) iVar10.get()) {
            if (zzdlzVar.zza != 1) {
                zzdimVar.zzN(zzdlzVar.zzb, zzdlzVar.zzd);
            } else {
                zzdimVar.zzZ(zzdlzVar.zzb, zzdlzVar.zzc);
            }
        }
        return zzdimVar;
    }

    public static /* synthetic */ zzdim zzb(zzdlg zzdlgVar, zzfcf zzfcfVar, zzfbt zzfbtVar, JSONObject jSONObject) throws zzegx {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcv)).booleanValue()) {
            zzdlgVar.zzd.zza().putLong(zzdrk.zzS.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        zzdim zzdimVar = new zzdim();
        zzdimVar.zzaa(jSONObject.optInt("template_id", -1));
        zzdimVar.zzK(jSONObject.optString("custom_template_id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
        zzdimVar.zzV(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("omid_partner_name") : null);
        zzfco zzfcoVar = zzfcfVar.zza.zza;
        if (!zzfcoVar.zzg.contains(Integer.toString(zzdimVar.zzc()))) {
            throw new zzegx(1, "Invalid template ID: " + zzdimVar.zzc());
        }
        if (zzdimVar.zzc() == 3) {
            if (zzdimVar.zzA() == null) {
                throw new zzegx(1, "No custom template id for custom template ad response.");
            }
            if (!zzfcoVar.zzh.contains(zzdimVar.zzA())) {
                throw new zzegx(1, "Unexpected custom template id in the response.");
            }
        }
        zzdimVar.zzY(jSONObject.optDouble("rating", -1.0d));
        String strOptString = jSONObject.optString("headline", null);
        if (zzfbtVar.zzM) {
            com.google.android.gms.ads.internal.zzv.zzr();
            strOptString = com.google.android.gms.ads.internal.util.zzs.zzz() + " : " + strOptString;
        }
        zzdimVar.zzZ("headline", strOptString);
        zzdimVar.zzZ("body", jSONObject.optString("body", null));
        zzdimVar.zzZ("call_to_action", jSONObject.optString("call_to_action", null));
        zzdimVar.zzZ("store", jSONObject.optString("store", null));
        zzdimVar.zzZ("price", jSONObject.optString("price", null));
        zzdimVar.zzZ("advertiser", jSONObject.optString("advertiser", null));
        return zzdimVar;
    }

    private final o5.i zze(o5.i iVar, zzdrk zzdrkVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcv)).booleanValue()) {
            zzgdb.zzr(iVar, new zzdlf(this, zzdrkVar), this.zza);
        }
        return iVar;
    }

    private static final boolean zzf(JSONObject jSONObject) {
        return jSONObject.optInt("template_id") == 3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0108 */
    public final o5.i zzd(final zzfcf zzfcfVar, final zzfbt zzfbtVar, final JSONObject jSONObject, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbxy zzbxyVar) {
        o5.i iVarZzh;
        JSONArray jSONArrayOptJSONArray;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcq)).booleanValue()) {
            this.zzd.zza().putLong(zzdrk.zzz.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        final o5.i iVarZzb = this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdld
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzdlg.zzb(this.zza, zzfcfVar, zzfbtVar, jSONObject);
            }
        });
        zze(iVarZzb, zzdrk.zzT);
        zzdlv zzdlvVar = this.zzb;
        final o5.i iVarZzf = zzdlvVar.zzf(jSONObject, "images", zzdrk.zzU);
        zze(iVarZzf, zzdrk.zzV);
        zzfbw zzfbwVar = zzfcfVar.zzb.zzb;
        final o5.i iVarZzg = zzdlvVar.zzg(jSONObject, "images", zzfbtVar, zzfbwVar, zzbVar, zzbxyVar);
        zze(iVarZzg, zzdrk.zzX);
        final o5.i iVarZze = zzdlvVar.zze(jSONObject, "secondary_image", zzdrk.zzY);
        zze(iVarZze, zzdrk.zzZ);
        final o5.i iVarZze2 = zzdlvVar.zze(jSONObject, "app_icon", zzdrk.zzaa);
        zze(iVarZze2, zzdrk.zzab);
        final o5.i iVarZzd = zzdlvVar.zzd(jSONObject, "attribution", zzdrk.zzac);
        zze(iVarZzd, zzdrk.zzad);
        final o5.i iVarZzj = zzdlvVar.zzj(jSONObject, zzfbtVar, zzfbwVar, zzbVar, zzbxyVar);
        zze(iVarZzj, zzdrk.zzaf);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzng)).booleanValue() || !jSONObject.has("video")) {
            iVarZzh = zzgdb.zzh(new Bundle());
            break;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject.has("flags") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("flags")) != null) {
            int i = 0;
            while (true) {
                if (i < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.optString("key").equals("afma_video_player_type")) {
                        i++;
                    } else {
                        try {
                            if (Integer.parseInt(jSONObjectOptJSONObject2.optString("value")) == 3) {
                                iVarZzh = this.zzb.zzh(iVarZzj);
                                zze(iVarZzh, zzdrk.zzai);
                                break;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                iVarZzh = zzgdb.zzh(new Bundle());
                break;
            }
        }
        iVarZzh = zzgdb.zzh(new Bundle());
        break;
        final o5.i iVar = iVarZzh;
        final o5.i iVarZza = this.zzc.zza(jSONObject, "custom_assets");
        zze(iVarZza, zzdrk.zzak);
        final o5.i iVarZzi = this.zzb.zzi(jSONObject, zzbVar, zzbxyVar);
        zze(iVarZzi, zzdrk.zzam);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iVarZzb);
        arrayList.add(iVarZzf);
        arrayList.add(iVarZzg);
        arrayList.add(iVarZze);
        arrayList.add(iVarZze2);
        arrayList.add(iVarZzd);
        arrayList.add(iVarZzj);
        arrayList.add(iVar);
        arrayList.add(iVarZza);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzfB)).booleanValue() || zzf(jSONObject)) {
            arrayList.add(iVarZzi);
        }
        return zzgdb.zza(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdle
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzdlg.zza(this.zza, iVarZzb, iVarZzf, iVarZze2, iVarZze, iVarZzd, jSONObject, iVarZzj, iVar, iVarZzg, iVarZzi, iVarZza);
            }
        }, this.zza);
    }
}
