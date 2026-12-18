package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes4.dex */
public final class zzeft implements zzefn {
    private final zzdgu zza;
    private final zzgdm zzb;
    private final zzdlg zzc;
    private final zzfdn zzd;
    private final zzdnx zze;
    private final zzdrw zzf;
    private final VersionInfoParcel zzg;
    private final Context zzh;
    private final zzbxu zzi;

    public zzeft(zzdgu zzdguVar, zzgdm zzgdmVar, zzdlg zzdlgVar, zzfdn zzfdnVar, zzdnx zzdnxVar, zzdrw zzdrwVar, VersionInfoParcel versionInfoParcel, Context context, zzbxu zzbxuVar) {
        this.zzg = versionInfoParcel;
        this.zzh = context;
        this.zzi = zzbxuVar;
        this.zza = zzdguVar;
        this.zzb = zzgdmVar;
        this.zzc = zzdlgVar;
        this.zzd = zzfdnVar;
        this.zze = zzdnxVar;
        this.zzf = zzdrwVar;
    }

    public static /* synthetic */ o5.i zze(final zzeft zzeftVar, zzfbt zzfbtVar, final zzdnr zzdnrVar) throws JSONException {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcq)).booleanValue()) {
            zzeftVar.zzf.zza().putLong(zzdrk.zzx.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNonagon", true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zziT)).booleanValue() && PlatformVersion.isAtLeastR()) {
            jSONObject.put("skipDeepLinkValidation", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("response", zzfbtVar.zzs.zzc);
        jSONObject2.put("sdk_params", jSONObject);
        return zzgdb.zzn(zzdnrVar.zzg("google.afma.nativeAds.preProcessJson", jSONObject2), new zzgci() { // from class: com.google.android.gms.internal.ads.zzefp
            public final o5.i zza(Object obj) {
                return zzeft.zzf(this.zza, zzdnrVar, (JSONObject) obj);
            }
        }, zzeftVar.zzb);
    }

    public static /* synthetic */ o5.i zzf(zzeft zzeftVar, zzdnr zzdnrVar, JSONObject jSONObject) throws zzboj {
        zzeftVar.zzd.zzb(zzgdb.zzh(zzdnrVar));
        if (!jSONObject.optBoolean("success")) {
            throw new zzboj("process json failed");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcq)).booleanValue()) {
            zzeftVar.zzf.zza().putLong(zzdrk.zzy.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        return zzgdb.zzh(jSONObject.getJSONObject("json").getJSONArray("ads"));
    }

    private final o5.i zzg(final zzfcf zzfcfVar, final zzfbt zzfbtVar, final JSONObject jSONObject) {
        final zzbxy zzbxyVar;
        final com.google.android.gms.ads.internal.zzb zzbVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcr)).booleanValue()) {
            this.zzf.zza().putLong(zzdrk.zzB.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        final o5.i iVarZza = this.zzd.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zznE)).booleanValue()) {
            Context context = this.zzh;
            zzbxy zzbxyVarZza = zzcvm.zza(context, this.zzg, zzfbtVar, this.zzi);
            zzbxyVar = zzbxyVarZza;
            zzbVar = new com.google.android.gms.ads.internal.zzb(context, zzbxyVarZza, null);
        } else {
            zzbxyVar = null;
            zzbVar = new com.google.android.gms.ads.internal.zzb(this.zzh, null, null);
        }
        final o5.i iVarZzd = this.zzc.zzd(zzfcfVar, zzfbtVar, jSONObject, zzbVar, zzbxyVar);
        return zzgdb.zzc(new o5.i[]{iVarZza, iVarZzd}).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzefo
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return zzeft.zzc(this.zza, iVarZzd, iVarZza, zzfcfVar, zzfbtVar, jSONObject, zzbVar, zzbxyVar);
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzede
    public final o5.i zza(final zzfcf zzfcfVar, final zzfbt zzfbtVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcq)).booleanValue()) {
            this.zzf.zza().putLong(zzdrk.zzw.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        o5.i iVarZza = this.zzd.zza();
        zzgci zzgciVar = new zzgci() { // from class: com.google.android.gms.internal.ads.zzefq
            public final o5.i zza(Object obj) {
                return zzeft.zze(this.zza, zzfbtVar, (zzdnr) obj);
            }
        };
        zzgdm zzgdmVar = this.zzb;
        return zzgdb.zzn(zzgdb.zzn(iVarZza, zzgciVar, zzgdmVar), new zzgci() { // from class: com.google.android.gms.internal.ads.zzefr
            public final o5.i zza(Object obj) {
                return zzeft.zzd(this.zza, zzfcfVar, zzfbtVar, (JSONArray) obj);
            }
        }, zzgdmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzede
    public final boolean zzb(zzfcf zzfcfVar, zzfbt zzfbtVar) {
        zzfby zzfbyVar = zzfbtVar.zzs;
        return (zzfbyVar == null || zzfbyVar.zzc == null) ? false : true;
    }

    public static /* synthetic */ zzdih zzc(zzeft zzeftVar, o5.i iVar, o5.i iVar2, zzfcf zzfcfVar, zzfbt zzfbtVar, JSONObject jSONObject, com.google.android.gms.ads.internal.zzb zzbVar, zzbxy zzbxyVar) {
        zzdim zzdimVar = (zzdim) iVar.get();
        zzdnr zzdnrVar = (zzdnr) iVar2.get();
        zzbct zzbctVar = zzbdc.zzcr;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue()) {
            zzeftVar.zzf.zza().putLong(zzdrk.zzC.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        zzdin zzdinVarZzd = zzeftVar.zza.zzd(new zzcrl(zzfcfVar, zzfbtVar, null), new zzdiy(zzdimVar), new zzdhi(jSONObject, zzdnrVar, zzbVar, zzbxyVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue()) {
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis();
            zzdrw zzdrwVar = zzeftVar.zzf;
            zzdrwVar.zza().putLong(zzdrk.zzD.zza(), jCurrentTimeMillis);
            zzdrwVar.zza().putLong(zzdrk.zzE.zza(), jCurrentTimeMillis);
        }
        zzdinVarZzd.zzh().zzb();
        zzdinVarZzd.zzi().zza(zzdnrVar);
        zzdinVarZzd.zzg().zzc(zzdimVar.zzs());
        zzdinVarZzd.zzl().zza(zzeftVar.zze, zzdimVar.zzq());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue()) {
            zzeftVar.zzf.zza().putLong(zzdrk.zzF.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        return zzdinVarZzd.zza();
    }

    public static /* synthetic */ o5.i zzd(zzeft zzeftVar, zzfcf zzfcfVar, zzfbt zzfbtVar, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return zzgdb.zzg(new zzdwe(3));
        }
        int i = zzfcfVar.zza.zza.zzk;
        if (i > 1) {
            int length = jSONArray.length();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcs)).booleanValue()) {
                zzeftVar.zzf.zzd("nsl", String.valueOf(length));
            }
            zzeftVar.zzd.zzc(Math.min(length, i));
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                if (i2 < length) {
                    arrayList.add(zzeftVar.zzg(zzfcfVar, zzfbtVar, jSONArray.getJSONObject(i2)));
                } else {
                    arrayList.add(zzgdb.zzg(new zzdwe(3)));
                }
            }
            return zzgdb.zzh(arrayList);
        }
        return zzgdb.zzm(zzeftVar.zzg(zzfcfVar, zzfbtVar, jSONArray.getJSONObject(0)), new zzfut() { // from class: com.google.android.gms.internal.ads.zzefs
            public final Object apply(Object obj) {
                return Collections.singletonList(zzgdb.zzh((zzdih) obj));
            }
        }, zzeftVar.zzb);
    }
}
