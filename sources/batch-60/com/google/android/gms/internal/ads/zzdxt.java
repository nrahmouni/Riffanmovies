package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@24.4.0 */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes8.dex */
public final class zzdxt {
    private static final Pattern zza = Pattern.compile("\\?");
    private final zzcgz zzb;
    private final Context zzc;
    private final VersionInfoParcel zzd;
    private final zzfco zze;
    private final Executor zzf;
    private final ScheduledExecutorService zzg;
    private final String zzh;
    private final zzfhm zzi;
    private final zzdrw zzj;
    private final zzfjq zzk;
    private final zzcyr zzl;
    private final Object zzm = new Object();
    private String zzn;
    private List zzo;

    @Nullable
    private Bundle zzp;
    private final zzbvw zzq;

    public static /* synthetic */ o5.i zzc(zzdxt zzdxtVar, JSONObject jSONObject) {
        zzfcc zzfccVar = new zzfcc(zzdxtVar.zze);
        String string = jSONObject.toString();
        return zzgdb.zzh(new zzfcf(zzfccVar, zzfce.zza(new StringReader(string), zzdxtVar.zzp)));
    }

    public static /* synthetic */ o5.i zzd(zzdxt zzdxtVar, zzbok zzbokVar, JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcq)).booleanValue()) {
            zzdxtVar.zzj.zza().putLong(zzdrk.zzp.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        return zzbokVar.zzb(jSONObject);
    }

    public static /* synthetic */ String zzf(zzdxt zzdxtVar, zzdzv zzdzvVar) throws zzegx {
        zzdxtVar.zzi(zzdrk.zzI);
        int i = 0;
        int i2 = -1;
        while (true) {
            try {
                if (i >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhn)).intValue()) {
                    throw new zzegx(1, "Received HTTP error code from ad server:" + i2);
                }
                zzdzw zzdzwVarZza = new zzdzx(zzdxtVar.zzc, zzdxtVar.zzd.afmaVersion, zzdxtVar.zzq, Binder.getCallingUid()).zza(zzdzvVar);
                int i3 = zzdzwVarZza.zza;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzho)).booleanValue()) {
                    zzdxtVar.zzj.zzd("fr", String.valueOf(i));
                }
                if (i3 == 200) {
                    zzdxtVar.zzi(zzdrk.zzJ);
                    return zzdzwVarZza.zzc;
                }
                i++;
                i2 = i3;
            } catch (Exception e) {
                throw new zzegx(1, e.getMessage() == null ? "Fetch failed." : e.getMessage(), e);
            }
        }
    }

    private final o5.i zzg(@Nullable String str, final String str2) {
        o5.i iVarZzh;
        String str3 = "";
        if (TextUtils.isEmpty(str)) {
            return zzgdb.zzg(new zzegx(15, "Invalid ad string."));
        }
        Context context = this.zzc;
        zzfhb zzfhbVarZza = zzfha.zza(context, 11);
        zzfhbVarZza.zzi();
        zzbou zzbouVarZza = com.google.android.gms.ads.internal.zzv.zzg().zza(context, this.zzd, this.zzb.zzy());
        zzboo zzbooVar = zzbor.zza;
        final zzbok zzbokVarZza = zzbouVarZza.zza("google.afma.response.normalize", zzbooVar, zzbooVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhj)).booleanValue()) {
            try {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.zzn = jSONObject.optString("fetch_url", "");
                    this.zzo = com.google.android.gms.ads.internal.util.zzbs.zzc(new JSONObject(jSONObject.optString("settings", "")).getJSONArray("nofill_urls"), null);
                } catch (JSONException unused) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzj("Invalid ad response.");
                }
            } catch (JSONException unused2) {
            }
            String string = this.zzn;
            final List list = this.zzo;
            if (TextUtils.isEmpty(string)) {
                iVarZzh = zzgdb.zzh(str);
                this.zzj.zzd("sst", "1");
            } else {
                this.zzj.zzd("sst", "2");
                String str4 = (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhl);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhk)).booleanValue()) {
                    List listZzf = zzfvt.zzc(zza).zzf(string);
                    if (listZzf.size() < 2) {
                        iVarZzh = zzgdb.zzg(new zzegx(1, "Invalid fetch URL."));
                    } else {
                        str3 = (String) listZzf.get(1);
                        com.google.android.gms.ads.internal.zzv.zzr();
                        string = Uri.parse(string).buildUpon().query(null).build().toString();
                        final zzdzv zzdzvVar = new zzdzv(string, 60000, new HashMap(), str3.getBytes(StandardCharsets.UTF_8), str4, false);
                        iVarZzh = (zzgcs) zzgdb.zzf((zzgcs) zzgdb.zzo(zzgcs.zzw(zzcad.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdxq
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return zzdxt.zzf(this.zza, zzdzvVar);
                            }
                        })), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhm)).intValue(), TimeUnit.MILLISECONDS, this.zzg), Exception.class, new zzgci() { // from class: com.google.android.gms.internal.ads.zzdxr
                            public final o5.i zza(Object obj) {
                                return zzdxt.zzb(this.zza, list, (Exception) obj);
                            }
                        }, this.zzf);
                    }
                } else {
                    final zzdzv zzdzvVar2 = new zzdzv(string, 60000, new HashMap(), str3.getBytes(StandardCharsets.UTF_8), str4, false);
                    iVarZzh = (zzgcs) zzgdb.zzf((zzgcs) zzgdb.zzo(zzgcs.zzw(zzcad.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdxq
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return zzdxt.zzf(this.zza, zzdzvVar2);
                        }
                    })), ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhm)).intValue(), TimeUnit.MILLISECONDS, this.zzg), Exception.class, new zzgci() { // from class: com.google.android.gms.internal.ads.zzdxr
                        public final o5.i zza(Object obj) {
                            return zzdxt.zzb(this.zza, list, (Exception) obj);
                        }
                    }, this.zzf);
                }
            }
        } else {
            iVarZzh = zzgdb.zzh(str);
            this.zzj.zzd("sst", "1");
        }
        zzgci zzgciVar = new zzgci(this) { // from class: com.google.android.gms.internal.ads.zzdxn
            public final o5.i zza(Object obj) throws JSONException {
                String str5 = (String) obj;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String str6 = str2;
                try {
                    jSONObject4.put("headers", new JSONObject());
                    jSONObject4.put("body", str5);
                    jSONObject3.put("base_url", "");
                    jSONObject3.put("signals", new JSONObject(str6));
                    jSONObject2.put("request", jSONObject3);
                    jSONObject2.put("response", jSONObject4);
                    jSONObject2.put("flags", new JSONObject());
                    return zzgdb.zzh(jSONObject2);
                } catch (JSONException e) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e.getCause())));
                }
            }
        };
        Executor executor = this.zzf;
        o5.i iVarZzn = zzgdb.zzn(zzgdb.zzn(zzgdb.zzn(iVarZzh, zzgciVar, executor), new zzgci() { // from class: com.google.android.gms.internal.ads.zzdxo
            public final o5.i zza(Object obj) {
                return zzdxt.zzd(this.zza, zzbokVarZza, (JSONObject) obj);
            }
        }, executor), new zzgci() { // from class: com.google.android.gms.internal.ads.zzdxp
            public final o5.i zza(Object obj) {
                return zzdxt.zzc(this.zza, (JSONObject) obj);
            }
        }, executor);
        zzfhl.zza(iVarZzn, this.zzi, zzfhbVarZza);
        zzgdb.zzr(iVarZzn, new zzdxs(this), zzcad.zzg);
        return iVarZzn;
    }

    private final String zzh(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzh));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            String strConcat = "Failed to update the ad types for rendering. ".concat(e.toString());
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(strConcat);
            return str;
        }
    }

    private final void zzi(zzdrk zzdrkVar) {
        Bundle bundleZza = this.zzj.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzho)).booleanValue()) {
            bundleZza.putLong(zzdrkVar.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
    }

    private static final String zzj(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0126 */
    /* JADX WARN: Code duplicated, block: B:35:0x00fd */
    /* JADX WARN: Code duplicated, block: B:37:0x0105 */
    /* JADX WARN: Code duplicated, block: B:38:0x010a */
    /* JADX WARN: Code duplicated, block: B:42:0x0112 */
    /* JADX WARN: Code duplicated, block: B:45:0x0124 */
    /* JADX WARN: Code duplicated, block: B:88:0x0229 */
    public final o5.i zze() {
        String strOptString;
        int i;
        int iLastIndexOf;
        String strSubstring;
        String string;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzcq)).booleanValue()) {
            this.zzp = this.zze.zzs;
            this.zzj.zza().putLong(zzdrk.zzo.zza(), com.google.android.gms.ads.internal.zzv.zzD().currentTimeMillis());
        }
        String strZzb = this.zze.zzd.zzx;
        if (!TextUtils.isEmpty(strZzb)) {
            String strZzj = zzj(strZzb);
            zzbct zzbctVar = zzbdc.zzhg;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue() && strZzj.isEmpty()) {
                int iLastIndexOf2 = strZzb.lastIndexOf("&request_id=");
                strZzj = iLastIndexOf2 != -1 ? strZzb.substring(iLastIndexOf2 + 12) : "";
            }
            if (TextUtils.isEmpty(strZzj)) {
                return zzgdb.zzg(new zzegx(15, "Invalid ad string."));
            }
            synchronized (this.zzm) {
                com.google.android.gms.ads.nonagon.signalgeneration.zzv zzvVarZzn = this.zzb.zzn();
                zzdrw zzdrwVar = this.zzj;
                String strZzb2 = zzvVarZzn.zzb(strZzj, zzdrwVar);
                String str = null;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbctVar)).booleanValue() && !TextUtils.isEmpty(strZzb2)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strZzb2);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhh)).booleanValue()) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extras");
                            if (jSONObjectOptJSONObject != null) {
                                if (Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzhi)).split(",")).contains(com.google.android.gms.ads.nonagon.signalgeneration.zzaa.zzb(jSONObjectOptJSONObject.optString("query_info_type", "")))) {
                                    iLastIndexOf = strZzb.lastIndexOf("&");
                                    if (iLastIndexOf != -1) {
                                        strSubstring = strZzb.substring(0, iLastIndexOf);
                                    } else {
                                        strSubstring = null;
                                    }
                                    if (!TextUtils.isEmpty(strSubstring)) {
                                        try {
                                            byte[] bArrDecode = Base64.decode(strSubstring, 11);
                                            byte[] bytes = strZzj.getBytes("UTF-8");
                                            if (TextUtils.isEmpty(strZzb2)) {
                                                string = null;
                                            } else {
                                                try {
                                                    string = new JSONObject(strZzb2).getString("arek");
                                                } catch (JSONException e) {
                                                    com.google.android.gms.ads.internal.util.zze.zza("Failed to get key from QueryJSONMap".concat(e.toString()));
                                                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e, "CryptoUtils.getKeyFromQueryJsonMap");
                                                    string = null;
                                                }
                                            }
                                            strZzb = zzfdd.zzb(bArrDecode, bytes, string, zzdrwVar);
                                        } catch (UnsupportedEncodingException | IllegalArgumentException e2) {
                                            com.google.android.gms.ads.internal.util.zze.zza("Failed to decode the adResponse. ".concat(e2.toString()));
                                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e2, "PreloadedLoader.decryptAdResponseIfNecessary");
                                        }
                                    }
                                }
                            }
                        } else if (jSONObject.optString("is_gbid").equals("true")) {
                            iLastIndexOf = strZzb.lastIndexOf("&");
                            if (iLastIndexOf != -1) {
                                strSubstring = strZzb.substring(0, iLastIndexOf);
                            } else {
                                strSubstring = null;
                            }
                            if (!TextUtils.isEmpty(strSubstring)) {
                                try {
                                    byte[] bArrDecode2 = Base64.decode(strSubstring, 11);
                                    byte[] bytes2 = strZzj.getBytes("UTF-8");
                                    if (TextUtils.isEmpty(strZzb2)) {
                                        string = null;
                                    } else {
                                        try {
                                            string = new JSONObject(strZzb2).getString("arek");
                                        } catch (JSONException e3) {
                                            com.google.android.gms.ads.internal.util.zze.zza("Failed to get key from QueryJSONMap".concat(e3.toString()));
                                            com.google.android.gms.ads.internal.zzv.zzp().zzw(e3, "CryptoUtils.getKeyFromQueryJsonMap");
                                            string = null;
                                        }
                                    }
                                    strZzb = zzfdd.zzb(bArrDecode2, bytes2, string, zzdrwVar);
                                } catch (UnsupportedEncodingException | IllegalArgumentException e4) {
                                    com.google.android.gms.ads.internal.util.zze.zza("Failed to decode the adResponse. ".concat(e4.toString()));
                                    com.google.android.gms.ads.internal.zzv.zzp().zzw(e4, "PreloadedLoader.decryptAdResponseIfNecessary");
                                }
                            }
                        }
                    } catch (JSONException unused) {
                    }
                }
                if (TextUtils.isEmpty(strZzb)) {
                    strOptString = "";
                } else {
                    try {
                        strOptString = new JSONObject(strZzb).optString("render_id", "");
                    } catch (JSONException unused2) {
                        strOptString = "";
                    }
                }
                if (TextUtils.isEmpty(strOptString)) {
                    i = 0;
                } else {
                    String str2 = "";
                    try {
                        str2 = new String(Base64.decode(strOptString, 0), StandardCharsets.UTF_8);
                    } catch (IllegalArgumentException e5) {
                        com.google.android.gms.ads.internal.util.zze.zza("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(strOptString)));
                        com.google.android.gms.ads.internal.zzv.zzp().zzw(e5, "PreloadedLoader.decodeRenderId");
                    }
                    List listZzf = zzfvt.zzb(zzfup.zzc(':')).zzf(str2);
                    if (listZzf.size() == 2) {
                        str = (String) listZzf.get(0);
                        i = Integer.parseInt((String) listZzf.get(1));
                    } else {
                        com.google.android.gms.ads.internal.util.zze.zza("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(strOptString)));
                        i = 0;
                    }
                }
                Pair pair = str != null ? new Pair(str, Integer.valueOf(i)) : new Pair("", 0);
                String str3 = (String) pair.first;
                int iIntValue = ((Integer) pair.second).intValue();
                if (TextUtils.isEmpty(str3) || iIntValue <= 0) {
                    zzvVarZzn.zzf(strZzj);
                } else {
                    if (zzvVarZzn.zzh(strZzj, str3)) {
                        return zzgdb.zzg(new zzegx(10, "The ad has already been shown."));
                    }
                    if (!zzvVarZzn.zzg(strZzj, str3, iIntValue)) {
                        zzvVarZzn.zzf(strZzj);
                    }
                }
                if (!TextUtils.isEmpty(strZzb2)) {
                    return zzg(strZzb, zzh(strZzb2));
                }
            }
        }
        com.google.android.gms.ads.internal.client.zzc zzcVar = this.zze.zzd.zzs;
        if (zzcVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbdc.zzgY)).booleanValue()) {
                String str4 = zzcVar.zza;
                String str5 = zzcVar.zzb;
                String strZzj2 = zzj(str4);
                String strZzj3 = zzj(str5);
                if (TextUtils.isEmpty(strZzj3) || !strZzj2.equals(strZzj3)) {
                    this.zzj.zzb().put("ridmm", "true");
                } else {
                    this.zzb.zzn().zzf(strZzj2);
                    this.zzj.zzb().put("request_id", strZzj2);
                }
            }
            return zzg(zzcVar.zza, zzh(zzcVar.zzb));
        }
        return zzgdb.zzg(new zzegx(14, "Mismatch request IDs."));
    }

    public zzdxt(zzcgz zzcgzVar, Context context, VersionInfoParcel versionInfoParcel, zzfco zzfcoVar, Executor executor, String str, zzfhm zzfhmVar, zzdrw zzdrwVar, zzbvw zzbvwVar, zzdzy zzdzyVar, ScheduledExecutorService scheduledExecutorService, zzfjq zzfjqVar, zzcyr zzcyrVar) {
        this.zzb = zzcgzVar;
        this.zzc = context;
        this.zzd = versionInfoParcel;
        this.zze = zzfcoVar;
        this.zzf = executor;
        this.zzh = str;
        this.zzi = zzfhmVar;
        zzcgzVar.zzw();
        this.zzj = zzdrwVar;
        this.zzq = zzbvwVar;
        this.zzg = scheduledExecutorService;
        this.zzk = zzfjqVar;
        this.zzl = zzcyrVar;
    }

    public static /* synthetic */ o5.i zzb(zzdxt zzdxtVar, List list, Exception exc) {
        String message;
        zzegx zzegxVar;
        String message2;
        com.google.android.gms.ads.internal.zzv.zzp().zzv(exc, "PreloadedLoader.getTypeTwoAdResponseString");
        if (exc instanceof TimeoutException) {
            zzegxVar = new zzegx(1, "Timed out waiting for ad response.");
        } else if (exc instanceof zzegx) {
            zzegxVar = (zzegx) exc;
        } else {
            if (exc.getMessage() == null) {
                message = "Fetch failed.";
            } else {
                message = exc.getMessage();
            }
            zzegxVar = new zzegx(1, message);
        }
        if (zzegxVar.getMessage() == null) {
            message2 = "";
        } else {
            message2 = zzegxVar.getMessage();
        }
        if (list != null && !list.isEmpty()) {
            String str = "0.6.0.0";
            if (!TextUtils.isEmpty(message2)) {
                if (message2.contains("Timed out waiting for ad response.")) {
                    message2 = "timeout";
                    str = "0.2.0.0";
                } else if (message2.contains("Received HTTP error code from ad server:")) {
                    List listZzf = zzfvt.zzb(zzfup.zzc(':')).zzf(message2);
                    if (listZzf.size() == 2) {
                        message2 = (String) listZzf.get(1);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzfjm.zzc(zzfjm.zzc((String) it.next(), "@gw_adnetstatus@", str), "@error_code@", message2));
            }
            zzdxtVar.zzk.zze(arrayList, null);
        }
        return zzgdb.zzg(zzegxVar);
    }
}
